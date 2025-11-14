package com.ruoyi.lpcb.controller;

import java.util.List;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import lombok.RequiredArgsConstructor;
import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import com.ruoyi.common.core.validate.QueryGroup;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.lpcb.domain.vo.PhotoUploadVo;
import com.ruoyi.lpcb.domain.bo.PhotoUploadBo;
import com.ruoyi.lpcb.service.IPhotoUploadService;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 照片上传记录
 *
 * @author prince
 * @date 2025-11-14
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/lpcb/upload")
public class PhotoUploadController extends BaseController {

    private final IPhotoUploadService iPhotoUploadService;

    /**
     * 查询照片上传记录列表
     */
    @SaCheckPermission("lpcb:upload:list")
    @GetMapping("/list")
    public TableDataInfo<PhotoUploadVo> list(PhotoUploadBo bo, PageQuery pageQuery) {
        return iPhotoUploadService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出照片上传记录列表
     */
    @SaCheckPermission("lpcb:upload:export")
    @Log(title = "照片上传记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PhotoUploadBo bo, HttpServletResponse response) {
        List<PhotoUploadVo> list = iPhotoUploadService.queryList(bo);
        ExcelUtil.exportExcel(list, "照片上传记录", PhotoUploadVo.class, response);
    }

    /**
     * 获取照片上传记录详细信息
     *
     * @param photoId 主键
     */
    @SaCheckPermission("lpcb:upload:query")
    @GetMapping("/{photoId}")
    public R<PhotoUploadVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable Long photoId) {
        return R.ok(iPhotoUploadService.queryById(photoId));
    }

    /**
     * 新增照片上传记录
     */
    @SaCheckPermission("lpcb:upload:add")
    @Log(title = "照片上传记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PhotoUploadBo bo) {
        return toAjax(iPhotoUploadService.insertByBo(bo));
    }

    /**
     * 修改照片上传记录
     */
    @SaCheckPermission("lpcb:upload:edit")
    @Log(title = "照片上传记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PhotoUploadBo bo) {
        return toAjax(iPhotoUploadService.updateByBo(bo));
    }

    /**
     * 删除照片上传记录
     *
     * @param photoIds 主键串
     */
    @SaCheckPermission("lpcb:upload:remove")
    @Log(title = "照片上传记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{photoIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable Long[] photoIds) {
        return toAjax(iPhotoUploadService.deleteWithValidByIds(Arrays.asList(photoIds), true));
    }
}
