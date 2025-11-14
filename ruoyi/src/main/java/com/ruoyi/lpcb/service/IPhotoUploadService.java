package com.ruoyi.lpcb.service;

import com.ruoyi.lpcb.domain.PhotoUpload;
import com.ruoyi.lpcb.domain.vo.PhotoUploadVo;
import com.ruoyi.lpcb.domain.bo.PhotoUploadBo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 照片上传记录Service接口
 *
 * @author prince
 * @date 2025-11-14
 */
public interface IPhotoUploadService {

    /**
     * 查询照片上传记录
     */
    PhotoUploadVo queryById(Long photoId);

    /**
     * 查询照片上传记录列表
     */
    TableDataInfo<PhotoUploadVo> queryPageList(PhotoUploadBo bo, PageQuery pageQuery);

    /**
     * 查询照片上传记录列表
     */
    List<PhotoUploadVo> queryList(PhotoUploadBo bo);

    /**
     * 新增照片上传记录
     */
    Boolean insertByBo(PhotoUploadBo bo);

    /**
     * 修改照片上传记录
     */
    Boolean updateByBo(PhotoUploadBo bo);

    /**
     * 校验并批量删除照片上传记录信息
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
