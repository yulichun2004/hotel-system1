<template>
  <div>
    <el-space direction="vertical" alignment="left" style="width: 100%">
      <el-card>
        <el-form ref="searchFormComponents" :model="searchForm" inline>
<!--          <el-form-item label="酒店" prop="hotelId" >-->
<!--            <el-select v-model="searchForm.hotelId" clearable placeholder="全部酒店" filterable>-->
<!--              <el-option-->
<!--                  v-for="hotel in hotels"-->
<!--                  :key="hotel.id"-->
<!--                  :label="hotel.name"-->
<!--                  :value="hotel.id"-->
<!--              />-->
<!--            </el-select>-->
<!--          </el-form-item>-->
          <el-form-item label="访客姓名" prop="name">
            <el-input v-model="searchForm.name" placeholder="输入姓名" clearable/>
          </el-form-item>

          <el-form-item label="手机号" prop="phone">
            <el-input v-model="searchForm.phone" placeholder="输入手机号" clearable/>
          </el-form-item>
          <el-form-item label="">
            <el-button type="primary" :icon="Search" @click="search">搜索</el-button>
            <el-button :icon="Refresh" @click="resetSearch">重置</el-button>
          </el-form-item>
        </el-form>
        <el-space>
          <el-button type="primary" @click="add" :icon="Plus">新增</el-button>
          <el-button type="danger" :icon="Delete" @click="batchDelete(null)" :disabled="selectionRows.length<=0">批量删除</el-button>
        </el-space>
      </el-card>
      <el-card>
        <el-table ref="tableComponents"
                  :data="listData"
                  tooltip-effect="dark"
                  style="width: 100%"
                  @selection-change="selectionChange"
                  border>
          <el-table-column type="selection" width="55"></el-table-column>
          <el-table-column prop="id" label="ID" width="50"></el-table-column>
<!--          <el-table-column prop="hotelName" label="酒店"></el-table-column>-->
          <el-table-column prop="name" label="姓名"></el-table-column>
          <el-table-column prop="idCard" label="身份证"></el-table-column>
          <el-table-column prop="phone" label="手机号"></el-table-column>
          <el-table-column prop="roomId" label="访问房间"></el-table-column>
          <el-table-column label="访问时间" min-width="180">
            <template #default="{row}">
              <div class="time-range">
                <div>进入：{{ formatTime(row.visitTime) }}</div>
                <div>离开：{{ formatTime(row.leaveTime) }}</div>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="登记时间"></el-table-column>
          <el-table-column fixed="right" label="操作" width="200">
            <template #default="scope">
              <el-button :icon="Edit" @click="edit(scope.$index, scope.row)">编辑</el-button>
              <el-button :icon="Delete" type="danger" @click="deleteOne(scope.$index, scope.row)">删除</el-button>
            </template>
          </el-table-column>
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
    </el-space>
    <el-dialog
        v-model="dialogOpen"
        v-if="dialogOpen"
        :title="formData.id?'编辑':'新增'"
        width="800"
    >
      <el-form ref="formRef" :model="formData" label-width="100px">
        <slot name="content">
          <el-row :gutter="20">
