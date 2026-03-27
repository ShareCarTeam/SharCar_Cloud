import request from '../utils/request.js';

/**
 * 订单支付
 * @param {Object} data - { orderId, payMethod }
 */
export const apiPayOrder = (data) => {
  return request({
    url: '/api/payment/pay',
    method: 'POST',
    data: data
  });
};

/**
 * 余额充值
 * @param {Number} amount - 充值金额
 */
export const apiRecharge = (amount) => {
  return request({
    url: '/api/payment/recharge',
    method: 'POST',
    data: { amount: amount }
  });
};

/**
 * 查询余额
 */
export const apiGetBalance = () => {
  return request({
    url: '/api/payment/balance',
    method: 'GET'
  });
};

/**
 * 收支记录列表
 * @param {Object} data - { page, pageSize }
 */
export const apiGetPaymentRecords = (data) => {
  return request({
    url: '/api/payment/records',
    method: 'GET',
    data: data
  });
};
