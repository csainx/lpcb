package com.ruoyi.lpcb.domain;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 照片上传记录对象 photo_upload
 *
 * @author prince
 * @date 2025-11-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("photo_upload")
public class PhotoUpload extends BaseEntity {

    private static final long serialVersionUID=1L;

    /**
     * 主键ID
     */
    @TableId(value = "photo_id")
    private Long photoId;
    /**
     * 对象存储主键
     */
    private Long ossId;
    /**
     * 文件名（含后缀，如IMG_001.jpg）
     */
    private String fileName;
    /**
     * 原名
     */
    private String originalName;
    /**
     * 文件后缀名
     */
    private String fileSuffix;
    /**
     * URL地址（如photos/1/北京协和医院/202405/12345/IMG_001.jpg）
     */
    private String url;
    /**
     * 医院名称
     */
    private String hospitalName;
    /**
     * 拍摄年月（格式：YYYYMM，如202405）
     */
    private String shootDate;
    /**
     * 患者病理号
     */
    private String pathologyNo;
    /**
     * 上传状态（0-上传中，1-上传成功，2-上传失败）
     */
    private Long status;
    /**
     * 逻辑删除标记（0-未删除，1-已删除，框架自动处理）
     */
    private Long isDeleted;

}
