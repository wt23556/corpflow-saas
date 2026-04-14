<template>
  <div class="dashboard">
    <el-row :gutter="20" class="stats-row">
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon user-icon">
              <el-icon><User /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.employeeCount }}</div>
              <div class="stat-label">员工总数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon attend-icon">
              <el-icon><Calendar /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.todayAttendance }}</div>
              <div class="stat-label">今日打卡</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon approval-icon">
              <el-icon><Document /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.pendingApproval }}</div>
              <div class="stat-label">待审批</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="stat-card">
          <div class="stat-content">
            <div class="stat-icon dept-icon">
              <el-icon><OfficeBuilding /></el-icon>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.departmentCount }}</div>
              <div class="stat-label">部门数量</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card title="快捷操作">
          <div style="display: flex; gap: 20px;">
            <el-button type="primary" @click="$router.push('/employee')">
              <el-icon><UserPlus /></el-icon>
              新增员工
            </el-button>
            <el-button type="success">
              <el-icon><EditPen /></el-icon>
              发起审批
            </el-button>
            <el-button type="warning">
              <el-icon><Download /></el-icon>
              导出报表
            </el-button>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card title="系统公告">
          <el-list>
            <el-list-item>欢迎使用 CorpFlow 企业办公SaaS系统</el-list-item>
            <el-list-item>本月考勤统计已更新</el-list-item>
            <el-list-item>系统将于本周六凌晨进行维护</el-list-item>
          </el-list>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const stats = ref({
  employeeCount: 128,
  todayAttendance: 115,
  pendingApproval: 8,
  departmentCount: 6
})
</script>

<style scoped lang="scss">
.stats-row {
  .stat-card {
    .stat-content {
      display: flex;
      align-items: center;
      gap: 16px;
    }
    
    .stat-icon {
      width: 60px;
      height: 60px;
      border-radius: 12px;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 28px;
      color: white;
      
      &.user-icon {
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
      }
      &.attend-icon {
        background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
      }
      &.approval-icon {
        background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
      }
      &.dept-icon {
        background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
      }
    }
    
    .stat-info {
      .stat-value {
        font-size: 28px;
        font-weight: bold;
        color: #303133;
      }
      .stat-label {
        color: #909399;
        margin-top: 4px;
      }
    }
  }
}
</style>
