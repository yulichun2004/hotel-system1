<template>
  <div class="page-container">
    <el-space direction="vertical" alignment="left" style="width: 100%">
      <!-- 搜索区域 -->
      <el-card class="search-card">
        <el-form ref="searchFormComponents" :model="searchForm" inline>
          <el-form-item label="酒店" prop="hotelId">
            <el-select v-model="searchForm.hotelId" clearable placeholder="全部酒店" filterable>
              <el-option v-for="hotel in hotels" :key="hotel.id" :label="hotel.name" :value="hotel.id"/>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" :icon="Search" @click="search">搜索</el-button>
            <el-button :icon="Refresh" @click="resetSearch">重置</el-button>
          </el-form-item>
        </el-form>
      </el-card>

      <!-- 数据表格 -->
      <el-card class="table-card">
        <el-table
            ref="tableComponents"
            :data="listData"
            tooltip-effect="dark"
            style="width: 100%"
            @selection-change="selectionChange"
            border
            stripe
        >
          <!-- 表格列保持不变 -->
          <el-table-column type="selection" width="55"></el-table-column>
          <el-table-column prop="id" label="ID" width="50"></el-table-column>
          <el-table-column prop="hotelName" label="酒店"></el-table-column>
<!--          <el-table-column prop="username" label="用户"></el-table-column>-->
          <el-table-column prop="roomTypeName" label="房型"></el-table-column>
          <el-table-column prop="roomCode" label="实际入住房间" width="130"></el-table-column>
          <el-table-column prop="checkInDate" label="入住日期" width="120"></el-table-column>
          <el-table-column prop="checkOutDate" label="退房日期" width="120"></el-table-column>
          <el-table-column prop="totalAmount" label="总金额"></el-table-column>
          <el-table-column prop="status" label="状态"></el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
          <el-table-column fixed="right" label="操作" width="200">
            <template #default="scope">
              <el-button
                  type="warning"
                  :icon="Close"
                  @click="cancelOrder(scope.row)"
                  :disabled="scope.row.status === '已退款'">
                取消
              </el-button>
<!--              <el-button :icon="Edit" @click="edit(scope.$index, scope.row)">编辑</el-button>-->
<!--              <el-button :icon="Delete" type="danger" @click="deleteOne(scope.$index, scope.row)">删除</el-button>-->
            </template>
          </el-table-column>
        </el-table>

        <!-- 分页 -->
        <div class="pagination-container">
          <el-pagination
              background
              layout="total, sizes, prev, pager, next"
              :page-sizes="[10, 20, 50]"
              :page-size="pageInfo.pageSize"
              :current-page="pageInfo.currentPage"
              :total="pageInfo.total"
              @current-change="currentChange"
              @size-change="sizeChange"
          />
        </div>
      </el-card>
    </el-space>

    <!-- 新增/编辑对话框 -->
    <el-dialog
        v-model="dialogOpen"
        :title="formData.id?'编辑订单':'新增订单'"
        width="600px"
        :close-on-click-modal="false"
        class="form-dialog"
    >
      <el-form
          ref="formRef"
          :model="formData"
          label-width="100px"
          class="dialog-form"
      >
        <div class="form-content">
          <el-form-item
              label="用户ID"
              prop="userId"
              :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
          >
            <el-input v-model="formData.userId" class="form-input"></el-input>
          </el-form-item>
          <el-form-item
              label="入住日期"
              prop="checkInDate"
              :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
          >
            <el-date-picker
                v-model="formData.checkInDate"
                type="date"
                placeholder="选择日期"
                value-format="YYYY-MM-DD"
                class="form-input"
            />
          </el-form-item>
          <el-form-item
              label="退房日期"
              prop="checkOutDate"
              :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
          >
            <el-date-picker
                v-model="formData.checkOutDate"
                type="date"
                placeholder="选择日期"
                value-format="YYYY-MM-DD"
                class="form-input"
            />
          </el-form-item>
          <el-form-item
              label="总金额"
              prop="totalAmount"
              :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
          >
            <el-input-number
                v-model="formData.totalAmount"
                :min="0"
                :precision="2"
                class="form-input"
            />
          </el-form-item>
          <el-form-item
              label="状态"
              prop="status"
              :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
          >
            <el-select v-model="formData.status" class="form-input">
              <el-option label="已预订" value="1"></el-option>
              <el-option label="已入住" value="2"></el-option>
              <el-option label="已完成" value="3"></el-option>
              <el-option label="已取消" value="4"></el-option>
            </el-select>
          </el-form-item>
        </div>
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
import { Check, Close, Delete, Edit, Refresh, Plus, Search } from '@element-plus/icons-vue'
import { ref, toRaw } from "vue";
import { ElMessage, ElMessageBox } from "element-plus";

