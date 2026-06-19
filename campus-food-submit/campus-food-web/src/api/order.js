import request from '@/utils/request'
export const orderApi = {
  create: (address, remark) => request.post('/order/create', null, { params: { address, remark } }),
  list: () => request.get('/order/list'),
  detail: (orderId) => request.get('/order/detail/' + orderId),
  updateStatus: (orderId, status) => request.put('/order/status/' + orderId, null, { params: { status } }),
}
