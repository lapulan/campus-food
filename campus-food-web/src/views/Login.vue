<template>
  <div class="login-container">
    <el-card class="login-box">
      <h2 class="title">🍔 校园外卖平台</h2>
      <p class="subtitle">用户登录</p>
      <el-form :model="form" :rules="rules" ref="formRef">
        <el-form-item prop="phone">
          <el-input v-model="form.phone" placeholder="请输入手机号" :prefix-icon="Iphone" size="large" />
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="form.password" type="password" placeholder="请输入密码" :prefix-icon="Lock" size="large" @keyup.enter="handleLogin" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" class="login-btn" @click="handleLogin" :loading="loading" size="large">登 录</el-button>
        </el-form-item>
        <div class="register-link">
          <router-link to="/register">还没有账号？立即注册</router-link>
        </div>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { Iphone, Lock } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { userApi } from '@/api/user'

const router = useRouter()
const formRef = ref()
const loading = ref(false)
const form = reactive({ phone: '', password: '' })
const rules = {
  phone: [{ required: true, message: '请输入手机号', trigger: 'blur' }, { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }, { min: 6, message: '密码至少6位', trigger: 'blur' }],
}

const handleLogin = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return
  loading.value = true
  try {
    const data = await userApi.login(form)
    localStorage.setItem('token', data.token)
    localStorage.setItem('userInfo', JSON.stringify(data))
    ElMessage.success('登录成功')
    router.push('/')
  } catch (e) {}
  loading.value = false
}
</script>

<style scoped>
.login-container {
  height: 100vh;
  display: flex;
  justify-content: center;
  align-items: center;
  background: linear-gradient(135deg, #42b883 0%, #35495e 100%);
}
.login-box {
  width: 420px;
  padding: 30px;
}
.title {
  text-align: center;
  color: #35495e;
  margin-bottom: 10px;
  font-size: 24px;
}
.subtitle {
  text-align: center;
  color: #888;
  margin-bottom: 30px;
}
.login-btn {
  width: 100%;
}
.register-link {
  text-align: center;
  margin-top: 15px;
}
.register-link a {
  color: #42b883;
  text-decoration: none;
}
</style>
