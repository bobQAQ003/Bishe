import Vue from 'vue'
import VueRouter from 'vue-router'
import Index from '../views/Index.vue'

Vue.use(VueRouter)

const routes = [
  {
    path:'/',
    redirect: '/login'
  },
  {
    path: '/index',
    name: 'index',
    component: Index,
    redirect: 'index/home',
    children:[
      {path: '/index/home',component: () => import('@/views/Home/HomeView.vue')},
      {path: '/index/user',component: () => import('@/views/UserInfo/UserView.vue')},
      {path: '/index/chosed',component: () => import('@/views/Task/Chosed.vue')},
      {path: '/index/publish',component: () => import('@/views/Task/PublishView.vue')},
    ]
  },
  {
    path: '/cloth',
    name: 'cloth',
    //component: AboutView
    // route level code-splitting
    // this generates a separate chunk (about.[hash].js) for this route
    // which is lazy-loaded when the route is visited.
    component: () => import(/* webpackChunkName: "about" */ '../views/ClothWorkView.vue')

  },
  {
    path: '/food',
    name: 'food',
    component: () => import('../views/FoodWorkView.vue')
  },
  {
    path: '/ele',
    name: 'ele',
    component: () => import('../views/TestView/Ele-ApplianceWork.vue')
  },
  {
    path: '/ele-label',
    name: 'ele-label',
    component: () => import('@/views/EleLabel.vue')
  },
  {
    path: '/test',
    name: 'test',
    component: () => import('@/views/TestView/Test.vue')
  },
  {
    path: '/label',
    name: 'label',
    component: () => import('@/views/TestView/Label.vue')
  },
  {
    path: '/login',
    name: 'login',
    component: () => import('@/views/Login/Login.vue')
  },
  {
    path: '/register',
    name: 'register',
    component: () => import('@/views/Login/Register.vue')
  },
  {
    path: '/admin',
    name: 'admin',
    component: () => import('@/views/BackStage/Admin.vue'),
    redirect: '/admin/users',
    children:[
      {path: '/admin/users',component: () => import('@/views/BackStage/UserManage.vue')},
      {path: '/admin/tasks',component: () => import('@/views/BackStage/TaskManage.vue')},
      {path: '/admin/self',component: () => import('@/views/BackStage/Self.vue')},
    ]
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

export default router
