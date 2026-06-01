<template>
  <div class="travel-container">
    <!-- 搜索区 -->
    <el-card class="search-card" shadow="never">
      <div class="search-wrapper">
        <el-input
            v-model="searchForm.name"
            placeholder="搜索房型名称"
            class="search-input"
            size="large"
        >
          <template #prefix>
            <el-icon><Search /></el-icon>
          </template>
        </el-input>
        <el-button type="primary" size="large" @click="search">
          搜索
        </el-button>
      </div>
    </el-card>

    <!-- 房型列表 -->
    <el-row :gutter="20" class="note-list">
      <el-col
          v-for="item in listData"
          :key="item.id"
          :xs="24" :sm="12" :md="8" :lg="6"
          class="note-item"
      >
        <el-card
            shadow="hover"
            class="note-card"
            @click="router.push('/roomTypeDetail/'+item.id)"
        >
          <!-- 封面图 -->
          <div class="card-cover">
            <el-image
                :src="item.image"
                fit="cover"
                class="cover-image"
            >
              <template #error>
                <div class="image-error">
                  <el-icon><Picture/></el-icon>
                  <span>图片加载失败</span>
                </div>
              </template>
            </el-image>
            <div >
              {{ item.name }}
            </div>
            <!-- 价格标签 -->
            <div class="price-tag">
              ¥{{ item.price }}<span class="unit">/晚</span>
            </div>
          </div>

          <!-- 底部信息 -->
          <div class="card-footer">
            <div class="travel-info">
              <h4 class="note-title">{{ item.roomCode }}</h4>
              <div class="room-meta">
                <div class="meta-item">
                  <el-icon><House /></el-icon>
                  <span>{{ item.area }}㎡</span>
                </div>
                <div class="meta-item">
                  <el-icon><Opportunity /></el-icon>
                  <span>{{ item.bedType || '暂无' }}</span>
                </div>
                <div class="meta-item">
                  <el-icon><View /></el-icon>
                  <span>{{ item.isWindow ? '有窗' : '无窗' }}</span>
                </div>
                <div class="meta-item">
                  <el-icon><User /></el-icon>
                  <span>住{{ item.maxOccupancy }}人</span>
                </div>
              </div>
              <el-button
                  type="primary"
                  class="book-btn"
                  @click="handleBook(item)"
              >
                <el-icon><Memo /></el-icon>
                立即预定
              </el-button>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 分页 -->
    <div class="pagination-wrapper">
      <el-pagination
          background
          layout="prev, pager, next, jumper"
          :page-size="pageInfo.pageSize"
          :current-page="pageInfo.currentPage"
          :total="pageInfo.total"
          @current-change="currentChange"
      />
    </div>
  </div>
</template>

<script setup>
import request from "@/utils/http.js";
import { House, Opportunity, View, User, Memo, Search, Picture } from '@element-plus/icons-vue'
import { ref, toRaw } from "vue";
import { ElMessage } from "element-plus";
import router from "@/router/index.js";

const listData = ref([]);
const pageInfo = ref({
  pageNum: 1,
  pageSize: 12,
  total: 0
});
const searchForm = ref({
  roomCode: undefined,
});

function getPageList() {
  const data = Object.assign(toRaw(searchForm.value), toRaw(pageInfo.value))
  request.get("/roomType/page", {
    params: data
  }).then(res => {
    listData.value = res.data.list
    pageInfo.value.total = res.data.total
  })
}

const handleBook = (item) => {
  router.push({
    path: '/booking',
    query: { roomId: item.id }
  })
}

function currentChange(e) {
  pageInfo.value.pageNum = e
  getPageList()
}

function search() {
  pageInfo.value.pageNum = 1
  getPageList()
}

getPageList()
</script>

<style scoped>
.travel-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.search-card {
  margin-bottom: 30px;
  border-radius: 8px;
}

.search-wrapper {
  display: flex;
  gap: 15px;
  padding: 10px 0;
}

.note-list {
  margin: 20px -10px;
}

.note-card {
  border-radius: 12px;
  overflow: hidden;
  transition: all 0.3s ease;
  margin-bottom: 20px;
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.note-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 6px 16px rgba(0, 0, 0, 0.12);
}

.card-cover {
  height: 200px;
  position: relative;
}

.cover-image {
  width: 100%;
  height: 100%;
  border-radius: 12px 12px 0 0;
}

.image-error {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
  color: #909399;
}

.price-tag {
  position: absolute;
  bottom: 15px;
  left: 15px;
  background: rgba(255, 255, 255, 0.95);
  padding: 8px 16px;
  border-radius: 24px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  font-weight: 600;
  color: #409EFF;
}

.price-tag .unit {
  font-size: 12px;
  margin-left: 4px;
  color: #909399;
}

.card-footer {
  flex: 1;
  padding: 16px;
  display: flex;
  flex-direction: column;
}

.note-title {
  font-size: 16px;
  line-height: 1.4;
  margin: 0 0 12px;
  color: #303133;
  display: -webkit-box;
  -webkit-line-clamp: 1;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.room-meta {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 12px;
  margin-bottom: 16px;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: #606266;
}

.meta-item .el-icon {
  color: #409EFF;
  font-size: 18px;
}

.book-btn {
  width: 100%;
  padding: 12px;
  border-radius: 8px;
  font-weight: 500;
  transition: all 0.3s ease;
}

.book-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(64, 158, 255, 0.2);
}

.pagination-wrapper {
  margin: 40px 0;
}

@media (max-width: 768px) {
  .travel-container {
    padding: 15px;
  }

  .note-list {
    margin: 0 -5px;
  }

  .note-item {
    padding: 5px !important;
    display: flex;
    min-height: 420px;
  }

  .room-meta {
    grid-template-columns: 1fr;
  }

  .card-cover {
    height: 180px;
    height: 200px;
    flex-shrink: 0;
  }

  .price-tag {
    padding: 6px 12px;
    font-size: 14px;
  }

  .book-btn {
    padding: 10px;
  }
}
</style>