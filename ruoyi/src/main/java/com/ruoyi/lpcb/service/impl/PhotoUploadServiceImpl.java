package com.ruoyi.lpcb.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.domain.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ruoyi.lpcb.domain.bo.PhotoUploadBo;
import com.ruoyi.lpcb.domain.vo.PhotoUploadVo;
import com.ruoyi.lpcb.domain.PhotoUpload;
import com.ruoyi.lpcb.mapper.PhotoUploadMapper;
import com.ruoyi.lpcb.service.IPhotoUploadService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 照片上传记录Service业务层处理
 *
 * @author prince
 * @date 2025-11-14
 */
@RequiredArgsConstructor
@Service
public class PhotoUploadServiceImpl implements IPhotoUploadService {

    private final PhotoUploadMapper baseMapper;

    /**
     * 查询照片上传记录
     */
    @Override
    public PhotoUploadVo queryById(Long photoId){
        return baseMapper.selectVoById(photoId);
    }

    /**
     * 查询照片上传记录列表
     */
    @Override
    public TableDataInfo<PhotoUploadVo> queryPageList(PhotoUploadBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PhotoUpload> lqw = buildQueryWrapper(bo);
        Page<PhotoUploadVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询照片上传记录列表
     */
    @Override
    public List<PhotoUploadVo> queryList(PhotoUploadBo bo) {
        LambdaQueryWrapper<PhotoUpload> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PhotoUpload> buildQueryWrapper(PhotoUploadBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PhotoUpload> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(bo.getHospitalName()), PhotoUpload::getHospitalName, bo.getHospitalName());
        lqw.eq(StringUtils.isNotBlank(bo.getShootDate()), PhotoUpload::getShootDate, bo.getShootDate());
        lqw.eq(StringUtils.isNotBlank(bo.getPathologyNo()), PhotoUpload::getPathologyNo, bo.getPathologyNo());
        lqw.eq(bo.getStatus() != null, PhotoUpload::getStatus, bo.getStatus());
        return lqw;
    }

    /**
     * 新增照片上传记录
     */
    @Override
    public Boolean insertByBo(PhotoUploadBo bo) {
        PhotoUpload add = BeanUtil.toBean(bo, PhotoUpload.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setPhotoId(add.getPhotoId());
        }
        return flag;
    }

    /**
     * 修改照片上传记录
     */
    @Override
    public Boolean updateByBo(PhotoUploadBo bo) {
        PhotoUpload update = BeanUtil.toBean(bo, PhotoUpload.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PhotoUpload entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 批量删除照片上传记录
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteBatchIds(ids) > 0;
    }
}
