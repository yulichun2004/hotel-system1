<template>
  <div class="page-container">
    <el-space direction="vertical" alignment="left" style="width: 100%">
      <!-- 搜索区域 -->
      <el-card class="search-card">
        <el-form ref="searchFormComponents" :model="searchForm" inline class="search-form">
          <el-form-item label="通知类型" prop="typeCode">
            <el-select
                v-model="searchForm.typeCode"
                clearable
                placeholder="全部类型"
                class="form-item"
            >
              <el-option
                  v-for="item in noticeTypes"
                  :key="item.value"
                  :label="item.value"
                  :value="item.value"
              />
            </el-select>
          </el-form-item>

          <el-form-item label="发布状态" prop="isPublished">
            <el-select
                v-model="searchForm.isPublished"
                clearable
                placeholder="全部状态"
                class="form-item"
            >
              <el-option label="已发布" value="已发布" />
              <el-option label="未发布" value="未发布" />
            </el-select>
          </el-form-item>

          <el-form-item label="标题" prop="title">
            <el-input
                v-model="searchForm.title"
                clearable
                placeholder="请输入标题"
                class="search-input"
            />
          </el-form-item>

          <el-form-item class="form-actions">
            <el-button type="primary" :icon="Search" @click="search">搜索</el-button>
            <el-button :icon="Refresh" @click="resetSearch">重置</el-button>
          </el-form-item>
        </el-form>

<!--        <div class="action-buttons">-->
<!--          <el-button type="primary" @click="add" :icon="Plus">新增</el-button>-->
<!--          <el-button-->
<!--              type="danger"-->
<!--              :icon="Delete"-->
<!--              @click="batchDelete(null)"-->
<!--              :disabled="selectionRows.length<=0"-->
<!--          >-->
<!--            批量删除-->
<!--          </el-button>-->
<!--        </div>-->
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
          <el-table-column prop="id" label="ID" width="60"></el-table-column>
          <el-table-column prop="hotelName" label="酒店" min-width="120"></el-table-column>
          <el-table-column prop="title" label="标题" min-width="150"></el-table-column>
          <el-table-column prop="content" label="内容" min-width="200">
            <template #default="scope">
              <div v-html="scope.row.content" class="content-preview"></div>
            </template>
          </el-table-column>
          <el-table-column prop="typeCode" label="类型" width="120"></el-table-column>
          <el-table-column label="状态" width="120">
            <template #default="scope">
              <el-tag
                  :type="scope.row.isPublished === '已发布' ? 'success' : 'warning'"
                  effect="plain"
              >
                {{ scope.row.isPublished }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="username" label="发布人" width="120"></el-table-column>
          <el-table-column prop="publishTime" label="发布时间" width="160"></el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
<!--          <el-table-column fixed="right" label="操作" width="190">-->
<!--            <template #default="scope">-->
<!--              <el-button-->
<!--                  type="primary"-->
<!--                  :icon="Edit"-->
<!--                  @click="edit(scope.$index, scope.row)"-->
<!--                  size="small"-->
<!--              />-->
<!--              <el-button-->
<!--                  type="danger"-->
<!--                  :icon="Delete"-->
<!--                  @click="deleteOne(scope.$index, scope.row)"-->
<!--                  size="small"-->
<!--              />-->
<!--            </template>-->
<!--          </el-table-column>-->
        </el-table>

        <!-- 分页 -->
        <div class="pagination-wrapper">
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

    <!-- 新增/编辑弹窗 -->
    <el-dialog
        v-model="dialogOpen"
        :title="formData.id ? '查看通知' : '新建通知'"
        width="800px"
        :close-on-click-modal="false"
        class="form-dialog"
    >
      <el-form
          ref="formRef"
          :model="formData"
          label-width="100px"
          label-position="right"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="通知类型" prop="typeCode" required>
              <el-select
                  v-model="formData.typeCode"
                  placeholder="请选择类型"
                  class="full-width"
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
                  inline-prompt
              />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="所属酒店" prop="hotelId" required>
          <el-select
              v-model="formData.hotelId"
              placeholder="请选择酒店"
              class="full-width"
          >
            <el-option
                v-for="item in hotelOptions"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="通知标题" prop="title" required>
          <el-input
              v-model="formData.title"
              placeholder="请输入标题"
              show-word-limit
              maxlength="50"
          />
        </el-form-item>

        <el-form-item label="通知内容" prop="content" required>
          <MyEditor
              :content="formData.content"
              @content-change="formData.content = $event"
              class="editor-container"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <div class="dialog-footer">
          <el-button @click="closeDialog">取消</el-button>
<!--          <el-button type="primary" @click="submit">提交</el-button>-->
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

const noticeTypes=[
  {value: '系统公告', label: '系统公告'},
  {value: '活动公告', label: '活动公告'},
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
.page-container {
  max-width: 1280px;
  margin: 0 auto;
  padding: 24px;
  box-sizing: border-box;
}

.search-card {
  margin-bottom: 20px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.search-form {
  display: flex;
  flex-wrap: wrap;
  gap: 16px;
  align-items: center;
}

.form-item {
  width: 200px;
  margin-bottom: 0;
}

.date-range {
  width: 300px;
}

.search-input {
  width: 220px;
}

.form-actions {
  margin-left: auto;
}

.action-buttons {
  border-top: 1px solid var(--el-border-color);
  padding-top: 16px;
  margin-top: 16px;
}

.table-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.el-table {
  margin-top: 16px;
}

.el-table :deep(th) {
  background-color: #f8fafc;
  font-weight: 600;
}

.content-preview {
  max-height: 100px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
}

.pagination-wrapper {
  padding: 16px;
  border-top: 1px solid var(--el-border-color);
}

.form-dialog {
  border-radius: 12px;
}

.form-dialog :deep(.el-dialog__header) {
  padding: 16px 24px;
  border-bottom: 1px solid var(--el-border-color);
  margin: 0;
}

.form-dialog :deep(.el-dialog__body) {
  padding: 24px;
}

.dialog-footer {
  padding: 16px 24px;
  border-top: 1px solid var(--el-border-color);
}

.editor-container {
  border: 1px solid var(--el-border-color);
  border-radius: 4px;
  min-height: 400px;
}

@media (max-width: 768px) {
  .page-container {
    padding: 16px;
  }

  .search-form {
    flex-direction: column;
    align-items: stretch;
  }

  .form-item,
  .date-range,
  .search-input {
    width: 100% !important;
  }

  .form-dialog {
    width: 95% !important;
  }

  .editor-container {
    min-height: 300px;
  }
}
</style>
