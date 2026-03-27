# 小程序端接口调用指南

本目录包含了根据《共享电动物流车 — 后端 API 接口文档》封装的小程序端服务层代码。

## 目录结构

```text
frontend-services/
├── utils/
│   └── request.js      # 网络请求封装工具类（BaseURL, Token, 拦截器）
└── services/
    ├── user.js         # 用户模块接口
    ├── vehicle.js      # 车辆模块接口
    ├── order.js        # 订单模块接口
    ├── payment.js      # 支付模块接口
    ├── credit.js       # 信用与押金模块接口
    └── home.js         # 首页模块接口
```

## 使用说明

### 1. 基础配置
在 `utils/request.js` 中修改 `BASE_URL` 为你实际的后端地址：
```javascript
const BASE_URL = 'http://your-server-ip:38080/sharecar-api';
```

### 2. 在页面中调用接口
以首页获取数据为例：

```vue
<script>
import { apiGetHomeData } from '@/services/home.js';
import { apiGetNearbyVehicles } from '@/services/vehicle.js';

export default {
  data() {
    return {
      homeData: null,
      vehicles: []
    }
  },
  onLoad() {
    this.fetchData();
  },
  methods: {
    async fetchData() {
      try {
        // 获取配置
        this.homeData = await apiGetHomeData();
        
        // 获取附近车辆
        const location = await this.getLocation();
        const res = await apiGetNearbyVehicles({
          lat: location.latitude,
          lng: location.longitude
        });
        this.vehicles = res.list;
      } catch (err) {
        console.error('加载失败', err);
      }
    }
  }
}
</script>
```

### 3. 登录与鉴权
- `apiLogin` 成功后，请将 `token` 存储到本地：`uni.setStorageSync('token', res.token)`。
- `request.js` 会自动在请求头中加入 `token: Bearer <jwt_token>`。
- 如果接口返回 `401`，工具类会自动清除本地 token 并跳转到登录页。
