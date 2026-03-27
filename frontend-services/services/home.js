import request from '../utils/request.js';

/**
 * 获取首页配置数据
 */
export const apiGetHomeData = () => {
  return request({
    url: '/api/home/data',
    method: 'GET'
  });
};
