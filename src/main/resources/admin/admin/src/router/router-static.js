import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
    import ziliaofenlei from '@/views/modules/ziliaofenlei/list'
    import pingjiayufankui from '@/views/modules/pingjiayufankui/list'
    import xuesheng from '@/views/modules/xuesheng/list'
    import jiaoshikaohe from '@/views/modules/jiaoshikaohe/list'
    import xueshengchengji from '@/views/modules/xueshengchengji/list'
    import kaoshianpai from '@/views/modules/kaoshianpai/list'
    import kejian from '@/views/modules/kejian/list'
    import kaoshibaoming from '@/views/modules/kaoshibaoming/list'
    import systemintro from '@/views/modules/systemintro/list'
    import xueji from '@/views/modules/xueji/list'
    import banjixinxi from '@/views/modules/banjixinxi/list'
    import kaoshichengji from '@/views/modules/kaoshichengji/list'
    import xuankexinxi from '@/views/modules/xuankexinxi/list'
    import news from '@/views/modules/news/list'
    import aboutus from '@/views/modules/aboutus/list'
    import discussziliaogongxiang from '@/views/modules/discussziliaogongxiang/list'
    import jiaoshi from '@/views/modules/jiaoshi/list'
    import pingjiaolaoshi from '@/views/modules/pingjiaolaoshi/list'
    import kechengxinxi from '@/views/modules/kechengxinxi/list'
    import jiaoxuerenwu from '@/views/modules/jiaoxuerenwu/list'
    import jiaoshiqingjia from '@/views/modules/jiaoshiqingjia/list'
    import xueshengqingjia from '@/views/modules/xueshengqingjia/list'
    import popupremind from '@/views/modules/popupremind/list'
    import kechengfenlei from '@/views/modules/kechengfenlei/list'
    import xueshengkaoqin from '@/views/modules/xueshengkaoqin/list'
    import ziliaogongxiang from '@/views/modules/ziliaogongxiang/list'
    import config from '@/views/modules/config/list'
    import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
    path: '/',
    name: '系统首页',
    component: Index,
    children: [{
      // 这里不设置值，是把main作为默认页面
      path: '/',
      name: '系统首页',
      component: Home,
      meta: {icon:'', title:'center', affix: true}
    }, {
      path: '/updatePassword',
      name: '修改密码',
      component: UpdatePassword,
      meta: {icon:'', title:'updatePassword'}
    }, {
      path: '/pay',
      name: '支付',
      component: pay,
      meta: {icon:'', title:'pay'}
    }, {
      path: '/center',
      name: '个人信息',
      component: center,
      meta: {icon:'', title:'center'}
    }
      ,{
	path: '/ziliaofenlei',
        name: '资料分类',
        component: ziliaofenlei
      }
      ,{
	path: '/pingjiayufankui',
        name: '评价与反馈',
        component: pingjiayufankui
      }
      ,{
	path: '/xuesheng',
        name: '学生',
        component: xuesheng
      }
      ,{
	path: '/jiaoshikaohe',
        name: '教师考核',
        component: jiaoshikaohe
      }
      ,{
	path: '/xueshengchengji',
        name: '学生成绩',
        component: xueshengchengji
      }
      ,{
	path: '/kaoshianpai',
        name: '考试安排',
        component: kaoshianpai
      }
      ,{
	path: '/kejian',
        name: '课件',
        component: kejian
      }
      ,{
	path: '/kaoshibaoming',
        name: '考试报名',
        component: kaoshibaoming
      }
      ,{
	path: '/systemintro',
        name: '系统简介',
        component: systemintro
      }
      ,{
	path: '/xueji',
        name: '学籍',
        component: xueji
      }
      ,{
	path: '/banjixinxi',
        name: '班级信息',
        component: banjixinxi
      }
      ,{
	path: '/kaoshichengji',
        name: '考试成绩',
        component: kaoshichengji
      }
      ,{
	path: '/xuankexinxi',
        name: '选课信息',
        component: xuankexinxi
      }
      ,{
	path: '/news',
        name: '公告信息',
        component: news
      }
      ,{
	path: '/aboutus',
        name: '关于我们',
        component: aboutus
      }
      ,{
	path: '/discussziliaogongxiang',
        name: '资料共享评论',
        component: discussziliaogongxiang
      }
      ,{
	path: '/jiaoshi',
        name: '教师',
        component: jiaoshi
      }
      ,{
	path: '/pingjiaolaoshi',
        name: '评教老师',
        component: pingjiaolaoshi
      }
      ,{
	path: '/kechengxinxi',
        name: '课程信息',
        component: kechengxinxi
      }
      ,{
	path: '/jiaoxuerenwu',
        name: '教学任务',
        component: jiaoxuerenwu
      }
      ,{
	path: '/jiaoshiqingjia',
        name: '教师请假',
        component: jiaoshiqingjia
      }
      ,{
	path: '/xueshengqingjia',
        name: '学生请假',
        component: xueshengqingjia
      }
      ,{
	path: '/popupremind',
        name: '弹窗提醒',
        component: popupremind
      }
      ,{
	path: '/kechengfenlei',
        name: '课程分类',
        component: kechengfenlei
      }
      ,{
	path: '/xueshengkaoqin',
        name: '学生考勤',
        component: xueshengkaoqin
      }
      ,{
	path: '/ziliaogongxiang',
        name: '资料共享',
        component: ziliaogongxiang
      }
      ,{
	path: '/config',
        name: '轮播图管理',
        component: config
      }
      ,{
	path: '/newstype',
        name: '公告信息分类',
        component: newstype
      }
    ]
  },
  {
    path: '/login',
    name: 'login',
    component: Login,
    meta: {icon:'', title:'login'}
  },
  {
    path: '/register',
    name: 'register',
    component: register,
    meta: {icon:'', title:'register'}
  },
  {
    path: '*',
    component: NotFound
  }
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
  mode: 'hash',
  /*hash模式改为history*/
  routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
   return originalPush.call(this, location).catch(err => err)
}
export default router;
