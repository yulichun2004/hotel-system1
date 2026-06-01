<template>
  <div class="detail-container">
    <div class="detail-wrapper">
      <!-- 头部信息 -->
      <div class="header-section">
        <div class="travel-meta-header">
          <h1 class="title">{{ roomInfo.name }}</h1>
          <div class="time-meta">
            <div class="meta-item">
              <el-icon><House /></el-icon>
              <span>所属酒店：{{ hotelInfo.name }}</span>
            </div>
            <div class="meta-item">
              <el-icon><Opportunity /></el-icon>
              <span>床型：{{ roomInfo.bedType }}</span>
            </div>
            <div class="meta-item">
              <el-icon><FullScreen /></el-icon>
              <span>面积：{{ roomInfo.area }}㎡</span>
            </div>
            <div class="meta-item">
              <el-icon><User /></el-icon>
              <span>最多入住：{{ roomInfo.maxOccupancy }}人</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 封面图 -->
      <div class="cover-section">
        <el-image
            :src="roomInfo.image"
            fit="cover"
            class="main-cover"
            :preview-src-list="[roomInfo.image]"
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

      <!-- 价格信息 -->
      <div class="price-section">
        <el-row :gutter="20">
          <el-col :span="8">
            <div class="price-card">
              <div class="price-label">基准价格</div>
              <div class="price-value">¥{{ roomInfo.price }}/晚</div>
              <div class="price-tip">实际价格以日期选择为准</div>
            </div>
          </el-col>
          <el-col :span="16">
            <div class="facility-card">
              <h3>房间设施</h3>
              <div class="facility-tags">
                <el-tag v-if="roomInfo.isWindow === '有'" type="success">有窗户</el-tag>
<!--                <el-tag>24小时热水</el-tag>-->
<!--                <el-tag>独立卫浴</el-tag>-->
<!--                <el-tag>免费WiFi</el-tag>-->
<!--                <el-tag>智能电视</el-tag>-->
              </div>
            </div>
          </el-col>
        </el-row>
      </div>

      <!-- 动态价格日历 -->
      <div class="calendar-section">
        <h3 class="section-title">价格日历</h3>
        <el-calendar>
          <template #date-cell="{ data }">
            <div class="calendar-day">
              <div class="day-number">{{ data.day.split('-')[2] }}</div>
              <div class="day-price" v-if="getDatePrice(data.day)">
                ¥{{ getDatePrice(data.day) }}
              </div>
              <div class="day-empty" v-else>--</div>
            </div>
          </template>
        </el-calendar>
      </div>

      <!-- 固定预订按钮 -->
      <div class="fixed-booking">
        <el-button
            type="primary"
            size="large"
            @click="showDatePicker = true"
        >
          <el-icon><Memo /></el-icon>
          立即预订
        </el-button>
      </div>

      <!-- 日期选择弹窗 -->
      <el-dialog
          v-model="showDatePicker"
          title="选择入住日期"
          width="90%"
          :before-close="resetDatePicker"
      >
        <div class="date-picker-content">
          <el-date-picker
              v-model="dateRange"
              type="daterange"
              unlink-panels
              range-separator="至"
              start-placeholder="入住日期"
              end-placeholder="退房日期"
              format="YYYY/MM/DD"
              value-format="YYYY-MM-DD"
              @change="handleDateChange"
          />

          <div v-if="priceDetails.length > 0" class="price-details">
            <div
                v-for="(item, index) in priceDetails"
                :key="index"
                class="detail-item"
            >
              <span class="date">{{ formatDisplayDate(item.date) }}</span>
              <span class="price">¥{{ item.price }}</span>
            </div>
            <div class="price-total">
              <div class="total-line">
                <span>总房费：</span>
                <span class="total-amount">¥{{ totalPrice }}</span>
              </div>
              <div class="days-info">共 {{ stayDays }} 晚</div>
            </div>
          </div>

          <div v-else class="empty-tip">
            <el-empty description="请先选择入住日期" />
          </div>
        </div>

        <template #footer>
          <el-button @click="resetDatePicker">取消</el-button>
          <el-button
              type="primary"
              :loading="isSubmitting"
              :disabled="!dateRangeValid"
              @click="handleConfirmBooking"
          >
            确认预订（¥{{ totalPrice }}）
          </el-button>
        </template>
      </el-dialog>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import {
  House, Opportunity, User, FullScreen, Memo, Picture
} from '@element-plus/icons-vue'
import request from '@/utils/http'
import dayjs from 'dayjs'
import { ElMessage, ElMessageBox } from 'element-plus'

