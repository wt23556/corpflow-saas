<template>
  <div class="approval-page">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>审批流程</span>
          <el-button type="primary" @click="handleCreate">
            <el-icon><Plus /></el-icon>
            发起审批
          </el-button>
        </div>
      </template>

      <el-tabs v-model="activeTab">
        <el-tab-pane label="待我审批" name="pending" />
        <el-tab-pane label="我发起的" name="my" />
        <el-tab-pane label="已审批" name="approved" />
      </el-tabs>

      <el-table :data="tableData" border stripe style="margin-top: 20px;">
        <el-table-column prop="title" label="审批标题" />
        <el-table-column prop="type" label="审批类型" width="120">
          <template #default="{ row }">
            <el-tag size="small">{{ row.type }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="applicant" label="申请人" width="100" />
        <el-table-column prop="createTime" label="申请时间" width="180" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)" size="small">
              {{ getStatusLabel(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button v-if="row.status === 'pending'" link type="success" size="small" @click="handleApprove(row)">同意</el-button>
            <el-button v-if="row.status === 'pending'" link type="danger" size="small" @click="handleReject(row)">拒绝</el-button>
            <el-button link type="primary" size="small">查看详情</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'

const activeTab = ref('pending')

const tableData = ref([
  { id: 1, title: '张三-事假申请-4月11日至4月12日', type: '休假申请', applicant: '张三', createTime: '2024-04-10 09:30:00', status: 'pending' },
  { id: 2, title: '李四-办公用品采购申请', type: '采购申请', applicant: '李四', createTime: '2024-04-09 14:20:00', status: 'pending' },
  { id: 3, title: '王五-差旅费报销申请', type: '费用报销', applicant: '王五', createTime: '2024-04-08 11:00:00', status: 'approved' },
  { id: 4, title: '赵六-加班申请-4月7日', type: '加班申请', applicant: '赵六', createTime: '2024-04-07 18:00:00', status: 'rejected' }
])

const getStatusType = (status) => {
  const map = { pending: 'warning', approved: 'success', rejected: 'danger' }
  return map[status] || 'info'
}

const getStatusLabel = (status) => {
  const map = { pending: '待审批', approved: '已通过', rejected: '已拒绝' }
  return map[status] || status
}

const handleApprove = (row) => {
  ElMessage.success(`已同意: ${row.title}`)
  row.status = 'approved'
}

const handleReject = (row) => {
  ElMessage.warning(`已拒绝: ${row.title}`)
  row.status = 'rejected'
}

const handleCreate = () => {
  console.log('发起审批')
}
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