const searchFormComponents = ref();
const tableComponents = ref();
const listData = ref([]);
const hotels = ref([]);
const rooms = ref([]);
const pageInfo = ref({
  pageNum: 1,
  pageSize: 10,
  total: 0
});
const searchForm = ref({});

// 初始化加载
fetchHotels();
loadRooms();
getPageList();

const cancelOrder = (row) => {
  ElMessageBox.confirm('确认要取消该订单吗？', '取消订单确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    request.post("/orderInfo/cancel", { id: row.id }).then(res => {
      if(res.code === 200) {
        ElMessage.success('订单已取消');
        getPageList();
      }
    });
  }).catch(() => {
    ElMessage.info('已取消操作');
  });
}
function fetchHotels() {
  request.get("/hotel/list").then(res => {
    hotels.value = res.data;
  });
}

function loadRooms() {
  request.get("/room/list").then(res => {
    rooms.value = res.data;
  });
}
/**
 * 获取分页数据
 */
function getPageList() {
  let data = Object.assign(toRaw(searchForm.value), toRaw(pageInfo.value))
  request.get("/orderInfo/page", {
    params: data
  }).then(res => {
    listData.value = res.data.list
    pageInfo.value.total = res.data.total
  })
}

// 分页相关方法保持不变
function currentChange(e) {
  pageInfo.value.pageNum = e
  getPageList()
}

function sizeChange(e) {
  pageInfo.value.pageSize = e
  getPageList()
}

function search() {
  pageInfo.value.pageNum = 1
  getPageList()
}

function resetSearch() {
  searchFormComponents.value.resetFields();
  getPageList()
}

// 弹窗相关逻辑
const dialogOpen = ref(false);
const formData = ref({});
const formRef = ref();

function add() {
  formData.value = {}
  dialogOpen.value = true
}

function edit(index, row) {
  formData.value = Object.assign({}, row)
  dialogOpen.value = true
}

function closeDialog() {
  dialogOpen.value = false
}

function submit() {
  formRef.value.validate((valid) => {
    if (!valid) {
      ElMessage.warning("请完善表单信息");
      return;
    }

    const api = formData.value.id
        ? request.put("/orderInfo/update", formData.value)
        : request.post("/orderInfo/add", formData.value);

    api.then(res => {
      if (!res) return;
      dialogOpen.value = false
      ElMessage.success("操作成功");
      getPageList()
    })
  })
}

// 删除相关逻辑
const selectionRows = ref([]);

function selectionChange(rows) {
  selectionRows.value = rows
}

function deleteOne(index, row) {
  batchDelete([row])
}

function batchDelete(rows) {
  if (!rows) rows = selectionRows.value;
  const ids = rows.map(item => item.id);

  ElMessageBox.confirm(`确认删除选中的 ${ids.length} 条记录吗？`, '警告', {
    confirmButtonText: '确认',
    cancelButtonText: '取消',
    type: 'warning',
    center: true
  }).then(() => {
    request.delete("/orderInfo/delBatch", {data: ids}).then(() => {
      ElMessage.success("删除成功");
      getPageList()
    })
  }).catch(() => {
    ElMessage.info("已取消删除");
    tableComponents.value.clearSelection();
  });
}
</script>

<style scoped>
.page-container {
  padding: 20px;
  max-width: 1280px;
  margin: 0 auto;
}

.search-card {
  margin-bottom: 20px;

  :deep(.el-card__body) {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 16px 24px;
  }
}

.table-card {
  :deep(.el-card__body) {
    padding: 0;
  }
}

.pagination-container {
  padding: 16px;
  background: #fff;
  border-top: 1px solid var(--el-border-color);
}

/* 弹窗样式 */
.form-dialog {
  border-radius: 8px;

  :deep(.el-dialog__header) {
    margin: 0;
    padding: 16px 24px;
    border-bottom: 1px solid var(--el-border-color);
  }

  :deep(.el-dialog__body) {
    padding: 20px 24px;
  }
}

.dialog-form {
  .form-content {
    max-width: 500px;
    margin: 0 auto;
  }
}

.form-input {
  width: 100%;
}

.dialog-footer {
  padding: 16px 24px;
  border-top: 1px solid var(--el-border-color);
  text-align: right;
}

/* 表格操作按钮间距 */
.el-button + .el-button {
  margin-left: 8px;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .page-container {
    padding: 12px;
  }

  .search-card {
    :deep(.el-card__body) {
      flex-direction: column;
      align-items: flex-start;
      gap: 12px;
    }
  }

  .form-dialog {
    width: 95% !important;
  }
}
</style>