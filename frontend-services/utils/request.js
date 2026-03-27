/**
 * 小程序网络请求封装
 */
const BASE_URL = 'http://127.0.0.1:38080/sharecar-api';

const request = (options) => {
  return new Promise((resolve, reject) => {
    // 获取本地存储的 token
    const token = uni.getStorageSync('token');
    
    uni.request({
      url: BASE_URL + options.url,
      method: options.method || 'GET',
      data: options.data || {},
      header: {
        ...options.header,
        'token': token ? `Bearer ${token}` : ''
      },
      success: (res) => {
        const { code, msg, data } = res.data;
        
        if (code === 200) {
          resolve(data);
        } else if (code === 401) {
          // Token 过期或未登录
          uni.showToast({ title: '登录已过期', icon: 'none' });
          uni.removeStorageSync('token');
          // 延迟跳转到登录页
          setTimeout(() => {
            uni.navigateTo({ url: '/pages/login/login' });
          }, 1500);
          reject(msg);
        } else {
          uni.showToast({ title: msg || '服务器错误', icon: 'none' });
          reject(msg);
        }
      },
      fail: (err) => {
        uni.showToast({ title: '网络请求失败', icon: 'none' });
        reject(err);
      }
    });
  });
};

export default request;
