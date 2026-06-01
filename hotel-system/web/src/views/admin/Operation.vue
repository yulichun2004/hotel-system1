<template>
  <div>
    <el-space direction="vertical" alignment="left" style="width: 100%">
      <!-- 功能导航 -->
      <el-card>
        <el-tabs v-model="activeTab" @tab-change="handleTabChange">
          <el-tab-pane label="房态管理" name="rooms" />
          <el-tab-pane label="入住办理" name="checkin" />
          <el-tab-pane label="退房结算" name="checkout" />
          <el-tab-pane label="预订管理" name="reservations" />
          <el-tab-pane label="客户管理" name="customers" />
        </el-tabs>
      </el-card>

      <!-- 房态管理 -->
      <el-card v-if="activeTab === 'rooms'">
        <!-- 原有房态管理内容 -->
        <el-form :model="roomQuery" inline class="search-form">
          <el-form-item label="房间号">
            <el-input v-model="roomQuery.roomCode" clearable />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="loadRooms">搜索</el-button>
          </el-form-item>
        </el-form>
        <el-table ref="tableComponents"
                  :data="rooms"
                  tooltip-effect="dark"
                  style="width: 100%"
                  @selection-change="selectionChange"
                  border>
          <el-table-column type="selection" width="55"></el-table-column>
          <el-table-column prop="id" label="ID" width="50"></el-table-column>
          <el-table-column prop="roomCode" label="房间号"></el-table-column>
          <el-table-column prop="associationName" label="房型"></el-table-column>
          <el-table-column  prop="status" label="状态">
            <!--            <template #default="scope">-->
            <!--              <el-tag v-if="scope.row.status==='空闲'" type="success">{{ scope.row.status }}</el-tag>-->
            <!--              <el-tag v-if="scope.row.status==='已入住'" type="warning">{{ scope.row.status }}</el-tag>-->
            <!--              <el-tag v-else-if="scope.row.status==='维护中'" type="warning">{{ scope.row.status }}</el-tag>-->
            <!--            </template>-->
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间"></el-table-column>
        </el-table>
        <div style="margin-top: 20px">
          <el-pagination
              @current-change="currentChange"
              @size-change="sizeChange"
              :page-size="pageInfo.pageSize"
              :current-page="pageInfo.currentPage"
              background
              layout="total,sizes, prev, pager, next"
              :total="pageInfo.total">
          </el-pagination>
        </div>
      </el-card>

      <!-- 入住办理 -->
      <el-card v-if="activeTab === 'checkin'">
        <div class="checkin-container">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-card class="available-rooms">
                <el-input v-model="roomSearch.roomCode" placeholder="搜索房间..."
                          @keyup.enter="loadCheckinList"
                          @input="handleSearchInput"/>
                <el-table :data="checkinList" @row-click="selectRoom">
                  <el-table-column prop="roomCode" label="房号" />
                  <el-table-column prop="associationName" label="房型" />
                  <el-table-column label="状态">
                    <template #default="{row}">
                      <el-tag :type="statusColor[row.status]">{{ row.status }}</el-tag>
                    </template>
                  </el-table-column>
                </el-table>
              </el-card>
            </el-col>

            <el-col :span="12">
              <el-card class="customer-info" style="width: 500px">
                <el-form label-width="80px">
                  <el-form-item label="选择客户">
                    <el-select
                        v-model="currentCustomer.id"
                        filterable
                        placeholder="搜索或新建客户"
                        @change="handleCustomerSelect"
                    >
                      <el-option
                          v-for="c in customers"
                          :key="c.id"
                          :label="`${c.username}${c.phone ? ` (${c.phone})` : ''}`"
                          :value="c.id"
                      />
                      <el-button
                          class="create-btn"
                          type="text"
                          @click="showCustomerForm(null)"
                      >
                        + 新建客户
                      </el-button>
                    </el-select>
                  </el-form-item>
                  <el-form-item label="选择预定" v-if="paymentMethod === '预定入住'&&customerReservations.length > 0">
                    <el-select
                        v-model="selectedReservationId"
                        placeholder="请选择预定订单"
                        clearable
                    >
                      <el-option
                          v-for="reservation in customerReservations"
                          :key="reservation.id"
                          :label="`订单 ${reservation.id} (${reservation.checkInDate} - ${reservation.checkOutDate})`"
                          :value="reservation.id"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="入住日期">
                    <el-date-picker
                        v-model="checkinDates"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="入住日"
                        end-placeholder="离店日"
                    />
                  </el-form-item>

                  <el-form-item label="支付方式">
                    <el-radio-group v-model="paymentMethod">
                      <el-radio label="现金">现金</el-radio>
                      <el-radio label="余额">余额</el-radio>
                      <el-radio label="预定入住">预定入住</el-radio>
                    </el-radio-group>
                  </el-form-item>

                  <el-form-item>
                    <el-button
                        type="primary"
                        :disabled="!canSubmitCheckin"
                        :loading="checkinLoading"
                        @click="submitCheckin"
                    >
                      确认入住（房间：{{ selectedRoom ? selectedRoom.roomCode : '未选择' }}，应收：¥{{ calculateTotal }}）
                    </el-button>
                  </el-form-item>
                </el-form>
              </el-card>
            </el-col>
          </el-row>
        </div>
      </el-card>

      <!-- 退房结算 -->
      <el-card v-if="activeTab === 'checkout'">
        <el-table :data="checkoutList">
          <el-table-column prop="roomCode" label="房号" />
          <el-table-column prop="username" label="客户" />
          <el-table-column prop="days" label="入住天数"/>
          <el-table-column prop="payAmount" label="总金额" />
          <el-table-column label="操作">
            <template #default="{row}">
              <el-button-group>
                <el-button @click="showCheckoutDetail(row)">结算</el-button>
                <el-button @click="showRefundDialog(row)">退款</el-button>
              </el-button-group>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
      <!--      预定管理-->
      <el-card v-if="activeTab === 'reservations'">
        <div class="reservation-management">
          <!--          <el-input-->
          <!--              v-model="reservationsSearch"-->
          <!--              placeholder="搜索预订..."-->
          <!--              class="search-input"-->
          <!--              @keyup.enter="handleSearchReservation"-->
          <!--          />-->
          <el-table
              :data="reservations"
              border
              v-loading="loading"
              style="width: 100%"
          >
            <el-table-column prop="id" label="预订编号" width="180" />
            <el-table-column prop="roomTypeName" label="房型" />
            <el-table-column prop="status" label="状态" width="120">
              <template #default="scope">
                <el-tag :type="reservationStatusTag[scope.row.status]">
                  {{ reservationStatusMap[scope.row.status] }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="userName" label="客户姓名" />
            <el-table-column prop="createTime" label="预订日期" width="180">
              <template #default="scope">
                {{ dayjs(scope.row.createTime).format('YYYY-MM-DD') }}
              </template>
            </el-table-column>
            <el-table-column label="操作" width="200">
              <template #default="{row}">
                <el-button-group>
                  <el-button
                      v-if="row.status === '待确认'"
                      size="small"
                      @click="handleConfirmReservation(row)"
                      :disabled="row.status !== '待确认'"
                  >
                    确认
                  </el-button>
                  <el-button
                      v-if="row.status === '已确认'"
                      size="small"
                      type="danger"
                      @click="handleCancelReservation(row)"
                      :disabled="row.status === 'CANCELLED'"
                  >
                    取消
                  </el-button>
                </el-button-group>
              </template>
            </el-table-column>
          </el-table>
          <div style="margin-top: 20px">
            <el-pagination
                :current-page="reservationsPageInfo.page"
                :page-size="reservationsPageInfo.size"
                :total="reservationsPageInfo.total"
                @current-change="reservationsCurrentChange"
                @size-change="reservationsSizeChange"
                background
                layout="total, sizes, prev, pager, next"
            />
          </div>
        </div>
      </el-card>
      <!-- 客户管理 -->
      <el-card v-if="activeTab === 'customers'">
        <div class="customer-management">
          <!--          <el-input-->
          <!--              v-model="customerSearch"-->
          <!--              placeholder="搜索客户..."-->
          <!--              class="search-input"-->
          <!--              @keyup.enter="handleSearchCustomer"-->
          <!--          />-->
          <!--          <el-button type="primary" @click="showCustomerForm(null)" style="margin-bottom: 20px;margin-top: 10px">新建客户</el-button>-->
          <el-table
              :data="customers"
              border
              v-loading="loading"
              style="width: 100%"
          >
            <el-table-column prop="username" label="姓名" />
            <el-table-column prop="phone" label="电话" />
            <el-table-column prop="idType" label="证件类型">
              <template #default="{row}">
                {{ idTypeMap[row.idType] || row.idType }}
              </template>
            </el-table-column>
            <el-table-column prop="idCard" label="证件号码" />
            <el-table-column label="操作" width="180">
              <template #default="{row}">
                <el-button-group>
                  <el-button size="small" @click="showCustomerForm(row)">编辑</el-button>
                </el-button-group>
              </template>
            </el-table-column>
          </el-table>
          <div style="margin-top: 20px">
            <el-pagination
                :current-page="customerPagination.page"
                :page-size="customerPagination.size"
                :total="customerPagination.total"
                @current-change="customCurrentChange"
                @size-change="customSizeChange"
                background
                layout="total, sizes, prev, pager, next"
            />
          </div>
        </div>
      </el-card>
    </el-space>

    <!-- 客户信息弹窗 -->
    <el-dialog
        v-model="showCustomerDialog"
        :title="currentCustomer.id ? '编辑客户' : '新建客户'"
        width="600px"
    >
      <el-form
          :model="currentCustomer"
          label-width="100px"
          ref="customerForm"
          :rules="customerRules"
      >
        <el-form-item label="头像" prop="avatarUrl"
                      style="width: 100%"
                      :rules="[{required:true,message:'请选择头像',trigger:[ 'blur','change']}]">
          <MyUpLoad type="imageCard" :limit="1" :files="currentCustomer.avatarUrl"
                    @setFiles="currentCustomer.avatarUrl =$event"></MyUpLoad>
        </el-form-item>
        <el-form-item label="用户类型" prop="type"
                      :rules="[{required:true,message:'请选择类型',trigger:[ 'blur','change']}]">
          <el-select v-model="currentCustomer.type" placeholder="请选择用户类型" style="width: 180px">
            <el-option label="用户" value="USER"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="用户名" prop="username"
                      :rules="[{required:true,message:'请输入用户名',trigger:[ 'blur','change']}]">
          <el-input
              style="width: 180px"
              placeholder="请输入用户名"
              v-model.trim="currentCustomer.username"
              clearable
          >
          </el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password"
                      :rules="[{required:true,message:'请输入密码',trigger:[ 'blur','change']}]">
          <el-input
              style="width: 180px"
              placeholder="请输入密码"
              show-password
              v-model.trim="currentCustomer.password"
              clearable
          >
          </el-input>
        </el-form-item>
        <el-form-item label="昵称" prop="nickname"
                      :rules="[{required:true,message:'请输入昵称',trigger:[ 'blur','change']}]">
          <el-input
              style="width: 180px"
              placeholder="请输入昵称"
              v-model.trim="currentCustomer.nickname"
              clearable
          >
          </el-input>
        </el-form-item>
        <el-form-item label="姓名" prop="username">
          <el-input v-model="currentCustomer.idName" />
        </el-form-item>
        <el-form-item label="联系电话" prop="phone">
          <el-input v-model="currentCustomer.phone" />
        </el-form-item>
        <el-form-item label="证件类型" prop="idType">
          <el-select v-model="currentCustomer.idType">
            <el-option label="身份证" value="身份证" />
            <el-option label="护照" value="护照" />
          </el-select>
        </el-form-item>
        <el-form-item label="证件号码" prop="idCard">
          <el-input v-model="currentCustomer.idCard" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showCustomerDialog = false">取消</el-button>
        <el-button type="primary" @click="handleSaveCustomer">保存</el-button>
      </template>
    </el-dialog>

    <!-- 支付弹窗 -->
    <el-dialog
        v-model="showPaymentDialog"
        title="入住确认"
        width="500px"
    >
      <div class="payment-content">
        <!-- 支付信息区块 -->
        <div class="payment-item">
          <span class="payment-label">房号：</span>
          <span class="payment-value">{{ currentOrder.roomCode || '-' }}</span>
        </div>
        <div class="payment-item highlight">
          <span class="payment-label">入住时间段：</span>
          <span class="payment-value">
            {{ formatDateRange(checkinDates) }}
          </span>
        </div>
        <div class="payment-item highlight">
          <span class="payment-label">应付金额：</span>
          <span class="payment-value">¥{{ currentOrder.total || 0 }}</span>
        </div>
        <div class="payment-item">
          <span class="payment-label">支付方式：</span>
          <span class="payment-value">
        <el-tag type="success">{{ paymentMethod }}</el-tag>
      </span>
        </div>
        <div class="payment-notice">
          <el-icon><info-filled /></el-icon>
          请核对订单信息后确认支付
        </div>
      </div>
      <template #footer>
        <el-button @click="showPaymentDialog = false">取消</el-button>
        <el-button
            type="primary"
            @click="confirmPayment"
            :loading="paymentLoading"
        >
          立即支付
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import request from "@/utils/http.js";
import {ref, computed, onMounted, toRaw, watch} from 'vue'
import { ElMessage , ElMessageBox} from 'element-plus'
import dayjs from 'dayjs'
import {Delete, Edit} from "@element-plus/icons-vue";
import MyUpLoad from "@/components/MyUpload.vue";
import _ from 'lodash'


// 状态管理
const loading = ref(false)
const activeTab = ref('rooms')//tab标签
const rooms = ref([])//房间数据
const selectedRoom = ref(null); // 存储当前选中的房间信息
const customers = ref([])//客户数据
const  checkinList=  ref([])//空闲房间
const reservations = ref([])//预订数据
const checkoutList = ref([])//退房结算列表
const currentCustomer = ref({})//当前客户
const currentOrder = ref({})//当前订单
const currentPayment = ref({})//当前支付信息
const checkinDates = ref([]);
const paymentMethod = ref('现金');
const customerReservations = ref([]);
const selectedReservationId = ref(null);
const idTypeMap = {
  ID_CARD: '身份证',
  PASSPORT: '护照'
};
const customerRules = {
  username: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  phone: [{ required: true, message: '请输入联系电话', trigger: 'blur' }],
  idType: [{ required: true, message: '请选择证件类型', trigger: 'change' }],
  idNumber: [{ required: true, message: '请输入证件号码', trigger: 'blur' }]
};
const pageInfo = ref({
  //当前页
  pageNum: 1,
  //分页大小
  pageSize: 10,
  //总条数
  total: 0
});
const checkoutPageInfo = ref({page: 1, size: 10, total: 0})
const reservationsPageInfo = ref({page: 1, size: 10, total: 0})
const customerPagination = ref({page: 1, size: 10, total: 0})
// 搜索条件
const roomQuery = ref({
  roomCode: '',
})
const roomSearch = ref({
  roomCode: '',
  status: '空闲'
})
const checkoutSearch = ref('')
const customerSearch = ref('')
const reservationsSearch = ref('')
// 弹窗控制
const showCustomerDialog = ref(false)
const showPaymentDialog = ref(false)
function  handleTabChange() {
  if (activeTab.value === 'rooms') {
    loadRooms()
  }
  if (activeTab.value === 'checkin') {
    loadCheckinList()
  }
  if (activeTab.value === 'checkout') {
    loadCheckoutList()
  }
  if (activeTab.value === 'reservations') {
    loadReservations()
  }
  if (activeTab.value === 'customers') {
    loadCustomers()
  }
}
const handleSearchInput = _.debounce(() => {
  loadCheckinList()
}, 500)
//状态定义
const statusColor = {
  available: 'success',
  occupied: 'danger',
  cleaning: 'warning'
}
const paymentMethods = {
  现金: '现金',
  余额: '余额',
  预定入住: '预定入住'
}
const reservationStatusMap = {
  待确认: '待确认',
  已确认: '已确认',
  已取消: '已取消',
  已完成: '已完成',
  已支付: '已支付',
  已退款: '已退款',
  已结算: '已结算',
  已入住: '已入住'

}

const reservationStatusTag = {
  待确认: 'warning',
  已确认: 'success',
  已取消: 'danger',
  已完成: 'info',
  已支付: 'success',
  已退款: 'warning',
  已结算: 'info',
  已入住: 'success'
}
/**
 * 选择分页
 * @param e
 */
function currentChange(e) {
  pageInfo.value.pageNum = e
  loadRooms()
}
/**
 * 改变分页数量
 * @param e
 */
function sizeChange(e) {
  pageInfo.value.pageSize = e
  loadRooms()
  console.log(e)
}
function reservationsCurrentChange(e) {
  reservationsPageInfo.value.pageNum = e
  loadReservations()
}
function reservationsSizeChange(e) {
  reservationsPageInfo.value.pageSize = e
  loadReservations()
  console.log(e)
}
function customCurrentChange(e) {
  customerPagination.value.pageNum = e
  loadCustomers()
}
function customSizeChange(e) {
  customerPagination.value.pageSize = e
  loadCustomers()
  console.log(e)
}
function checkoutSizeChange(e) {
  checkoutPageInfo.value.pageSize = e
  loadCheckoutList()
  console.log(e)
}
function checkoutCurrentChange(e) {
  checkoutPageInfo.value.pageNum = e
  loadCheckoutList()
}
const customerForm = ref(null)


// 调用API获取房间数据
const loadRooms = async () => {
  getRoomPageList();
}
// 调用API获取客户数据
const loadCustomers = async () => {
  getUserPageList();
}
// 调用API办理入住数据
const loadCheckinList = async () => {
  getCheckinPageList();
}
// 调用API办理退房数据
const loadCheckoutList = async () => {
  getCheckoutPageList();
}
// 调用API获取客户数据
const loadReservations = async () => {
  getReservationsPageList();
}
/**
 * 获取房间分页数据
 */
function getRoomPageList() {
  let data = Object.assign(toRaw(roomQuery.value), toRaw(pageInfo.value))
  request.get("/room/page", {
    params: data
  }).then(res => {
    rooms.value = res.data.list
    pageInfo.value.total = res.data.total
  })
}
/**
 * 获取用户分页数据
 */
function getUserPageList() {
  let data = Object.assign(toRaw(customerSearch.value), toRaw(customerPagination.value))
  request.get("/user/page", {
    params: data
  }).then(res => {
    customers.value = res.data.list
    customerPagination.value.total = res.data.total
  })
}
/**
 * 获取未入住数据
 */
function getCheckinPageList() {
  let data = {status:'空闲',roomCode: roomSearch.value.roomCode};
  request.get("/room/lists", {
    params: data
  }).then(res => {
    checkinList.value = res.data
  })
}
/**
 * 获取已入住分页数据
 */
function getCheckoutPageList() {
  let data = Object.assign(toRaw(checkoutSearch.value), toRaw(checkoutPageInfo.value))
  data.status = '入住中'
  request.get("/stayHistory/page", {
    params: data
  }).then(res => {
    checkoutList.value = res.data.list
    checkoutPageInfo.value.total = res.data.total
  })
}
/**
 * 获取预定信息分页数据
 */
function getReservationsPageList() {
  let data = Object.assign(toRaw(reservationsSearch.value), toRaw(reservationsPageInfo.value))
  data.typeCode = '预定'
  request.get("/orderInfo/page", {
    params: data
  }).then(res => {
    reservations.value = res.data.list
    reservationsPageInfo.value.total = res.data.total
  })
}
const formatDateRange = (dates) => {
  if (!dates || dates.length !== 2) return '-';
  return `${dayjs(dates[0]).format('YYYY-MM-DD')} 至 ${dayjs(dates[1]).format('YYYY-MM-DD')}`;
};

const showCustomerForm = (customer) => {
  currentCustomer.value = customer ? { ...customer } : {}
  showCustomerDialog.value = true
}
const calculateTotal = computed(() => {
  // 确保所有必要数据存在且有效
  if (
      currentOrder.value?.price && // 存在价格
      checkinDates.value?.length === 2 && // 选择两个日期
      dayjs(checkinDates.value[0]).isValid() && // 入住日有效
      dayjs(checkinDates.value[1]).isValid() // 离店日有效
  ) {
    const days = dayjs(checkinDates.value[1]).diff(checkinDates.value[0], 'day');
    return days * currentOrder.value.price;
  }
  return 0; // 条件不满足返回0
});

const canSubmitCheckin = computed(() => {
  return currentOrder.value && currentCustomer.value.id && checkinDates.value;
});

// const saveCustomer = async () => {
//   try {
//     if (currentCustomer.value.id) {
//       // 更新客户
//     } else {
//       // 新建客户
//     }
//     ElMessage.success('客户信息已保存')
//     showCustomerDialog.value = false
//     loadCustomers()
//   } catch (error) {
//     ElMessage.error('保存失败')
//   }
// }
//保存客户信息
const handleSaveCustomer = async () => {
  try {
    if (currentCustomer.value.id){
      request.put("/user/update", currentCustomer.value);
    } else {
      request.post("/user/add", currentCustomer.value);
    }
    ElMessage.success('客户信息保存成功');
    currentCustomer.value = {};
    showCustomerDialog.value = false;
    loadCustomers();
  } catch (error) {
    ElMessage.error('客户信息保存失败');
  }
};
const submitCheckin = () => {
  // 新增：验证订单选择
  if (paymentMethod.value === '预定入住' && !selectedReservationId.value) {
    ElMessage.warning('请选择预定订单');
    return;
  }
  showPaymentDialog.value = true
}

const confirmPayment = async () => {
  try {
    console.log(selectedReservationId.value)
    let data = {
      roomId: currentOrder.value.id,
      userId: currentCustomer.value.id,
      code: paymentMethod.value,
      orderId:selectedReservationId.value,
      amount: calculateTotal.value,
      checkinTime: dayjs(checkinDates.value[0]).format('YYYY-MM-DD'),
      checkoutTime: dayjs(checkinDates.value[1]).format('YYYY-MM-DD')
    }
    let isPay = false
    // 调用支付API
    request.get("/payment/pay", {
      params: data
    }).then(res => {
      if(res.code===200){
        isPay= true;
      }
    })
    ElMessage.success('支付成功')
    showPaymentDialog.value = false
    loadRooms();          // 房态
    loadCheckinList();    // 可入住房间
    loadCheckoutList();   // 退房列表
    loadReservations();   // 预定列表
    // 清空已选数据
    selectedReservationId.value = null;
    currentCustomer.value = {};
    checkinDates.value = [];
  } catch (error) {
    ElMessage.error('支付失败')
  }
}
//结算
const showCheckoutDetail = async (row) => {
  ElMessageBox.confirm('确定要结算退房吗？', '结算确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    settleOrder(row.orderId);
  }).catch(() => {
    ElMessage.info('已取消结算退房');
  });
};

