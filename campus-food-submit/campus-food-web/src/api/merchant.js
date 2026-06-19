import request from '@/utils/request'
export const merchantApi = {
  list: () => request.get('/merchant/list'),
  detail: (id) => request.get('/merchant/detail/' + id),
}
