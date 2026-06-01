<template>
  <div>
    <el-space direction="vertical" alignment="left" style="width: 100%">
      <el-card>
        <el-form ref="searchFormComponents" :model="searchForm" inline>
          <!--          <el-form-item label="酒店" prop="hotelId">-->
          <!--            <el-select v-model="searchForm.hotelId" clearable placeholder="全部酒店" filterable>-->
          <!--              <el-option v-for="hotel in hotels" :key="hotel.id" :label="hotel.name" :value="hotel.id"/>-->
          <!--            </el-select>-->
          <!--          </el-form-item>-->

          <el-form-item label="紧急程度" prop="urgencyLevel">
            <el-select v-model="searchForm.urgencyLevel" clearable placeholder="全部等级" filterable>
              <el-option v-for="level in urgencyLevels" :key="level.value" :label="level.label" :value="level.value"/>
            </el-select>
          </el-form-item>

          <el-form-item label="状态" prop="status">
            <el-select v-model="searchForm.status" clearable placeholder="全部状态" filterable>
              <el-option v-for="s in statusOptions" :key="s.value" :label="s.label" :value="s.value"/>
            </el-select>
          </el-form-item>

          <el-form-item label="类型" prop="type">
            <el-input v-model="searchForm.type" clearable></el-input>
          </el-form-item>

          <el-form-item label="">
            <el-button type="primary" :icon="Search" @click="search">搜索</el-button>
            <el-button :icon="Refresh" @click="resetSearch">重置</el-button>
          </el-form-item>
        </el-form>
        <el-space>
          <!--          <el-button type="primary" @click="add" :icon="Plus">新增</el-button>-->
          <!--          <el-button type="danger" :icon="Delete" @click="batchDelete(null)" :disabled="selectionRows.length<=0">批量删除</el-button>-->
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
          <el-table-column prop="requesterId" label="申请人"></el-table-column>
          <el-table-column prop="title" label="标题"></el-table-column>
          <el-table-column prop="content" label="描述">
            <template #default="scope">
              <span v-html="scope.row.content"></span>
            </template>
          </el-table-column>
          <el-table-column prop="type" label="类型">
            <template #default="{row}">
              <el-tag>{{ repairTypes[row.type] || row.type }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="urgencyLevel" label="紧急程度">
            <template #default="{row}">
              <el-tag :type="urgencyTagMap[row.urgencyLevel]">
                {{ urgencyLevels.find(l => l.value === row.urgencyLevel)?.label || row.urgencyLevel }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="status" label="状态">
            <template #default="{row}">
              <el-tag :type="statusTagMap[row.status]">
                {{ statusOptions.find(s => s.value === row.status)?.label || row.status }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="时间"></el-table-column>
          <el-table-column fixed="right" label="操作" width="200">
            <template #default="scope">
              <el-button
                  type="warning"
                  @click="changeStatus(scope.row, '处理中')"
                  :disabled="scope.row.status !== '待处理'"
              >
                处理中
              </el-button>
              <el-button
                  type="success"
                  @click="changeStatus(scope.row, '已完成')"
                  :disabled="scope.row.status !== '处理中'"
              >
                已解决
              </el-button>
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
              <el-form-item label="房间号" prop="relevanceId"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
                <el-select v-model="formData.relevanceId" placeholder="选择房间">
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
            <!--            <el-col :span="12">-->
            <!--              <el-form-item label="类型" prop="type" required>-->
            <!--                <el-select v-model="formData.type" placeholder="选择类型">-->
            <!--                  <el-option-->
            <!--                      v-for="t in repairTypes"-->
            <!--                      :key="t.value"-->
            <!--                      :label="t.label"-->
            <!--                      :value="t.value"-->
            <!--                  />-->
            <!--                </el-select>-->
            <!--              </el-form-item>-->
            <!--            </el-col>-->

            <el-col :span="12">
              <el-form-item label="紧急程度" prop="urgencyLevel" required>
                <el-select v-model="formData.urgencyLevel" placeholder="选择紧急程度">
                  <el-option
                      v-for="l in urgencyLevels"
                      :key="l.value"
                      :label="l.label"
                      :value="l.value"
                  />
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
          <el-form-item label="标题" prop="title"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
            <el-input v-model="formData.title"></el-input>
          </el-form-item>
          <el-form-item label="描述" prop="content"  >
            <MyEditor :content="formData.content" @content-change="formData.content =$event"
                      v-if="dialogOpen"></MyEditor>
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
import {ref, toRaw, watch} from "vue";
import {ElMessage, ElMessageBox} from "element-plus";
import MyEditor from "@/components/MyEditor.vue";
import utils from "@/utils/tools.js";

const user = utils.getCurrentUser();
// 数据字典
const repairTypes = [
  { value: '管道维修', label: '管道维修' },
  { value: '电气维修', label: '电气维修' },
  { value: '家具维修', label: '家具维修' },
  { value: '其他', label: '其他' }
]

const urgencyLevels = [
  { value: '紧急', label: '紧急' },
  { value: '高', label: '高' },
  { value: '一般', label: '一般' }
]

const statusOptions = [
  { value: '待处理', label: '待处理' },
  { value: '处理中', label: '处理中' },
  { value: '已完成', label: '已完成' },
  { value: '已关闭', label: '已关闭' }
]

// 样式映射
const urgencyTagMap = {
  emergency: 'danger',
  high: 'warning',
  normal: ''
}

const statusTagMap = {
  pending: 'info',
  processing: 'primary',
  completed: 'success',
  closed: ''
}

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
  content: undefined,
  type: undefined,

});


fetchHotels();
getPageList()

//状态修改方法
const changeStatus = (row, newStatus) => {
  ElMessageBox.confirm(`确认将【${row.title}】标记为${newStatus}吗？`, '状态变更确认', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    request.put("/cleanRequest/update", {
      id: row.id,
      status: newStatus
    }).then(res => {
      if(res.code === 200) {
        ElMessage.success("状态更新成功");
        getPageList();
      }
    });
  }).catch(() => {
    ElMessage.info("已取消操作");
  });
};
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

/**
 * 获取分页数据
 */
function getPageList() {
  let data = Object.assign(toRaw(searchForm.value), toRaw(pageInfo.value))
  request.get("/cleanRequest/page", {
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

// 监听对话框打开状态
watch(dialogOpen, (val) => {
  if (val) {
    fetchHotels()
    loadRooms()
  }
})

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
    formData.value.hotelId = user.hotelId;
    if (!formData.value.id) {
      formData.value.status = '待处理'
      request.post("/cleanRequest/add", formData.value).then(res => {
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
      request.put("/cleanRequest/update", formData.value).then(res => {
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
    request.delete("/cleanRequest/delBatch", {data: ids}).then(res => {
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
