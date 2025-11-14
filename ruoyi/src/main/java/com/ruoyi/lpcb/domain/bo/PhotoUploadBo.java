package com.ruoyi.lpcb.domain.bo;

import com.ruoyi.common.core.validate.AddGroup;
import com.ruoyi.common.core.validate.EditGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;
import javax.validation.constraints.*;

import java.util.Date;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 照片上传记录业务对象 photo_upload
 *
 * @author prince
 * @date 2025-11-14
 */

@Data
@EqualsAndHashCode(callSuper = true)
public class PhotoUploadBo extends BaseEntity {

    /**
     * 主键ID
     */
    @NotNull(message = "主键ID不能为空", groups = { EditGroup.class })
    private Long photoId;

    /**
     * 对象存储主键
     */
    @NotNull(message = "对象存储主键不能为空", groups = { AddGroup.class })
    private Long ossId;

    /**
     * 文件名（含后缀，如IMG_001.jpg）
     */
    @NotBlank(message = "文件名（含后缀，如IMG_001.jpg）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fileName;

    /**
     * 原名
     */
    @NotBlank(message = "原名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String originalName;

    /**
     * 文件后缀名
     */
    @NotBlank(message = "文件后缀名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fileSuffix;

    /**
     * URL地址（如photos/1/北京协和医院/202405/12345/IMG_001.jpg）
     */
    @NotBlank(message = "URL地址（如photos/1/北京协和医院/202405/12345/IMG_001.jpg）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String url;

    /**
     * 医院名称
     */
    @NotBlank(message = "医院名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hospitalName;

    /**
     * 拍摄年月（格式：YYYYMM，如202405）
     */
    @NotBlank(message = "拍摄年月（格式：YYYYMM，如202405）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String shootDate;

    /**
     * 患者病理号
     */
    @NotBlank(message = "患者病理号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pathologyNo;

    /**
     * 上传状态（0-上传中，1-上传成功，2-上传失败）
     */
    @NotNull(message = "上传状态（0-上传中，1-上传成功，2-上传失败）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long status;

    /**
     * 逻辑删除标记（0-未删除，1-已删除，框架自动处理）
     */
    @NotNull(message = "逻辑删除标记（0-未删除，1-已删除，框架自动处理）不能为空", groups = { AddGroup.class })
    private Long isDeleted;


}