<!--            <el-col :span="12">-->
<!--              <el-form-item label="酒店" prop="hotelId"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">-->
<!--                <el-select-->
<!--                    v-model="formData.hotelId"-->
<!--                    placeholder="选择酒店"-->
<!--                    @change="handleHotelChange"-->
<!--                >-->
<!--                  <el-option-->
<!--                      v-for="hotel in hotels"-->
<!--                      :key="hotel.id"-->
<!--                      :label="hotel.name"-->
<!--                      :value="hotel.id"-->
<!--                  />-->
<!--                </el-select>-->
<!--              </el-form-item>-->
<!--            </el-col>-->

            <el-col :span="12">
              <el-form-item label="房间号" prop="roomId"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
                <el-select v-model="formData.roomId" placeholder="选择房间">
                  <el-option
                      v-for="room in filteredRooms"
                      :key="room.id"
                      :label="room.roomCode"
                      :value="room.id"
                  />
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="姓名" prop="name"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
                <el-input v-model="formData.name" placeholder="请输入姓名"/>
              </el-form-item>
            </el-col>

            <el-col :span="12">
              <el-form-item label="手机号" prop="phone"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
                <el-input v-model="formData.phone" placeholder="请输入手机号">
                  <template #prepend>+86</template>
                </el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-form-item label="身份证" prop="idCard"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
            <el-input v-model="formData.idCard"></el-input>
          </el-form-item>
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="到访时间" prop="visitTime" required>
                <el-date-picker
                    v-model="formData.visitTime"
                    type="datetime"
                    placeholder="选择到访时间"
                    format="YYYY-MM-DD HH:mm"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    :disabled-date="disabledPastDate"
                    :disabled-hours="disabledPastHours"
                    :disabled-minutes="disabledPastMinutes"
                    @change="handleVisitTimeChange"
                />
              </el-form-item>
            </el-col>

            <el-col :span="12">
              <el-form-item label="离开时间" prop="leaveTime" required>
                <el-date-picker
                    v-model="formData.leaveTime"
                    type="datetime"
                    placeholder="选择离开时间"
                    format="YYYY-MM-DD HH:mm"
                    value-format="YYYY-MM-DD HH:mm:ss"
                    :disabled-date="disabledLeaveDate"
                    :disabled-hours="disabledLeaveHours"
                    :disabled-minutes="disabledLeaveMinutes"
                />
              </el-form-item>
            </el-col>
          </el-row>
        </slot>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submit" :icon="Check">提交</el-button>
          <el-button @click="closeDialog" :icon="Close">取消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import request from "@/utils/http.js";
import {Check, Close, Delete, Edit, Refresh, Plus, Search} from '@element-plus/icons-vue'
import {ref, toRaw, watch} from "vue";
import {ElMessage, ElMessageBox} from "element-plus";
import dayjs from "dayjs";
import utils from "@/utils/tools.js";

const user = utils.getCurrentUser();

// 添加过滤后的房间列表
const filteredRooms = ref([])
const hotels = ref([])
const rooms = ref([])
const searchFormComponents = ref();
const tableComponents = ref();
const listData = ref([]);
const pageInfo = ref({
  //当前页
  pageNum: 1,
  //分页大小
  pageSize: 10,
  //总条数
  total: 0
});
const searchForm = ref({

});



getPageList()


// 酒店选择变化处理
const handleHotelChange = (hotelId) => {
  // 清空已选房间
  formData.value.roomId = null
  // 过滤当前酒店的房间
  if (hotelId) {
    filteredRooms.value = rooms.value.filter(room => room.hotelId === hotelId)
  } else {
    filteredRooms.value = []
  }
}
// 获取酒店列表
function  fetchHotels() {
  request.get("/hotel/list").then(res => {
    hotels.value = res.data
  })
}
// 加载房间数据
function  loadRooms() {
  request.get("/room/list").then(res => {
    rooms.value = res.data
  })
}
// 时间格式化
const formatTime = (time) => {
  return time ? dayjs(time).format('YYYY-MM-DD HH:mm') : ''
}

/**
 * 获取分页数据
 */
function getPageList() {
  let data = Object.assign(toRaw(searchForm.value), toRaw(pageInfo.value))
  request.get("/visitor/page", {
    params: data
  }).then(res => {
    listData.value = res.data.list
    pageInfo.value.total = res.data.total
  })
}

/**
 * 选择分页
 * @param e
 */
function currentChange(e) {
  pageInfo.value.pageNum = e
  getPageList()
}

/**
 * 改变分页数量
 * @param e
 */
function sizeChange(e) {
  pageInfo.value.pageSize = e
  getPageList()
  console.log(e)
}

/**
 * 搜索
 */
function search() {
  pageInfo.value.pageNum = 1
  getPageList()
}

/**
 * 重置搜索框
 */
function resetSearch() {
  searchFormComponents.value.resetFields();
  getPageList()
}

const dialogOpen = ref(false);
const formData = ref({});
const formRef = ref();

/**
 * 新增
 */
function add() {
  formData.value = {}
  dialogOpen.value = true
}
/**
 * 编辑
 * @param index
 * @param row
 */
function edit(index, row) {
  formData.value = Object.assign({}, row)
  dialogOpen.value = true
}
/**
 * 关闭弹框
 */
function closeDialog() {
  dialogOpen.value = false
}

/**
 * 提交数据
 */
