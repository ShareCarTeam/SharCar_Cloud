import request from '../utils/request.js';

/**
 * 获取信用分
 */
export const apiGetCreditScore = () => {
  return request({
    url: '/api/credit/score',
    method: 'GET'
  });
};

/**
 * 信用变动记录
 * @param {Object} data - { page, pageSize }
 */
export const apiGetCreditRecords = (data) => {
  return request({
    url: '/api/credit/records',
    method: 'GET',
    data: data
  });
};

/**
 * 获取押金状态
 */
export const apiGetDeposit = () => {
  return request({
    url: '/api/credit/deposit',
    method: 'GET'
  });
};

/**
 * 缴纳押金
 * @param {Number} amount - 押金金额
 */
export const apiPayDeposit = (amount) => {
  return request({
    url: '/api/credit/deposit/pay',
    method: 'POST',
    data: { amount: amount }
  });
};

/**
 * 退还押金
 */
export const apiRefundDeposit = () => {
  return request({
    url: '/api/credit/deposit/refund',
    method: 'POST'
  });
};

/**
 * 押金流水记录
 * @param {Object} data - { page, pageSize }
 */
export const apiGetDepositRecords = (data) => {
  return request({
    url: '/api/credit/deposit/records',
    method: 'GET',
    data: data
  });
};

/**
 * 违规记录列表
 * @param {Object} data - { page, pageSize }
 */
export const apiGetViolations = (data) => {
  return request({
    url: '/api/credit/violations',
    method: 'GET',
    data: data
  });
};
