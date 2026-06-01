<template>
  <div>
    <el-space direction="vertical" alignment="left" style="width: 100%">
      <el-card>
        <el-form ref="searchFormComponents" :model="searchForm" inline>
          <el-form-item label="名称" prop="name">
            <el-input v-model="searchForm.name" clearable></el-input>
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
          <el-table-column prop="name" label="名称"></el-table-column>
          <el-table-column prop="image" label="图片" width="130">
            <template #default="scope" >
              <el-image v-if="scope.row.image" style="width: 100px; height: 100px" :src="scope.row.image" :preview-src-list="[scope.row.image]" :preview-teleported="true" ></el-image>
            </template>
          </el-table-column>
          <el-table-column prop="price" label="价格"></el-table-column>
          <el-table-column prop="bedType" label="床型"></el-table-column>
          <el-table-column prop="area" label="面积"></el-table-column>
          <el-table-column prop="maxOccupancy" label="最大入住人数"></el-table-column>
          <el-table-column prop="isWindow" label="是否有窗"></el-table-column>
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
          <el-form-item label="图片" >
            <MyUpLoad type="imageCard" :limit="1" :files="formData.image" @setFiles="formData.image =$event" v-if="dialogOpen"></MyUpLoad>
          </el-form-item>
          <el-form-item label="名称" prop="name"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
            <el-input v-model="formData.name"></el-input>
          </el-form-item>
          <el-form-item label="房价" prop="price"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
            <el-input-number
                v-model="formData.price"
                :min="0"
                :precision="2"
                :step="100"
                controls-position="right"
                placeholder="请输入每日房价"
            >
              <template #append>元/晚</template>
            </el-input-number>
          </el-form-item>
          <el-form-item label="床型" prop="bedType"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
            <el-input v-model="formData.bedType"></el-input>
          </el-form-item>
          <el-form-item label="面积" prop="area"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
            <el-input-number
                v-model="formData.area"
                :min="10"
                :max="200"
                :step="5"
                controls-position="right"
            />
            <span class="tip-text">（㎡）</span>
          </el-form-item>
          <el-form-item label="最大入住人" prop="maxOccupancy"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
            <el-input-number
                v-model="formData.maxOccupancy"
                :min="1"
                :max="6"
                :step="1"
                controls-position="right"
            />
            <span class="tip-text">（含儿童）</span>
          </el-form-item>
          <el-form-item label="基准价格" prop="price"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
            <el-input-number
                v-model="formData.price"
                :min="1"
                controls-position="right"
            />
            <span class="tip-text">（元）</span>
          </el-form-item>
          <el-form-item label="是否有窗" prop="isWindow"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
            <el-radio-group v-model="formData.isWindow">
              <el-radio-button :label="true">有窗</el-radio-button>
              <el-radio-button :label="false">无窗</el-radio-button>
            </el-radio-group>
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
import {ref, toRaw} from "vue";
import {ElMessage, ElMessageBox} from "element-plus";
import MyUpLoad from "@/components/MyUpload.vue";
import utils from "@/utils/tools.js";

const user = utils.getCurrentUser();

const hotelOptions = ref([])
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

// 获取酒店列表
function  fetchHotels() {
  request.get("/hotel/list").then(res => {
    hotelOptions.value = res.data
  })
}
/**
 * 获取分页数据
 */
function getPageList() {
  let data = Object.assign(toRaw(searchForm.value), toRaw(pageInfo.value))
  request.get("/roomType/page", {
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
      request.post("/roomType/add", formData.value).then(res => {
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
      request.put("/roomType/update", formData.value).then(res => {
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
    request.delete("/roomType/delBatch", {data: ids}).then(res => {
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
