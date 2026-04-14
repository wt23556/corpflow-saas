<template>
  <div class="attendance-page">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>考勤统计</span>
          <el-button type="success" @click="handleExport">
            <el-icon><Download /></el-icon>
            导出报表
          </el-button>
        </div>
      </template>
      
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="月份">
          <el-date-picker
            v-model="searchForm.month"
            type="month"
            placeholder="选择月份"
            value-format="YYYY-MM"
          />
        </el-form-item>
        <el-form-item label="员工姓名">
          <el-input v-model="searchForm.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
        </el-form-item>
      </el-form>

      <el-row :gutter="20" style="margin-bottom: 20px;">
        <el-col :span="6">
          <el-statistic title="出勤人数" :value="115" />
        </el-col>
        <el-col :span="6">
          <el-statistic title="迟到人次" :value="8" value-style="color: #E6A23C" />
        </el-col>
        <el-col :span="6">
          <el-statistic title="早退人次" :value="3" value-style="color: #F56C6C" />
        </el-col>
        <el-col :span="6">
          <el-statistic title="出勤率" value="97.5%" value-style="color: #67C23A" />
        </el-col>
      </el-row>

      <el-table :data="tableData" border stripe>
        <el-table-column prop="name" label="姓名" width="100" />
        <el-table-column prop="attendDate" label="日期" width="120" />
        <el-table-column prop="checkInTime" label="签到时间" width="160" />
        <el-table-column prop="checkOutTime" label="签退时间" width="160" />
        <el-table-column prop="workHours" label="工时(h)" width="100" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)">
              {{ getStatusLabel(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'

const searchForm = reactive({
  month: '2024-04',
  name: ''
})

const tableData = ref([
  { id: 1, name: '张三', attendDate: '2024-04-10', checkInTime: '2024-04-10 08:55:00', checkOutTime: '2024-04-10 18:30:00', workHours: 9.5, status: 'normal' },
  { id: 2, name: '李四', attendDate: '2024-04-10', checkInTime: '2024-04-10 09:15:00', checkOutTime: '2024-04-10 18:00:00', workHours: 8.75, status: 'late' },
  { id: 3, name: '王五', attendDate: '2024-04-10', checkInTime: '2024-04-10 08:45:00', checkOutTime: '2024-04-10 17:30:00', workHours: 8.75, status: 'early' },
  { id: 4, name: '赵六', attendDate: '2024-04-10', checkInTime: '2024-04-10 09:00:00', checkOutTime: '2024-04-10 18:15:00', workHours: 9.25, status: 'normal' }
])

const getStatusType = (status) => {
  const map = { normal: 'success', late: 'warning', early: 'danger', absent: 'info' }
  return map[status] || 'info'
}

const getStatusLabel = (status) => {
  const map = { normal: '正常', late: '迟到', early: '早退', absent: '缺勤' }
  return map[status] || status
}

const handleSearch = () => {
  console.log('查询考勤:', searchForm)
}

const handleExport = () => {
  console.log('导出考勤报表')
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
</style>
