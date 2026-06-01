<template>
  <div>
    <el-space direction="vertical" alignment="left" style="width: 100%">
      <el-card>
        <el-form ref="searchFormComponents" :model="searchForm" inline>
<!--          <el-form-item label="酒店" prop="hotelName">-->
<!--            <el-input v-model="searchForm.hotelName" clearable></el-input>-->
<!--          </el-form-item>-->
          <el-form-item label="房型" prop="associationName">
            <el-input v-model="searchForm.associationName" clearable></el-input>
          </el-form-item>
          <el-form-item label="房间号" prop="roomCode">
            <el-input v-model="searchForm.roomCode" clearable></el-input>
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
          <el-table-column prop="associationName" label="房型"></el-table-column>
          <el-table-column prop="roomCode" label="房间号"></el-table-column>
          <el-table-column prop="status" label="状态">
<!--            <template #default="scope">-->
<!--              <el-tag v-if="scope.row.status==='空闲'" type="success">{{ scope.row.status }}</el-tag>-->
<!--              <el-tag v-if="scope.row.status==='已入住'" type="warning">{{ scope.row.status }}</el-tag>-->
<!--              <el-tag v-else-if="scope.row.status==='维护中'" type="warning">{{ scope.row.status }}</el-tag>-->
<!--            </template>-->
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间"></el-table-column>
          <el-table-column fixed="right" label="操作" width="200">
            <template #default="scope">
              <el-button :icon="Edit" @click="edit(scope.$index, scope.row)">编辑</el-button>
<!--              <el-button :icon="Delete" type="danger" @click="deleteOne(scope.$index, scope.row)">删除</el-button>-->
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
<!--                style="width: 100%">-->
<!--              <el-option-->
<!--                  v-for="item in hotelOptions"-->
<!--                  :key="item.id"-->
<!--                  :label="item.name"-->
<!--                  :value="item.id"-->
<!--              />-->
<!--            </el-select>-->
<!--          </el-form-item>-->
          <el-form-item
              label="房型"
              prop="associationId"
              :rules="[{required:true,message:'请选择房型',trigger:'change'}]">
            <el-select
                v-model="formData.associationId"
                placeholder="请选择房型"
                style="width: 100%">
              <el-option
                  v-for="item in roomTypeOptions"
                  :key="item.id"
                  :label="item.name"
                  :value="item.id"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="房间号" prop="roomCode"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
            <el-input v-model="formData.roomCode"></el-input>
          </el-form-item>
          <el-form-item label="状态" prop="status" :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]">
            <el-select v-model="formData.status" placeholder="请选择状态">
              <el-option label="空闲" value="空闲" />
              <el-option label="维护中" value="维护中" />
            </el-select>
          </el-form-item>

        </slot>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submit" :icon="Check">提交</el-button>
<!--          <el-button @click="closeDialog" :icon="Close">取消</el-button>-->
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
import utils from "@/utils/tools.js";

const user = utils.getCurrentUser();
const hotelOptions = ref([])
const roomTypeOptions = ref([])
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

// 获取酒店列表
function  fetchHotels() {
  request.get("/hotel/list").then(res => {
    hotelOptions.value = res.data
  })
}

// 获取房型列表
function  fetchRoomTypes() {
  request.get("/roomType/list").then(res => {
    roomTypeOptions.value = res.data
  })
}

/**
 * 获取分页数据
 */
function getPageList() {
  let data = Object.assign(toRaw(searchForm.value), toRaw(pageInfo.value))
  request.get("/room/page", {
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
    formData.value.hotelId = user.hotelId
    //新增
    if (!formData.value.id) {
      request.post("/room/add", formData.value).then(res => {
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
      request.put("/room/update", formData.value).then(res => {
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
    request.delete("/room/delBatch", {data: ids}).then(res => {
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
    fetchRoomTypes()
  }
})
</script>

<style scoped>

</style>
