import request from '@/utils/request'

// 查询照片上传记录列表
export function listUpload(query) {
  return request({
    url: '/lpcb/list',
    method: 'get',
    params: query
  })
}

// 查询照片上传记录详细
export function getUpload(photoId) {
  return request({
    url: '/lpcb/' + photoId,
    method: 'get'
  })
}

// 新增照片上传记录
export function addUpload(data) {
  return request({
    url: '/lpcb',
    method: 'post',
    data: data
  })
}

// 修改照片上传记录
export function updateUpload(data) {
  return request({
    url: '/lpcb',
    method: 'put',
    data: data
  })
}

// 删除照片上传记录
export function delUpload(photoId) {
  return request({
    url: '/lpcb/' + photoId,
    method: 'delete'
  })
}
