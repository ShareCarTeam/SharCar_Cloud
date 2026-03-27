import request from '../utils/request.js';

/**
 * 创建订单（确认用车）
 * @param {String} vehicleId - 车辆ID
 */
export const apiCreateOrder = (vehicleId) => {
  return request({
    url: '/api/order/create',
    method: 'POST',
    data: { vehicleId: vehicleId }
  });
};

/**
 * 获取当前进行中订单
 */
export const apiGetCurrentOrder = () => {
  return request({
    url: '/api/order/current',
    method: 'GET'
  });
};

/**
 * 获取订单详情
 * @param {String} orderId - 订单ID
 */
export const apiGetOrder = (orderId) => {
  return request({
    url: `/api/order/${orderId}`,
    method: 'GET'
  });
};

/**
 * 获取订单列表
 * @param {Object} data - { status, page, pageSize }
 */
export const apiGetOrderList = (data) => {
  return request({
    url: '/api/order/list',
    method: 'GET',
    data: data
  });
};

/**
 * 申请归还车辆
 * @param {String} orderId - 订单ID
 */
export const apiReturnOrder = (orderId) => {
  return request({
    url: `/api/order/${orderId}/return`,
    method: 'POST'
  });
};

/**
 * 查询归还状态（RFID 轮询）
 * @param {String} orderId - 订单ID
 */
export const apiGetReturnStatus = (orderId) => {
  return request({
    url: `/api/order/${orderId}/return-status`,
    method: 'GET'
  });
};
