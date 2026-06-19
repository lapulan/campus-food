<template>
  <div>
    <NavBar />
    <div class="profile-container">
      <el-card class="profile-card">
        <div class="avatar-section">
          <div class="avatar">{{ userInfo?.username?.charAt(0) || 'U' }}</div>
          <h2>{{ userInfo?.username }}</h2>
          <p>{{ userInfo?.phone }}</p>
          <el-tag :type="userInfo?.role === 2 ? 'danger' : 'success'">
            {{ userInfo?.role === 2 ? '管理员' : '普通用户' }}
          </el-tag>
        </div>
        <el-divider />
        <div class="info-section">
          <h3>📊 账户信息</h3>
          <el-descriptions :column="1" border>
            <el-descriptions-item label="用户ID">{{ userInfo?.id }}</el-descriptions-item>
            <el-descriptions-item label="用户名">{{ userInfo?.username }}</el-descriptions-item>
            <el-descriptions-item label="手机号">{{ userInfo?.phone }}</el-descriptions-item>
          </el-descriptions>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import NavBar from '@/components/NavBar.vue'
import { userApi } from '@/api/user'

const userInfo = ref({})

const loadInfo = async () => {
  try {
    const res = await userApi.getInfo()
    userInfo.value = res
  } catch (e) {}
}

onMounted(loadInfo)
</script>

<style scoped>
.profile-container {
  max-width: 600px;
  margin: 0 auto;
  padding: 20px;
}
.profile-card { padding: 20px; }
.avatar-section {
  text-align: center;
  padding: 20px 0;
}
.avatar {
  width: 80px;
  height: 80px;
  background: linear-gradient(135deg, #42b883, #35495e);
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 32px;
  margin: 0 auto 15px;
}
.info-section h3 { margin-bottom: 15px; color: #333; }
</style>
