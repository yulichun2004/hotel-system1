<template>
  <div>
    <el-space direction="vertical" alignment="left" style="width: 100%">
      <el-card>
        <el-form ref="searchFormComponents" :model="searchForm" inline>
          <el-form-item label="通知类型" prop="typeCode" style="width: 200px">
            <el-select v-model="searchForm.typeCode" clearable placeholder="全部类型">
              <el-option
                  v-for="item in noticeTypes"
                  :key="item.value"
                  :label="item.value"
                  :value="item.value"
              />
            </el-select>
          </el-form-item>
          <el-form-item label="发布状态" prop="isPublished" style="width: 200px">
            <el-select v-model="searchForm.isPublished" clearable placeholder="全部状态">
              <el-option label="已发布" value="已发布" />
              <el-option label="未发布" value="未发布" />
            </el-select>
          </el-form-item>
          <el-form-item label="标题" prop="title">
            <el-input v-model="searchForm.title" clearable></el-input>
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
<!--          <el-table-column prop="hotelName" label="酒店" min-width="120" />-->
          <el-table-column prop="title" label="标题"></el-table-column>
          <el-table-column prop="content" label="内容">
            <template #default="scope">
              <span v-html="scope.row.content"></span>
            </template>
          </el-table-column>
          <el-table-column prop="typeCode" label="通知类型"></el-table-column>
          <el-table-column  label="状态">
            <template #default="scope">
              <el-tag v-if="scope.row.isPublished==='已发布'" type="success">{{ scope.row.isPublished }}</el-tag>
              <el-tag v-else-if="scope.row.isPublished==='未发布'" type="warning">{{ scope.row.isPublished }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="username" label="发布人" min-width="100" />
          <el-table-column prop="isRead" label="是否已读"></el-table-column>
          <el-table-column prop="publishTime" label="发布时间"></el-table-column>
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
        width="800"
    >
      <el-form ref="formRef" :model="formData" label-width="100px">
        <slot name="content">
          <el-row :gutter="20">
            <el-col :span="12">
              <el-form-item label="通知类型" prop="typeCode" required>
                <el-select
                    v-model="formData.typeCode"
                    placeholder="请选择类型"
                    @change="handleTypeChange"
                >
                  <el-option
                      v-for="item in noticeTypes"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                  />
                </el-select>
              </el-form-item>
            </el-col>

            <el-col :span="12">
              <el-form-item label="发布状态" prop="isPublished">
                <el-switch
                    v-model="formData.isPublished"
                    active-value="已发布"
                    inactive-value="未发布"
                    active-text="立即发布"
                    inactive-text="存为草稿"
                />
              </el-form-item>
            </el-col>
          </el-row>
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
          <el-form-item label="标题" prop="title"  :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]">
            <el-input v-model="formData.title"></el-input>
          </el-form-item>
          <el-form-item label="内容" prop="content"  >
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
const noticeTypes=[
  {value: '系统公告', label: '系统公告'},
  {value: '活动公告', label: '活动公告'},
  {value: '优惠活动', label: '优惠活动'},
  {value: '其他', label: '其他'},
]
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
  title: undefined,
  content: undefined,
  typeCode: undefined,

});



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
  request.get("/notice/page", {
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
      request.post("/notice/add", formData.value).then(res => {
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
      request.put("/notice/update", formData.value).then(res => {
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
    request.delete("/notice/delBatch", {data: ids}).then(res => {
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
watch(dialogOpen, (val) => {
  if (val) {
    fetchHotels()
  }
})
</script>

<style scoped>

</style>
