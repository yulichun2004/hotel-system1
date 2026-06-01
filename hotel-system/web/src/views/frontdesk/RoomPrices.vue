<template>
  <div>
    <el-space direction="vertical" alignment="left" style="width: 100%">
      <el-card>
        <el-form ref="searchFormComponents" :model="searchForm" inline>
          <el-form-item label="房型" style="width: 200px">
            <el-select v-model="searchForm.typeId" clearable placeholder="请选择房型">
              <el-option
                  v-for="item in roomTypes"
                  :key="item.id"
                  :label="item.name"
                  :value="item.id"
              />
            </el-select>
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
          <el-table-column prop="typeName" label="房型"></el-table-column>
          <el-table-column prop="timeStr" label="日期"></el-table-column>
          <el-table-column prop="price" label="价格"></el-table-column>
          <el-table-column prop="updateTime" label="修改时间"></el-table-column>
          <el-table-column prop="createTime" label="创建时间"></el-table-column>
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
            width="500"
    >
      <el-form ref="formRef" :model="formData" label-width="100px">
        <slot name="content">
<!--          <el-form-item-->
<!--              label="所属酒店"-->
<!--              prop="hotelId"-->
<!--              :rules="[{required:true,message:'请选择酒店',trigger:'change'}]">-->
<!--            <el-select-->
<!--                v-model="formData.hotelId"-->
<!--                placeholder="请选择酒店"-->
<!--                style="width: 100%"-->
<!--                @change="handleHotelChange"-->
<!--            >-->
<!--              <el-option-->
<!--                  v-for="item in hotelOptions"-->
<!--                  :key="item.id"-->
<!--                  :label="item.name"-->
<!--                  :value="item.id"-->
<!--              />-->
<!--            </el-select>-->
<!--          </el-form-item>-->
            <el-form-item label="房型" prop="typeId"
                          :rules="[{ required: true, message: '请选择房型' }]">
              <el-select
                  v-model="formData.typeId"
                  placeholder="请选择房型"
                  style="width:100%"
              >
              <el-option
                  v-for="item in filteredRoomTypes"
                  :key="item.id"
                  :label="item.name"
                  :value="item.id"
              />
              </el-select>
            </el-form-item>
            <el-form-item label="日期" prop="timeStr"
                          :rules="[{ required: true, message: '请选择日期' }]">
              <el-date-picker
                  v-model="formData.timeStr"
                  type="date"
                  value-format="YYYY-MM-DD"
                  placeholder="选择日期"
                  style="width: 100%"
              />
            </el-form-item>
            <el-form-item label="价格" prop="price"
                          :rules="[
                        { required: true, message: '请输入价格' },
                        { pattern: /^\d+(\.\d{1,2})?$/, message: '最多两位小数' }
                      ]">
              <el-input v-model.number="formData.price" type="number" step="0.01">
                <template #append>元</template>
              </el-input>
            </el-form-item>
          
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
import {onMounted, ref, toRaw} from "vue";
import {ElMessage, ElMessageBox} from "element-plus";
import utils from "@/utils/tools.js";

const user = utils.getCurrentUser();

// 房型列表数据
const hotelOptions = ref([])
const filteredRoomTypes = ref([]);
const roomTypes = ref([])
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


fetchHotels()
getPageList()
fetchRoomTypes();

onMounted(() => {
  loadRoomTypes()
})

// 获取房型列表
function  fetchRoomTypes() {
  request.get("/roomType/list").then(res => {
    filteredRoomTypes.value = res.data
  })
}

// 获取酒店列表
function  fetchHotels() {
  request.get("/hotel/list").then(res => {
    hotelOptions.value = res.data
  })
}
//时间格式化
const formatDate = (dateString) => {
  return dateString ? dayjs(dateString).format('YYYY-MM-DD') : ''
}
const formatDateTime = (dateString) => {
  return dateString ? dayjs(dateString).format('YYYY-MM-DD HH:mm:ss') : ''
}
function  loadRoomTypes() {
  request.get("/roomType/list").then(res => {
    roomTypes.value = res.data|| []
  })
}
/**
 * 获取分页数据
 */
function getPageList() {
  let data = Object.assign(toRaw(searchForm.value), toRaw(pageInfo.value))
  request.get("/roomPrices/page", {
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
  // 加载对应酒店的房型
  if(formData.value.hotelId) {
    request.get("/roomType/list", { params: { hotelId: formData.value.hotelId } }).then(res => {
      filteredRoomTypes.value = res.data || [];
    });
  }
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
      request.post("/roomPrices/add", formData.value).then(res => {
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
      request.put("/roomPrices/update", formData.value).then(res => {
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
    request.delete("/roomPrices/delBatch", {data: ids}).then(res => {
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
</script>

<style scoped>

</style>
