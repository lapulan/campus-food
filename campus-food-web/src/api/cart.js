import request from '@/utils/request'
export const cartApi = {
  add: (dishId, quantity) => request.post('/cart/add', null, { params: { dishId, quantity } }),
  list: () => request.get('/cart/list'),
  updateQuantity: (cartId, quantity) => request.put('/cart/update/' + cartId, null, { params: { quantity } }),
  remove: (cartId) => request.delete('/cart/remove/' + cartId),
  clear: () => request.delete('/cart/clear'),
}