//退款
const showRefundDialog = (row) => {
  ElMessageBox.confirm('确定要退款吗？', '退款确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    refundOrder(row.orderId);
  }).catch(() => {
    ElMessage.info('已取消退款');
  });
};

const refundOrder = (orderId) => {
  request.get("/payment/refund/"+orderId).then(res => {
    if(res.code===200){
      ElMessage.success('退款成功');
      loadCheckoutList();
    }else {
      ElMessage.error('退款失败');
    }
  })
};
const settleOrder = (orderId) => {
  let data={
    orderId:orderId
  }
  request.get("/payment/settle/"+orderId).then(res => {
    if(res.code===200){
      ElMessage.success('结算退房成功');
      loadCheckoutList();
    }else {
      ElMessage.error('结算退房失败');
    }
  })
};
const handleCustomerSelect = (customerId) => {
  const selectedCustomer = customers.value.find(c => c.id === customerId);
  if (selectedCustomer) {
    currentCustomer.value = { ...selectedCustomer };
    // 查询该客户的预定订单
    try {
      request.post("/orderInfo/lists",{ userId: customerId,status:'已确认' }).then(res => {
        customerReservations.value = res.data;
      })
    } catch (error) {
      ElMessage.error('获取预定订单失败');
    }
  } else {
    currentCustomer.value = {};  // 清空无效选择
  }
};
const selectRoom = (room) => {
  selectedRoom.value = room; // 存储选中的房间
  currentOrder.value = {
    ...room,
    checkinDate: dayjs().format('YYYY-MM-DD'),
    checkoutDate: dayjs().add(1, 'day').format('YYYY-MM-DD')
  };
  console.log(currentOrder);
};
//确认预定
const handleConfirmReservation = async (row) => {
  try {
    await request.post("/orderInfo/confirm", { id: row.id });
    ElMessage.success('预订确认成功');
    loadReservations();
    handleTabChange();
  } catch (error) {
    ElMessage.error('预订确认失败');
  }
};
//取消预定
const handleCancelReservation = async (row) => {
  try {
    await request.post("/orderInfo/cancel", { id: row.id });
    ElMessage.success('预订取消成功');
    loadReservations();
  } catch (error) {
    ElMessage.error('预订取消失败');
  }
};
// 搜索
const handleSearchCustomer = () => {
  customerPagination.page = 1
  loadCustomers()
}
const handleSearchReservation = () => {
  reservationsPageInfo.page = 1
  loadReservations()
}
// 生命周期钩子
onMounted(() => {
  loadRooms()
  loadCustomers()
})
// 监听搜索条件变化
watch(customerSearch, (newVal, oldVal) => {
  if (newVal !== oldVal) {
    getUserPageList()
  }
})
</script>

<style scoped>
/* 支付弹窗样式 */
.payment-dialog {
  .payment-content {
    padding: 15px 20px;

    .payment-item {
      display: flex;
      align-items: center;
      margin-bottom: 18px;
      font-size: 15px;

      .payment-label {
        color: #606266;
        width: 90px;
        text-align: right;
      }

      .payment-value {
        flex: 1;
        color: #303133;
      }

      &.highlight .payment-value {
        color: #f56c6c;
        font-size: 18px;
        font-weight: 500;
      }
    }

    .payment-notice {
      margin-top: 25px;
      padding: 10px;
      background: #f4f4f5;
      border-radius: 4px;
      color: #909399;
      display: flex;
      align-items: center;

      .el-icon {
        margin-right: 8px;
      }
    }
  }
}
.checkin-container {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

.available-rooms {
  height: 600px;
  overflow-y: auto;
}

.customer-info {
  height: 100%;
}

.create-btn {
  padding: 0 10px;
}

.payment-summary {
  padding: 20px;
  background: #f8f9fa;
  border-radius: 8px;
}

.card-payment {
  margin-top: 20px;
  padding: 15px;
  background: #fff;
  border-radius: 6px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}
</style>