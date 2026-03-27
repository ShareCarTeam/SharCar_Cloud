import request from '../utils/request.js';

/**
 * 获取附近车辆
 * @param {Object} data - { lat, lng, distance }
 */
export const apiGetNearbyVehicles = (data) => {
  return request({
    url: '/api/vehicle/nearby',
    method: 'POST',
    data: data
  });
};

/**
 * 扫码解析车辆
 * @param {String} qrCode - 扫码原始内容
 */
export const apiScanVehicle = (qrCode) => {
  return request({
    url: '/api/vehicle/scan',
    method: 'POST',
    data: { qrCode: qrCode }
  });
};

/**
 * 获取车辆详情
 * @param {String} vehicleId - 车辆ID
 */
export const apiGetVehicle = (vehicleId) => {
  return request({
    url: `/api/vehicle/${vehicleId}`,
    method: 'GET'
  });
};
