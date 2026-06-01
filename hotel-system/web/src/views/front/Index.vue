<template>
  <div class="home-container">
    <!-- 热门房型推荐 -->
    <div class="section">
      <el-card shadow="hover">
        <template #header>
          <div class="section-header">
            <h2>热门房型推荐</h2>
            <el-button type="primary" link @click="router.push('/roomType')">
              查看全部 <el-icon><ArrowRight /></el-icon>
            </el-button>
          </div>
        </template>
        <div class="room-list">
          <div v-for="item in roomTypes"
               :key="item.id"
               class="room-card"
               @click="router.push(`/roomTypeDetail/${item.id}`)">
            <el-image :src="item.image"
                      class="room-cover"
                      fit="cover">
              <template #error>
                <div class="image-error">图片加载失败</div>
              </template>
            </el-image>
            <div class="room-info">
              <h3>{{ item.name }}</h3>
              <div class="room-meta">
                <span class="price">¥{{ item.price}}</span>
                <div class="tags">
                  <el-tag size="small">{{ item.bedType }}</el-tag>
                  <el-tag size="small" :type="item.isWindow ? 'success' : 'info'">
                    {{ item.isWindow ? '有窗' : '无窗' }}
                  </el-tag>
                </div>
              </div>
              <div class="room-desc">
                <span><el-icon><OfficeBuilding /></el-icon> {{ item.area }}㎡</span>
                <span><el-icon><User /></el-icon> {{ item.maxOccupancy }}人</span>
              </div>
            </div>
          </div>
        </div>
      </el-card>
    </div>

    <!-- 推荐酒店 -->
    <div class="section">
      <el-card shadow="hover">
        <template #header>
          <div class="section-header">
            <h2>推荐酒店</h2>
            <el-button type="primary" link @click="router.push('/hotel')">
              查看全部 <el-icon><ArrowRight /></el-icon>
            </el-button>
          </div>
        </template>
        <div class="hotel-grid">
          <div v-for="hotel in hotels"
               :key="hotel.id"
               class="hotel-card"
               @click="router.push(`/hotelDetails/${hotel.id}`)">
            <el-image :src="hotel.image"
                      class="hotel-cover"
                      fit="cover">
              <template #error>
                <div class="image-error">图片加载失败</div>
              </template>
            </el-image>
            <div class="hotel-info">
              <h3>{{ hotel.name }}</h3>
              <div class="hotel-tags">
                <el-tag type="warning" size="small">{{ hotel.typeCode }}</el-tag>
                <el-tag v-for="(tag, index) in hotel.tab.split(',')"
                        :key="index"
                        size="small">
                  {{ tag }}
                </el-tag>
              </div>
              <div class="hotel-footer">
                <span><el-icon><Location /></el-icon> {{ hotel.address }}</span>
                <span><el-icon><Star /></el-icon> {{ hotel.decorationTime }}装修</span>
              </div>
            </div>
          </div>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import {
  ArrowRight, Location, OfficeBuilding, User, Star
} from '@element-plus/icons-vue'
import request from '@/utils/http'

const router = useRouter()

// 数据相关
const roomTypes = ref([])
const hotels = ref([])

// 获取今日价格
const getTodayPrice = (roomTypeId) => {
  // 这里实际应从room_prices表获取当日价格
  const room = roomTypes.value.find(r => r.id === roomTypeId)
  return room ? room.price : '--'
}

// 模拟图片获取
const getRoomImage = (id) => {
  return `http://localhost:1000/file/room-${id % 4 + 1}.jpg`
}

// 数据获取
const fetchData = async () => {
  try {
    // 获取房型数据
    const roomRes = await request.get('/roomType/homePage', {
      params: { pageNum: 1, pageSize: 4 }
    })
    roomTypes.value = roomRes.data?.list || []

    // 获取酒店数据
    const hotelRes = await request.get('/hotel/homePage', {
      params: { pageNum: 1, pageSize: 3 }
    })
    hotels.value = hotelRes.data?.list || []
  } catch (error) {
    console.error('数据加载失败:', error)
  }
}

onMounted(fetchData)
</script>

<style scoped>
.home-container {
  max-width: 1200px;
  margin: 20px auto;
  padding: 0 20px;
}

.section {
  margin: 30px 0;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 10px;
}

/* 房型样式 */
.room-list {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
  gap: 25px;
  padding: 15px;
}

.room-card {
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
  cursor: pointer;
  transition: transform 0.3s;
}

.room-card:hover {
  transform: translateY(-5px);
}

.room-cover {
  width: 100%;
  height: 200px;
}

.room-info {
  padding: 15px;
}

.room-info h3 {
  margin: 0 0 12px;
  color: #333;
  font-size: 18px;
}

.room-meta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.price {
  font-size: 20px;
  color: #f56c6c;
  font-weight: 600;
}

.tags {
  display: flex;
  gap: 8px;
}

.room-desc {
  display: flex;
  justify-content: space-between;
  color: #666;
  font-size: 14px;
}

.room-desc span {
  display: flex;
  align-items: center;
  gap: 4px;
}

/* 酒店样式 */
.hotel-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 25px;
  padding: 15px;
}

.hotel-card {
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
  cursor: pointer;
  transition: transform 0.3s;
}

.hotel-card:hover {
  transform: translateY(-3px);
}

.hotel-cover {
  width: 100%;
  height: 200px;
}

.hotel-info {
  padding: 15px;
}

.hotel-info h3 {
  margin: 0 0 12px;
  color: #333;
  font-size: 18px;
}

.hotel-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 12px;
}

.hotel-footer {
  display: flex;
  flex-direction: column;
  gap: 8px;
  color: #666;
  font-size: 14px;
}

.hotel-footer span {
  display: flex;
  align-items: center;
  gap: 6px;
}

.image-error {
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #f5f7fa;
  color: #909399;
  font-size: 14px;
}
</style>
