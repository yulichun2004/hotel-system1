<template>
  <div class="location-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2 class="page-title">智能定位</h2>
      <p class="page-subtitle">获取您的实时位置并在地图上显示目的地</p>
    </div>

    <!-- 定位和目的地输入区域 -->
    <div class="location-content">
      <!-- 用户当前位置 -->
      <div class="location-section">
        <h3 class="section-title">
          <el-icon class="section-icon"><Location/></el-icon>
          您的当前位置
        </h3>
        <div class="location-info">
          <el-alert
              v-if="!userLocation"
              type="info"
              title="正在获取位置信息..."
              show-icon
              :closable="false"
          />
          <el-alert
              v-else-if="locationError"
              type="error"
              :title="locationError"
              show-icon
              :closable="false"
          />
          <div v-else-if="userLocation" class="location-details">
            <p class="location-text">
              <strong>坐标：</strong>{{ userLocation.latitude.toFixed(6) }}, {{ userLocation.longitude.toFixed(6) }}
            </p>
            <p class="location-text" v-if="userAddress">
              <strong>地址：</strong>{{ userAddress }}
            </p>
            <el-button
                type="primary"
                size="small"
                @click="getUserLocation"
                :loading="isGettingLocation"
                class="refresh-btn"
            >
              <el-icon><RefreshRight/></el-icon>
              刷新位置
            </el-button>
          </div>
        </div>
      </div>

      <!-- 目的地输入 -->
      <div class="location-section">
        <h3 class="section-title">
          <el-icon class="section-icon"><Place/></el-icon>
          目的地
        </h3>
        <div class="destination-input">
          <el-input
              v-model="destination"
              placeholder="请输入目的地地址"
              clearable
              class="destination-text"
          >
            <template #prepend>
              <el-icon><Search/></el-icon>
            </template>
          </el-input>
          <el-button
              type="primary"
              @click="showDestination"
              :disabled="!userLocation || !destination.trim() || isCalculating"
              :loading="isCalculating"
              class="calculate-btn"
          >
            <el-icon><Odometer/></el-icon>
            显示位置
          </el-button>
        </div>
      </div>

      <!-- 地图显示 -->
      <div v-if="userLocation" class="location-section map-section">
        <h3 class="section-title">
          <el-icon class="section-icon"><Location/></el-icon>
          位置地图
        </h3>
        <div class="map-container">
          <div id="map" ref="mapContainer" class="map"></div>
        </div>
      </div>
    </div>

    <!-- 说明信息 -->
    <div class="location-notes">
      <el-alert
          type="warning"
          title="注意事项"
          show-icon
      >
        <ul>
          <li>本功能仅显示当前位置和目的地位置，不提供导航功能</li>
          <li>请确保已允许浏览器获取您的位置信息</li>
          <li>目的地位置基于模拟数据，实际使用时需调用地理编码API</li>
        </ul>
      </el-alert>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue';
import { ElMessage } from 'element-plus';
import { Location, Place, Search, Odometer, Timer, RefreshRight } from '@element-plus/icons-vue';

// 用户位置信息
const userLocation = ref(null);
const userAddress = ref('');
const locationError = ref('');
const isGettingLocation = ref(false);

// 目的地信息
const destination = ref('');
const destinationCoords = ref(null);
const isCalculating = ref(false);

// 地图相关
const mapContainer = ref(null);
let map = null;
let userMarker = null;
let destinationMarker = null;
let mapKey = 'R5EBZ-VBOWZ-6PYX3-ZJ2GP-NO5CJ-4IFFU'; // 腾讯地图API密钥

// 动态加载腾讯地图API
const loadTencentMapAPI = () => {
  return new Promise((resolve, reject) => {
    if (window.TMap) {
      resolve();
      return;
    }

    const script = document.createElement('script');
    script.src = `https://map.qq.com/api/gljs?v=1.exp&key=${mapKey}`;
    script.onerror = () => reject(new Error('加载地图API失败'));
    script.onload = resolve;
    document.head.appendChild(script);
  });
};

// 初始化地图
const initMap = async () => {
  if (!mapContainer.value || !userLocation.value) return;

  try {
    await loadTencentMapAPI();

    // 初始化地图
    map = new window.TMap.Map('map', {
      center: new window.TMap.LatLng(userLocation.value.latitude, userLocation.value.longitude),
      zoom: 15,
      pitch: 0,
      rotation: 0
    });

    // 添加当前位置标记
    addUserMarker();
  } catch (error) {
    console.error('初始化地图失败:', error);
    ElMessage.error('地图加载失败，请稍后重试');
  }
};

// 添加当前位置标记
const addUserMarker = () => {
  if (!map || !userLocation.value) return;

  // 移除旧标记
  if (userMarker) {
    userMarker.remove();
  }

  // 创建当前位置标记 - 使用Canvas绘制标记
  userMarker = new window.TMap.MultiMarker({
    map,
    geometries: [{
      id: 'user-location',
      position: new window.TMap.LatLng(userLocation.value.latitude, userLocation.value.longitude),
      styleId: 'user-marker'
    }],
    styles: {
      'user-marker': {
        width: 30,
        height: 30,
        anchor: { x: 15, y: 30 },
        // 使用Canvas绘制蓝色圆形标记
        content: '<div style="width:30px;height:30px;border-radius:50%;background-color:#1E90FF;border:3px solid white;box-shadow:0 0 5px rgba(0,0,0,0.3);"></div>'
      }
    }
  });
};

