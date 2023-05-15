import Vue from 'vue'
import VueRouter from 'vue-router'
import Index from '../views/Index.vue'

Vue.use(VueRouter)

const routes = [
    {
        path: '/',
        redirect: '/login'
    },
    {
        path: '/index',
        name: 'index',
        component: Index,
        redirect: 'index/home',
        children: [
            { path: '/index/home', component: () => import('@/views/Home/HomeView.vue') },
            { path: '/index/user', component: () => import('@/views/UserInfo/UserView.vue') },
            { path: '/index/chosed', component: () => import('@/views/Task/Chosed.vue') },
            { path: '/index/publish', component: () => import('@/views/Task/PublishView.vue') },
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
        children: [
            { path: '/admin/users', component: () => import('@/views/BackStage/UserManage.vue') },
            { path: '/admin/tasks', component: () => import('@/views/BackStage/TaskManage.vue') },
            { path: '/admin/self', component: () => import('@/views/BackStage/Self.vue') },
        ]
    }
]

const router = new VueRouter({
    mode: 'history',
    base: process.env.BASE_URL,
    routes
})

router.beforeEach((to, from, next) => {
    //to 将要访问
	//from 从哪儿访问
	//next 继续进行的事 next(url)重定向到url next()继续访问 to路径

    //访问登录注册页面直接放行
	if(to.path=='/login' || to.path=='/register') return next();

    //访问任务展示页面
    if(to.path=='/index/home' || to.path=='/index'){
        //从session中读取用户id
		const userId = window.sessionStorage.getItem("userId");
        //用户id信息为空，跳转登录页面
		if(!userId){
			return next('/login');
		}else{
			return next();
		}
	}

    //访问个人中心页面
    if(to.path=='/index/user'){
        //从session中读取用户id
		const userId = window.sessionStorage.getItem("userId");
        //用户id信息为空，跳转登录页面
		if(!userId){
			return next('/login');
		}else{
			return next();
		}
	}

    //访问已选任务页面
    if(to.path=='/index/chosed'){
        //从session中读取用户id
		const userId = window.sessionStorage.getItem("userId");
        //用户id信息为空，跳转登录页面
		if(!userId){
			return next('/login');
		}else{
			return next();
		}
	}

    //访问任务发布页面
    if(to.path=='/index/publish'){
        //从session中读取用户id
		const userId = window.sessionStorage.getItem("userId");
        //用户id信息为空，跳转登录页面
		if(!userId){
			return next('/login');
		}else{
			return next();
		}
	}

    //访问任务工作页面
    if(to.path=='/ele-label'){
        //从session中读取用户id
		const userId = window.sessionStorage.getItem("userId");
        //用户id信息为空，跳转登录页面
		if(!userId){
			return next('/login');
		}else{
			return next();
		}
	}

    //访问管理员界面
    if(to.path=='/admin' || to.path=='/admin/users' || to.path=='/admin/tasks' || to.path=='/admin/self'){
        //从session中读取用户id
		const userId = window.sessionStorage.getItem("userId");
        //用户id信息为空，跳转登录页面
		if(!userId){
			return next('/login');
		}else{
			return next();
		}
	} 
})

export default router
