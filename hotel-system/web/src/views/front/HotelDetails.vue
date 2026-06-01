<template>
  <div class="detail-container">
    <div class="detail-wrapper">
      <!-- 头部信息 -->
      <div class="header-section">
        <div class="travel-meta-header">
          <h1 class="title">{{ info.name }}</h1>
          <div class="time-meta">
            <div class="meta-item">
              <el-icon><Calendar /></el-icon>
              <span>装修时间：{{ info.decoration_time }}年</span>
            </div>
            <div class="meta-item">
              <el-icon><Location /></el-icon>
              <span>{{ info.address || '地址未填写' }}</span>
            </div>
            <div class="meta-item">
              <el-icon><Phone /></el-icon>
              <span>{{ info.phone || '电话未填写' }}</span>
            </div>
            <div class="meta-item">
              <span>{{ info.tab }}</span>
            </div>
            <div class="meta-item">
              <span>{{ info.type_code }}</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 封面图 -->
      <div class="cover-section">
        <el-image
            :src="info.image"
            fit="cover"
            class="main-cover"
            :preview-src-list="[info.image]"
            :hide-on-click-modal="true"
            preview-teleported
        >
          <template #error>
            <div class="cover-error">
              <el-icon><Picture /></el-icon>
              <span>封面加载失败</span>
            </div>
          </template>
        </el-image>
      </div>

      <!-- 内容区域 -->
      <div class="content-section">
        <article class="travel-content" v-html="info.detail"></article>
      </div>

      <!-- 房型展示部分 -->
      <div class="room-type-section">
        <h2 class="section-title">酒店房型</h2>
        <el-row :gutter="20" class="room-list">
          <el-col
              v-for="room in roomList"
              :key="room.id"
              :xs="24" :sm="12" :md="8" :lg="6"
              class="room-item"
          >
            <el-card
                shadow="hover"
                class="room-card"
            >
              <div class="room-cover">
                <el-image
                    :src="room.image"
                    fit="cover"
                    class="cover-image"
                >
                  <template #error>
                    <div class="image-error">
                      <el-icon><Picture /></el-icon>
                      <span>图片加载失败</span>
                    </div>
                  </template>
                </el-image>
                <div class="price-tag">
                  ¥{{ room.price }}<span class="unit">/晚</span>
                </div>
              </div>

              <div class="room-info">
                <h3 class="room-name">{{ room.name }}</h3>
                <div class="room-meta">
                  <div class="meta-item">
                    <el-icon class="meta-icon"><House /></el-icon>
                    <div class="meta-content">
                      <span class="meta-label">面积</span>
                      <span class="meta-value">{{ room.area }}㎡</span>
                    </div>
                  </div>
                  <div class="meta-item">
                    <el-icon class="meta-icon"><Opportunity /></el-icon>
                    <div class="meta-content">
                      <span class="meta-label">床型</span>
                      <span class="meta-value">{{ room.bed_type }}</span>
                    </div>
                  </div>
                  <div class="meta-item">
                    <el-icon class="meta-icon"><Setting /></el-icon>
                    <div class="meta-content">
                      <span class="meta-label">窗户：</span>
                      <span class="meta-value">{{ room.isWindow }}</span>
                    </div>
                  </div>
                </div>

                <el-button
                    type="primary"
                    class="book-btn"
                    @click.stop="goToRoomDetail(room.id)"
                >
                  <el-icon><Memo /></el-icon>
                  立即预定
                </el-button>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import request from '@/utils/http.js'
import {
  Calendar,
  Location,
  Phone,
  House,
  Opportunity,
  Setting,
  Memo,
  Picture
} from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()
const id = ref(route.params.id)
const info = ref({})
const roomList = ref([])

// 获取酒店信息
const getInfo = () => {
  request.get(`/hotel/selectById/${id.value}`).then(res => {
    info.value = res.data
  })
}

// 获取房型列表
const getRoomList = () => {
  request.get('/roomType/page', {
    params: {
      associationId: id.value,
      pageNum: 1,
      pageSize: 10
    }
  }).then(res => {
    roomList.value = res.data.list
  })
}

// 跳转房型详情
const goToRoomDetail = (roomId) => {
  router.push({
    path: '/roomTypeDetail/'+roomId,
    query: { hotelId: id.value }
  })
}

// 初始化加载
getInfo()
getRoomList()
</script>

<style scoped>
.detail-container {
  background: #f5f7fa;
  min-height: 100vh;
  padding: 20px 0;
}

.detail-wrapper {
  max-width: 1200px;
  margin: 0 auto;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.08);
  overflow: hidden;
}

.header-section {
  padding: 32px 40px 24px;
  border-bottom: 1px solid rgba(0,0,0,0.05);
}

.title {
  font-size: 2.2rem;
  color: #303133;
  margin-bottom: 1.2rem;
  font-weight: 600;
}

.time-meta {
  display: flex;
  gap: 2rem;
  flex-wrap: wrap;
  margin-top: 1rem;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #606266;
  font-size: 0.95rem;
}

.cover-section {
  margin: 0 40px;
  border-radius: 8px;
  overflow: hidden;
  height: 480px;
}

.main-cover {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.cover-error {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  color: #909399;
}

.content-section {
  padding: 32px 40px;
}

.room-type-section {
  padding: 0 40px 40px;
}

.section-title {
  font-size: 24px;
  color: #303133;
  margin-bottom: 30px;
  padding-bottom: 15px;
  border-bottom: 2px solid #eee;
  position: relative;
}

.section-title::after {
  content: '';
  position: absolute;
  bottom: -2px;
  left: 0;
  width: 60px;
  height: 2px;
  background: #409EFF;
}

.room-list {
  margin-top: 20px;
}

.room-item {
  padding: 10px;
}

.room-card {
  height: 420px;
  display: flex;
  flex-direction: column;
  transition: all 0.3s ease;
  border-radius: 8px !important;
}

.room-cover {
  height: 180px;
  position: relative;
  border-radius: 8px 8px 0 0;
  overflow: hidden;
}

.cover-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.price-tag {
  position: absolute;
  bottom: 15px;
  left: 15px;
  background: rgba(255,255,255,0.9);
  padding: 8px 16px;
  border-radius: 24px;
  font-weight: 600;
  color: #409EFF;
  display: flex;
  align-items: baseline;
}

.unit {
  font-size: 12px;
  margin-left: 4px;
  color: #909399;
}

.room-info {
  flex: 1;
  padding: 16px;
  display: flex;
  flex-direction: column;
}

.room-name {
  font-size: 16px;
  color: #303133;
  margin: 0 0 12px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.room-meta {
  flex: 1;
  overflow-y: auto;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 12px;
}

.meta-icon {
  font-size: 20px;
  color: #409EFF;
  padding: 8px;
  background: rgba(64,158,255,0.1);
  border-radius: 8px;
}

.meta-label {
  font-size: 12px;
  color: #909399;
}

.meta-value {
  font-size: 14px;
  color: #303133;
  font-weight: 500;
}

.book-btn {
  margin-top: auto;
  width: 100%;
}

.image-error {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  color: #909399;
}

@media (max-width: 768px) {
  .room-card {
    height: 380px;
  }

  .room-cover {
    height: 150px;
  }

  .header-section,
  .content-section,
  .cover-section {
    padding: 20px;
  }

  .title {
    font-size: 1.8rem;
  }
}
</style>