// 添加目的地标记
const addDestinationMarker = () => {
  if (!map || !destinationCoords.value) return;

  // 移除旧标记
  if (destinationMarker) {
    destinationMarker.remove();
  }

  // 创建目的地标记 - 使用Canvas绘制标记
  destinationMarker = new window.TMap.MultiMarker({
    map,
    geometries: [{
      id: 'destination-location',
      position: new window.TMap.LatLng(destinationCoords.value.latitude, destinationCoords.value.longitude),
      styleId: 'destination-marker'
    }],
    styles: {
      'destination-marker': {
        width: 30,
        height: 40,
        anchor: { x: 15, y: 40 },
        // 使用Canvas绘制红色水滴状标记
        content: '<div style="width:30px;height:40px;position:relative;"><div style="width:20px;height:20px;background-color:#FF4500;border-radius:50% 50% 50% 0;transform:rotate(-45deg);position:absolute;top:5px;left:5px;"></div><div style="width:10px;height:10px;background-color:white;border-radius:50%;position:absolute;top:8px;left:8px;"></div><div style="width:0;height:0;border-left:15px solid transparent;border-right:15px solid transparent;border-top:15px solid #FF4500;position:absolute;bottom:0;"></div></div>'
      }
    }
  });

  // 调整地图视野，显示两个标记
  if (userLocation.value) {
    const bounds = new window.TMap.LatLngBounds();
    bounds.extend(new window.TMap.LatLng(userLocation.value.latitude, userLocation.value.longitude));
    bounds.extend(new window.TMap.LatLng(destinationCoords.value.latitude, destinationCoords.value.longitude));
    map.fitBounds(bounds, { padding: [50, 50, 50, 50] });
  }
};

// 获取用户当前位置
const getUserLocation = () => {
  if (!navigator.geolocation) {
    locationError.value = '您的浏览器不支持地理定位功能';
    return;
  }

  isGettingLocation.value = true;
  locationError.value = '';

  navigator.geolocation.getCurrentPosition(
    (position) => {
      userLocation.value = {
        latitude: position.coords.latitude,
        longitude: position.coords.longitude
      };
      
      // 模拟获取地址
      userAddress.value = `位置 ${userLocation.value.latitude.toFixed(4)}, ${userLocation.value.longitude.toFixed(4)}`;
      
      // 初始化地图
      initMap();
      
      isGettingLocation.value = false;
      ElMessage.success('位置获取成功');
    },
    (error) => {
      isGettingLocation.value = false;
      switch (error.code) {
        case error.PERMISSION_DENIED:
          locationError.value = '用户拒绝了位置请求';
          break;
        case error.POSITION_UNAVAILABLE:
          locationError.value = '位置信息不可用';
          break;
        case error.TIMEOUT:
          locationError.value = '获取位置超时';
          break;
        default:
          locationError.value = '获取位置时发生未知错误';
      }
      ElMessage.error(locationError.value);
    },
    {
      enableHighAccuracy: true,
      timeout: 10000,
      maximumAge: 300000
    }
  );
};

// 显示目的地位置
const showDestination = () => {
  if (!userLocation.value || !destination.trim()) {
    ElMessage.warning('请先获取位置并输入目的地');
    return;
  }

  isCalculating.value = true;

  // 模拟目的地坐标（实际项目中应调用地理编码API）
  // 这里使用随机偏移当前位置的方式模拟
  const offsetLat = (Math.random() - 0.5) * 0.1;
  const offsetLng = (Math.random() - 0.5) * 0.1;
  
  destinationCoords.value = {
    latitude: userLocation.value.latitude + offsetLat,
    longitude: userLocation.value.longitude + offsetLng
  };

  // 模拟计算延迟
  setTimeout(() => {
    isCalculating.value = false;
    ElMessage.success('目的地位置已显示在地图上');
    // 在地图上显示目的地位置
    addDestinationMarker();
  }, 1000);
};

// 页面加载时自动获取位置
onMounted(() => {
  getUserLocation();
});
</script>

<style scoped>
.location-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}

.page-header {
  text-align: center;
  margin-bottom: 30px;
  padding: 20px;
  background-color: #f8f9fa;
  border-radius: 8px;
}

.page-title {
  margin: 0 0 10px 0;
  color: #303133;
  font-size: 24px;
  font-weight: 600;
}

.page-subtitle {
  margin: 0;
  color: #606266;
  font-size: 14px;
}

.location-content {
  background-color: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  padding: 20px;
}

.location-section {
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 1px solid #ebecf0;
}

.location-section:last-child {
  border-bottom: none;
  margin-bottom: 0;
  padding-bottom: 0;
}

.section-title {
  display: flex;
  align-items: center;
  margin: 0 0 15px 0;
  color: #303133;
  font-size: 18px;
  font-weight: 500;
}

.section-icon {
  margin-right: 8px;
  color: #409eff;
}

.location-info {
  min-height: 60px;
}

.location-details {
  background-color: #f5f7fa;
  padding: 15px;
  border-radius: 6px;
  border-left: 4px solid #409eff;
}

.location-text {
  margin: 5px 0;
  color: #606266;
  font-size: 14px;
  line-height: 1.6;
}

.refresh-btn {
  margin-top: 10px;
}

.destination-input {
  display: flex;
  gap: 10px;
  align-items: center;
}

.destination-text {
  flex: 1;
}

.calculate-btn {
  white-space: nowrap;
}

/* 地图样式 */
.map-container {
  margin-top: 15px;
}

.map {
  width: 100%;
  height: 400px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.location-notes {
  margin-top: 30px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .destination-input {
    flex-direction: column;
    align-items: stretch;
  }
  
  .map {
    height: 300px;
  }
}
</style>