const route = useRoute()
const roomId = ref(route.params.id)

// 数据状态
const roomInfo = ref({
  id: '',
  name: '加载中...',
  bed_type: '',
  area: '0',
  max_occupancy: 2,
  is_window: 'true',
  image: '',
  price: 0,
  hotel_id: null
})

const hotelInfo = ref({
  name: '加载中...',
  address: '',
  phone: ''
})

// 预订相关状态
const showDatePicker = ref(false)
const dateRange = ref([])
const priceDetails = ref([])
const calendarPrices = ref({})
const isSubmitting = ref(false)

// 获取房型详细信息
const fetchRoomInfo = async () => {
  try {
    request.get("/roomType/selectById/"+roomId.value).then(res => {
      roomInfo.value = res.data
    })
    fetchHotelInfo()
    fetchPriceCalendar()
  } catch (error) {
    ElMessage.error('房型信息加载失败')
  }
}

// 获取酒店信息
const fetchHotelInfo = async () => {
  try {
    request.get("/roomType/selectByHotelId/"+roomId.value).then(res => {
      hotelInfo.value = res.data
    })
  } catch (error) {
    console.error('酒店信息加载失败:', error)
  }
}

// 获取价格日历
const fetchPriceCalendar = async () => {
  try {
    let date = {
      roomTypeId: roomId.value,
      yearDate: dayjs().format('YYYY')
    }
    request.post("/roomPrices/prices", date).then(res => {
      calendarPrices.value = res.data.reduce((acc, cur) => {
        acc[cur.timeStr] = cur.price
        return acc
      }, {})
    });
  } catch (error) {
    console.error('价格日历加载失败:', error)
  }
}

// 日期处理
const dateRangeValid = computed(() => {
  return dateRange.value?.length === 2
})

const stayDays = computed(() => {
  if (!dateRangeValid.value) return 0

  const start = dayjs(dateRange.value[0])
  const end = dayjs(dateRange.value[1])
  // 正确计算入住晚数（结束日期不计入）
  return end.diff(start, 'day')
})

// const disabledDate = (date) => {
//   return dayjs(date).isBefore(dayjs(), 'day') ||
//       !calendarPrices.value[dayjs(date).format('YYYY-MM-DD')]
// }

// 获取每日价格
const getDatePrice = (date) => {
  return calendarPrices.value[date] ?? roomInfo.value.price
}
// 重置日期选择
const resetDatePicker = () => {
  dateRange.value = []
  priceDetails.value = []
  showDatePicker.value = false
}

// 日期格式化显示
const formatDisplayDate = (dateStr) => {
  return dayjs(dateStr).format('YYYY年MM月DD日')
}

// 处理日期变化
const handleDateChange = async () => {
  try {
    // 重置价格详情
    priceDetails.value = []

    // 添加有效性检查
    if (!dateRange.value || dateRange.value.length !== 2) return

    const start = dayjs(dateRange.value[0])
    const end = dayjs(dateRange.value[1])
    const days = end.diff(start, 'day')
    // 直接使用本地价格数据
    const tempDetails = []
    for (let i = 0; i < days; i++) {
      const currentDate = start.add(i, 'day').format('YYYY-MM-DD')
      // 确保不超过结束日期
      if (dayjs(currentDate).isSameOrAfter(end)) break
      const price = calendarPrices.value[currentDate] || roomInfo.value.price
      tempDetails.push({
        date: currentDate,
        price: Number(price).toFixed(2)
      })
    }
    priceDetails.value = tempDetails
  } catch (error) {
    console.error('日期处理错误:', error)
    ElMessage.error('无法生成价格详情')
  }
}

// 计算总价
const totalPrice = computed(() => {
  return priceDetails.value.reduce((sum, item) => {
    return sum + Number(item.price || 0)
  }, 0).toFixed(2)
})

