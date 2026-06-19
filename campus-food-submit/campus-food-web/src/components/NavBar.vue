<template>
  <el-header class="navbar">
    <div class="logo" @click="$router.push('/')">
      <el-icon size="24" color="#42b883"><Food /></el-icon>
      <span>校园外卖</span>
    </div>
    <div class="nav-menu">
      <el-menu mode="horizontal" :default-active="activeIndex" router background-color="#35495e" text-color="#fff" active-text-color="#42b883">
        <el-menu-item index="/">首页</el-menu-item>
        <el-menu-item index="/cart">
          购物车<el-badge v-if="cartCount > 0" :value="cartCount" class="cart-badge" />
        </el-menu-item>
        <el-menu-item index="/order">订单</el-menu-item>
        <el-menu-item index="/profile">我的</el-menu-item>
      </el-menu>
      <el-button type="danger" size="small" @click="logout">退出</el-button>
    </div>
  </el-header>
</template>

<script setup>
import { ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { cartApi } from '@/api/cart'

const route = useRoute()
const router = useRouter()
const activeIndex = ref(route.path)
const cartCount = ref(0)

watch(() => route.path, (val) => {
  activeIndex.value = val
  if (val !== '/login' && val !== '/register') {
    loadCartCount()
  }
})

const loadCartCount = async () => {
  try {
    const res = await cartApi.list()
    cartCount.value = res.total || 0
  } catch (e) {}
}

const logout = () => {
  localStorage.removeItem('token')
  localStorage.removeItem('userInfo')
  router.push('/login')
}

loadCartCount()
</script>

<style scoped>
.navbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  background: #35495e;
  color: white;
  height: 60px;
  padding: 0 20px;
}
.logo {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 20px;
  font-weight: bold;
  cursor: pointer;
}
.nav-menu {
  display: flex;
  align-items: center;
  gap: 15px;
}
.cart-badge {
  margin-left: 5px;
}
</style>
