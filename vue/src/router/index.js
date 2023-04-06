import Vue from 'vue'
import VueRouter from 'vue-router'
import HomeView from '../views/HomeView.vue'
import BackEndView from '../views/BackEndView.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    name: 'backend',
    component: BackEndView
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
    path: '/home',
    name: 'home',
    component: HomeView
  },
  {
    path: '/food',
    name: 'food',
    component: () => import('../views/FoodWorkView.vue')
  },
  {
    path: '/ele',
    name: 'ele',
    component: () => import('../views/Ele-ApplianceWork.vue')
  },
  {
    path: '/user',
    name: 'user',
    component: () => import('../views/UserView.vue')
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

export default router