// 确认预订
const handleConfirmBooking = async () => {
  try {
    const params = {
      hotelId: hotelInfo.value.id,
      roomTypeId:  roomId.value,
      checkInDate: dayjs(dateRange.value[0]).format('YYYY-MM-DD'),
      checkOutDate: dayjs(dateRange.value[1]).format('YYYY-MM-DD'),
      totalAmount: totalPrice.value,
      status: "待确认",
      typeCode: "预定"
    }
    request.post("/orderInfo/reserve", params).then(res => {
      if (!res) {
        return
      }
      ElMessage.success('预订已确认')
      priceDetails.value = [];
      // router.push({
      //   path: '/booking/confirm',
      //   query: { orderId: order.id }
      // })
    })
  } catch (error) {
    ElMessage.error(error.response?.data?.message || '预订失败')
  } finally {
    isSubmitting.value = false
    showDatePicker.value = false
  }
}

// 初始化加载
onMounted(() => {
  fetchRoomInfo()
})
</script>

<style scoped>
.detail-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}

.header-section {
  margin-bottom: 30px;
  padding: 20px;
  background: #fff;
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.05);
}

.title {
  font-size: 28px;
  color: #303133;
  margin-bottom: 20px;
}

.time-meta {
  display: flex;
  gap: 30px;
  flex-wrap: wrap;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #606266;

  .el-icon {
    color: #409EFF;
  }
}

.cover-section {
  margin: 20px 0;
  border-radius: 12px;
  overflow: hidden;

  .main-cover {
    width: 100%;
    height: 400px;
  }
}

.price-section {
  margin: 30px 0;
  padding: 20px;
  background: #fff;
  border-radius: 12px;
}

.price-card {
  padding: 20px;
  background: #f8fafc;
  border-radius: 8px;

  .price-label {
    color: #909399;
    font-size: 14px;
  }

  .price-value {
    font-size: 32px;
    color: #f56c6c;
    font-weight: 700;
    margin: 8px 0;
  }

  .price-tip {
    color: #909399;
    font-size: 12px;
  }
}

.facility-card {
  padding: 20px;

  h3 {
    margin: 0 0 15px;
    color: #303133;
  }

  .el-tag {
    margin-right: 10px;
    margin-bottom: 10px;
  }
}

.calendar-section {
  margin: 30px 0;
  padding: 20px;
  background: #fff;
  border-radius: 12px;

  .section-title {
    font-size: 20px;
    color: #303133;
    margin-bottom: 20px;
  }
}

.calendar-day {
  text-align: center;
  padding: 5px;

  .day-number {
    font-weight: 500;
    margin-bottom: 4px;
  }

  .day-price {
    color: #f56c6c;
    font-size: 12px;
  }

  .day-empty {
    color: #c0c4cc;
    font-size: 12px;
  }
}

.fixed-booking {
  position: fixed;
  bottom: 30px;
  left: 50%;
  transform: translateX(-50%);
  z-index: 1000;

  .el-button {
    padding: 18px 40px;
    font-size: 18px;
    border-radius: 30px;
    box-shadow: 0 6px 20px rgba(64,158,255,0.3);
  }
}

.date-picker-content {
  .el-date-editor {
    width: 100%;
    margin-bottom: 20px;
  }

  .price-details {
    max-height: 300px;
    overflow-y: auto;
    padding: 10px;
    background: #f8fafc;
    border-radius: 8px;

    .detail-item {
      display: flex;
      justify-content: space-between;
      padding: 8px 0;
      border-bottom: 1px solid #ebeef5;

      .date {
        color: #606266;
      }
    }

    .price-total {
      padding-top: 15px;
      margin-top: 15px;
      border-top: 2px solid #409EFF;
      font-size: 16px;

      .total-amount {
        color: #f56c6c;
        font-weight: 700;
        margin-left: 10px;
      }

      .days {
        color: #909399;
        font-size: 14px;
      }
    }
  }
}

@media (max-width: 768px) {
  .detail-container {
    padding: 10px;
  }

  .cover-section .main-cover {
    height: 250px;
  }

  .time-meta {
    gap: 15px;
  }

  .price-card {
    margin-bottom: 20px;
  }

  .fixed-booking .el-button {
    padding: 12px 25px;
    font-size: 16px;
  }

  :deep(.el-dialog) {
    width: 95% !important;
  }
}

</style>
