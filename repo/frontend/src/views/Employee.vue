<template>
  <div class="employee-page">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>员工管理</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增员工
          </el-button>
        </div>
      </template>
      
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="姓名">
          <el-input v-model="searchForm.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="部门">
          <el-select v-model="searchForm.departmentId" placeholder="请选择部门">
            <el-option label="技术部" :value="1" />
            <el-option label="产品部" :value="2" />
            <el-option label="市场部" :value="3" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">搜索</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border stripe>
        <el-table-column prop="employeeNo" label="工号" width="100" />
        <el-table-column prop="name" label="姓名" width="100" />
        <el-table-column prop="gender" label="性别" width="80" />
        <el-table-column prop="phone" label="手机号" width="140" />
        <el-table-column prop="email" label="邮箱" />
        <el-table-column prop="department" label="部门" width="120" />
        <el-table-column prop="entryDate" label="入职日期" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'">
              {{ row.status === 1 ? '在职' : '离职' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template #default="{ row }">
            <el-button link type="primary" size="small">编辑</el-button>
            <el-button link type="danger" size="small">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      
      <el-pagination
        v-model:current-page="pagination.page"
        v-model:page-size="pagination.size"
        :total="pagination.total"
        :page-sizes="[10, 20, 50]"
        layout="total, sizes, prev, pager, next, jumper"
        class="pagination"
      />
    </el-card>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'

const searchForm = reactive({
  name: '',
  departmentId: null
})

const pagination = reactive({
  page: 1,
  size: 10,
  total: 100
})

const tableData = ref([
  { id: 1, employeeNo: 'E001', name: '张三', gender: '男', phone: '13800138001', email: 'zhangsan@corpflow.com', department: '技术部', entryDate: '2024-01-15', status: 1 },
  { id: 2, employeeNo: 'E002', name: '李四', gender: '女', phone: '13800138002', email: 'lisi@corpflow.com', department: '产品部', entryDate: '2024-02-20', status: 1 },
  { id: 3, employeeNo: 'E003', name: '王五', gender: '男', phone: '13800138003', email: 'wangwu@corpflow.com', department: '市场部', entryDate: '2024-03-10', status: 1 },
  { id: 4, employeeNo: 'E004', name: '赵六', gender: '女', phone: '13800138004', email: 'zhaoliu@corpflow.com', department: '技术部', entryDate: '2023-11-05', status: 1 },
  { id: 5, employeeNo: 'E005', name: '孙七', gender: '男', phone: '13800138005', email: 'sunqi@corpflow.com', department: '技术部', entryDate: '2023-09-18', status: 0 }
])

const handleSearch = () => {
  console.log('搜索:', searchForm)
}

const handleReset = () => {
  searchForm.name = ''
  searchForm.departmentId = null
}

const handleAdd = () => {
  console.log('新增员工')
}
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.search-form {
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}
</style>
