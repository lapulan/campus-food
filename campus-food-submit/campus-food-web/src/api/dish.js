import request from '@/utils/request'
export const dishApi = {
  listByMerchant: (merchantId) => request.get('/dish/list/' + merchantId),
  categoryList: (merchantId) => request.get('/dish/category/' + merchantId),
}
