<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="医院名称" prop="hospitalName">
        <el-input
          v-model="queryParams.hospitalName"
          placeholder="请输入医院名称"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="拍摄年月" prop="shootDate">
        <el-input
          v-model="queryParams.shootDate"
          placeholder="请输入拍摄年月"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="患者病理号" prop="pathologyNo">
        <el-input
          v-model="queryParams.pathologyNo"
          placeholder="请输入患者病理号"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="Plus"
          @click="handleAdd"
          v-hasPermi="['lpcb:upload:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['lpcb:upload:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['lpcb:upload:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['lpcb:upload:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="uploadList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键ID" align="center" prop="photoId" v-if="true"/>
      <el-table-column label="文件名" align="center" prop="fileName" />
      <el-table-column label="原名" align="center" prop="originalName" />
      <el-table-column label="文件后缀名" align="center" prop="fileSuffix" />
      <el-table-column label="URL地址" align="center" prop="url" />
      <el-table-column label="医院名称" align="center" prop="hospitalName" />
      <el-table-column label="拍摄年月" align="center" prop="shootDate" />
      <el-table-column label="患者病理号" align="center" prop="pathologyNo" />
      <el-table-column label="上传状态" align="center" prop="status" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
          <template #default="scope">
              <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['lpcb:upload:edit']">修改</el-button>
              <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['lpcb:upload:remove']">删除</el-button>
          </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改照片上传记录对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="uploadRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="对象存储主键" prop="ossId">
          <el-input v-model="form.ossId" placeholder="请输入对象存储主键" />
        </el-form-item>
        <el-form-item label="文件名" prop="fileName">
          <el-input v-model="form.fileName" placeholder="请输入文件名" />
        </el-form-item>
        <el-form-item label="原名" prop="originalName">
          <el-input v-model="form.originalName" placeholder="请输入原名" />
        </el-form-item>
        <el-form-item label="文件后缀名" prop="fileSuffix">
          <el-input v-model="form.fileSuffix" placeholder="请输入文件后缀名" />
        </el-form-item>
        <el-form-item label="URL地址" prop="url">
          <el-input v-model="form.url" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="医院名称" prop="hospitalName">
          <el-input v-model="form.hospitalName" placeholder="请输入医院名称" />
        </el-form-item>
        <el-form-item label="拍摄年月" prop="shootDate">
          <el-input v-model="form.shootDate" placeholder="请输入拍摄年月" />
        </el-form-item>
        <el-form-item label="患者病理号" prop="pathologyNo">
          <el-input v-model="form.pathologyNo" placeholder="请输入患者病理号" />
        </el-form-item>
        <el-form-item label="逻辑删除标记" prop="isDeleted">
          <el-input v-model="form.isDeleted" placeholder="请输入逻辑删除标记" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Upload">
import { listUpload, getUpload, delUpload, addUpload, updateUpload } from "@/api/lpcb/upload";

const { proxy } = getCurrentInstance();

const uploadList = ref([]);
const open = ref(false);
const buttonLoading = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const title = ref("");

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    hospitalName: undefined,
    shootDate: undefined,
    pathologyNo: undefined,
    status: undefined,
  },
  rules: {
    photoId: [
      { required: true, message: "主键ID不能为空", trigger: "blur" }
    ],
    ossId: [
      { required: true, message: "对象存储主键不能为空", trigger: "blur" }
    ],
    fileName: [
      { required: true, message: "文件名不能为空", trigger: "blur" }
    ],
    originalName: [
      { required: true, message: "原名不能为空", trigger: "blur" }
    ],
    fileSuffix: [
      { required: true, message: "文件后缀名不能为空", trigger: "blur" }
    ],
    url: [
      { required: true, message: "URL地址不能为空", trigger: "blur" }
    ],
    hospitalName: [
      { required: true, message: "医院名称不能为空", trigger: "blur" }
    ],
    shootDate: [
      { required: true, message: "拍摄年月不能为空", trigger: "blur" }
    ],
    pathologyNo: [
      { required: true, message: "患者病理号不能为空", trigger: "blur" }
    ],
    status: [
      { required: true, message: "上传状态不能为空", trigger: "change" }
    ],
    isDeleted: [
      { required: true, message: "逻辑删除标记不能为空", trigger: "blur" }
    ],
  }
});

const { queryParams, form, rules } = toRefs(data);

/** 查询照片上传记录列表 */
function getList() {
  loading.value = true;
  listUpload(queryParams.value).then(response => {
    uploadList.value = response.rows;
    total.value = response.total;
    loading.value = false;
  });
}

// 取消按钮
function cancel() {
  open.value = false;
  reset();
}

// 表单重置
function reset() {
  form.value = {
    photoId: null,
    ossId: null,
    fileName: null,
    originalName: null,
    fileSuffix: null,
    url: null,
    hospitalName: null,
    shootDate: null,
    pathologyNo: null,
    status: null,
    isDeleted: null,
    createTime: null,
    createBy: null,
    updateTime: null,
    updateBy: null
  };
  proxy.resetForm("uploadRef");
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef");
  handleQuery();
}

// 多选框选中数据
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.photoId);
  single.value = selection.length != 1;
  multiple.value = !selection.length;
}

/** 新增按钮操作 */
function handleAdd() {
  reset();
  open.value = true;
  title.value = "添加照片上传记录";
}

/** 修改按钮操作 */
function handleUpdate(row) {
  loading.value = true
  reset();
  const _photoId = row.photoId || ids.value
  getUpload(_photoId).then(response => {
    loading.value = false;
    form.value = response.data;
    open.value = true;
    title.value = "修改照片上传记录";
  });
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["uploadRef"].validate(valid => {
    if (valid) {
      buttonLoading.value = true;
      if (form.value.photoId != null) {
        updateUpload(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功");
          open.value = false;
          getList();
        }).finally(() => {
          buttonLoading.value = false;
        });
      } else {
        addUpload(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功");
          open.value = false;
          getList();
        }).finally(() => {
          buttonLoading.value = false;
        });
      }
    }
  });
}

/** 删除按钮操作 */
function handleDelete(row) {
  const _photoIds = row.photoId || ids.value;
  proxy.$modal.confirm('是否确认删除照片上传记录编号为"' + _photoIds + '"的数据项？').then(function() {
    loading.value = true;
    return delUpload(_photoIds);
  }).then(() => {
    loading.value = true;
    getList();
    proxy.$modal.msgSuccess("删除成功");
  }).catch(() => {
  }).finally(() => {
    loading.value = false;
  });
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('lpcb/upload/export', {
    ...queryParams.value
  }, `upload_${new Date().getTime()}.xlsx`)
}

getList();
</script>