function submit() {
  formRef.value.validate((valid) => {
    if (!valid){
      ElMessage({
        message: "验证失败，请检查表单!",
        type: 'warning'
      });
      return
    }
    //新增
    formData.value.hotelId = user.hotelId
    if (!formData.value.id) {
      request.post("/visitor/add", formData.value).then(res => {
        if (!res) {
          return
        }
        dialogOpen.value = false
        ElMessage({
          message: "操作成功",
          type: 'success'
        });
        getPageList()
      })
    } else {
      //更新
      request.put("/visitor/update", formData.value).then(res => {
        if (!res) {
          return
        }
        dialogOpen.value = false
        ElMessage({
          message: "操作成功",
          type: 'success'
        });
        getPageList()
      })
    }
  })
}
const selectionRows = ref([]);

/**
 * 多选
 * @param rows
 */
function selectionChange(rows) {
  selectionRows.value = rows
}

/**
 * 单个删除
 * @param index
 * @param row
 */
function deleteOne(index, row) {
  batchDelete([row])
}

/**
 * 批量删除
 * @param rows
 */
function batchDelete(rows) {
  if (!rows) {
    rows = selectionRows.value;
  }
  let ids = rows.map(item => item.id);
  ElMessageBox.confirm(`此操作将永久删除ID为[${ids}]的数据, 是否继续?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
    center: true
  }).then(() => {
    request.delete("/visitor/delBatch", {data: ids}).then(res => {
      if (!res) {
        return
      }
      ElMessage({
        message: "操作成功",
        type: 'success'
      });
      getPageList()
    })
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '已取消删除'
    });
    tableComponents.value.clearSelection();
  });
}
// 监听对话框打开状态
watch(dialogOpen, (val) => {
  if (val) {
    fetchHotels()
    loadRooms()
  }
})
// 禁用过去日期
const disabledPastDate = (date) => {
  return date < dayjs().startOf('day').toDate()
}

// 禁用过去小时（当天有效）
const disabledPastHours = () => {
  const now = dayjs()
  return Array.from({ length: now.hour() }, (_, i) => i)
}

// 禁用过去分钟（当天当前小时有效）
const disabledPastMinutes = (selectedHour) => {
  const now = dayjs()
  if (now.isSame(dayjs().hour(selectedHour), 'hour')) {
    return Array.from({ length: now.minute() }, (_, i) => i)
  }
  return []
}

// 离开时间日期禁用规则
const disabledLeaveDate = (date) => {
  if (!formData.value.visitTime) return true
  return date < dayjs(formData.value.visitTime).startOf('day').toDate()
}

// 离开时间小时禁用规则
const disabledLeaveHours = () => {
  if (!formData.value.visitTime) return []
  const visit = dayjs(formData.value.visitTime)
  const current = dayjs()

  if (current.isSame(visit, 'day')) {
    return Array.from({ length: visit.hour() }, (_, i) => i)
  }
  return []
}

// 离开时间分钟禁用规则
const disabledLeaveMinutes = (selectedHour) => {
  if (!formData.value.visitTime) return []
  const visit = dayjs(formData.value.visitTime)

  if (dayjs().isSame(visit, 'day') && selectedHour === visit.hour()) {
    return Array.from({ length: visit.minute() + 1 }, (_, i) => i)
  }
  return []
}

// 处理到访时间变化
const handleVisitTimeChange = (val) => {
  if (val && formData.value.leaveTime) {
    const leave = dayjs(formData.value.leaveTime)
    if (leave.isBefore(dayjs(val))) {
      formData.value.leaveTime = null
    }
  }
}

// 时间顺序验证规则
const validateTimeOrder = (rule, value, callback) => {
  if (!formData.value.visitTime || !value) {
    callback()
    return
  }

  const diff = dayjs(value).diff(formData.value.visitTime, 'minute')
  if (diff > 0) {
    callback()
  } else {
    callback(new Error('离开时间必须晚于到访时间至少1分钟'))
  }
}

// 更新验证规则
const rules = {
  visitTime: [{
    required: true,
    message: '请选择到访时间',
    trigger: ['change', 'blur']
  }],
  leaveTime: [
    {
      required: true,
      message: '请选择离开时间',
      trigger: ['change', 'blur']
    },
    { validator: validateTimeOrder }
  ]
}
</script>

<style scoped>

</style>
