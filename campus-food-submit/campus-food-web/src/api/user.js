import request from '@/utils/request'
export const userApi = {
  register: (data) => request.post('/user/register', data),
  login: (data) => request.post('/user/login', data),
  getInfo: () => request.get('/user/info'),
}
