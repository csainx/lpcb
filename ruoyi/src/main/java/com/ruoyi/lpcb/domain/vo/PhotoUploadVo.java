package com.ruoyi.lpcb.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.ruoyi.common.annotation.ExcelDictFormat;
import com.ruoyi.common.convert.ExcelDictConvert;
import lombok.Data;
import java.util.Date;

import java.io.Serializable;

/**
 * 照片上传记录视图对象 photo_upload
 *
 * @author prince
 * @date 2025-11-14
 */
@Data
@ExcelIgnoreUnannotated
public class PhotoUploadVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @ExcelProperty(value = "主键ID")
    private Long photoId;

    /**
     * 文件名（含后缀，如IMG_001.jpg）
     */
    @ExcelProperty(value = "文件名", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "含=后缀，如IMG_001.jpg")
    private String fileName;

    /**
     * 原名
     */
    @ExcelProperty(value = "原名")
    private String originalName;

    /**
     * 文件后缀名
     */
    @ExcelProperty(value = "文件后缀名")
    private String fileSuffix;

    /**
     * URL地址（如photos/1/北京协和医院/202405/12345/IMG_001.jpg）
     */
    @ExcelProperty(value = "URL地址", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "如=photos/1/北京协和医院/202405/12345/IMG_001.jpg")
    private String url;

    /**
     * 医院名称
     */
    @ExcelProperty(value = "医院名称")
    private String hospitalName;

    /**
     * 拍摄年月（格式：YYYYMM，如202405）
     */
    @ExcelProperty(value = "拍摄年月", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "格=式：YYYYMM，如202405")
    private String shootDate;

    /**
     * 患者病理号
     */
    @ExcelProperty(value = "患者病理号")
    private String pathologyNo;

    /**
     * 上传状态（0-上传中，1-上传成功，2-上传失败）
     */
    @ExcelProperty(value = "上传状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=-上传中，1-上传成功，2-上传失败")
    private Long status;


}
