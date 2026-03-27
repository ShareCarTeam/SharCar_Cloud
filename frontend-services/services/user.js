import request from '../utils/request.js';

/**
 * 微信登录
 * @param {Object} data - { code, userInfo, encryptedData, iv }
 */
export const apiLogin = (data) => {
  return request({
    url: '/api/user/login',
    method: 'POST',
    data: data
  });
};

/**
 * 获取用户信息
 */
export const apiGetProfile = () => {
  return request({
    url: '/api/user/profile',
    method: 'GET'
  });
};

/**
 * 绑定手机号
 * @param {Object} data - { encryptedData, iv }
 */
export const apiBindPhone = (data) => {
  return request({
    url: '/api/user/bind-phone',
    method: 'POST',
    data: data
  });
};
