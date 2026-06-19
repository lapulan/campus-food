<template>
  <div>
    <NavBar />
    <div class="cart-container">
      <h2>🛒 我的购物车</h2>
      <el-empty v-if="!items || items.length === 0" description="购物车是空的，快去选购吧" />
      <div v-else>
        <el-card v-for="item in items" :key="item.cartId" class="cart-item" shadow="never">
          <div class="item-content">
            <div class="item-info">
              <div class="item-name">{{ item.dishName }}</div>
              <div class="item-price">¥{{ item.price }}</div>
            </div>
            <div class="item-actions">
              <el-input-number v-model="item.quantity" :min="1" size="small" @change="updateQty(item.cartId, $event)" />
              <el-button type="danger" size="small" @click="removeItem(item.cartId)">删除</el-button>
            </div>
          </div>
        </el-card>
        <div class="cart-footer">
          <div class="total">合计：<span>¥{{ calculateTotal() }}</span></div>
          <div class="actions">
            <el-button @click="clearCart">清空购物车</el-button>
            <el-button type="primary" size="large" @click="showOrderDialog = true">去结算</el-button>
          </div>
        </div>
      </div>

      <el-dialog v-model="showOrderDialog" title="确认订单" width="450px">
        <el-form :model="orderForm" label-width="80px">
          <el-form-item label="配送地址" required>
            <el-input v-model="orderForm.address" placeholder="请输入宿舍地址，如：3号楼501" />
          </el-form-item>
          <el-form-item label="备注">
            <el-input v-model="orderForm.remark" type="textarea" placeholder="口味偏好、忌口等" />
          </el-form-item>
        </el-form>
        <template #footer>
          <el-button @click="showOrderDialog = false">取消</el-button>
          <el-button type="primary" @click="submitOrder">确认下单</el-button>
        </template>
      </el-dialog>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import NavBar from '@/components/NavBar.vue'
import { cartApi } from '@/api/cart'
import { orderApi } from '@/api/order'

const router = useRouter()
const items = ref([])
const showOrderDialog = ref(false)
const orderForm = reactive({ address: '', remark: '' })

const loadCart = async () => {
  try {
    const res = await cartApi.list()
    items.value = res.items || []
  } catch (e) {}
}

const calculateTotal = () => {
  return items.value.reduce((sum, item) => sum + item.price * item.quantity, 0).toFixed(2)
}

const updateQty = async (cartId, qty) => {
  try {
    await cartApi.updateQuantity(cartId, qty)
  } catch (e) {}
}

const removeItem = async (cartId) => {
  try {
    await cartApi.remove(cartId)
    ElMessage.success('已移除')
    loadCart()
  } catch (e) {}
}

const clearCart = () => {
  ElMessageBox.confirm('确定清空购物车吗？', '提示', { type: 'warning' })
    .then(async () => {
      await cartApi.clear()
      ElMessage.success('已清空')
      loadCart()
    }).catch(() => {})
}

const submitOrder = async () => {
  if (!orderForm.address.trim()) {
    ElMessage.warning('请输入配送地址')
    return
  }
  try {
    await orderApi.create(orderForm.address, orderForm.remark)
    ElMessage.success('下单成功')
    showOrderDialog.value = false
    router.push('/order')
  } catch (e) {}
}

loadCart()
</script>

<style scoped>
.cart-container {
  max-width: 800px;
  margin: 0 auto;
  padding: 20px;
}
.cart-container h2 { margin-bottom: 20px; color: #333; }
.cart-item { margin-bottom: 10px; }
.item-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.item-info { flex: 1; }
.item-name { font-size: 16px; font-weight: 600; }
.item-price { color: #f56c6c; font-size: 16px; margin-top: 4px; }
.item-actions { display: flex; align-items: center; gap: 15px; }
.cart-footer {
  margin-top: 20px;
  padding: 20px;
  background: white;
  border-radius: 8px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.total { font-size: 18px; }
.total span { color: #f56c6c; font-size: 24px; font-weight: bold; }
.actions { display: flex; gap: 10px; }
</style>
