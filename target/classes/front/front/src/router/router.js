import VueRouter from 'vue-router'

//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import xueshengList from '../pages/xuesheng/list'
import xueshengDetail from '../pages/xuesheng/detail'
import xueshengAdd from '../pages/xuesheng/add'
import jiaoshiList from '../pages/jiaoshi/list'
import jiaoshiDetail from '../pages/jiaoshi/detail'
import jiaoshiAdd from '../pages/jiaoshi/add'
import xuejiList from '../pages/xueji/list'
import xuejiDetail from '../pages/xueji/detail'
import xuejiAdd from '../pages/xueji/add'
import kechengxinxiList from '../pages/kechengxinxi/list'
import kechengxinxiDetail from '../pages/kechengxinxi/detail'
import kechengxinxiAdd from '../pages/kechengxinxi/add'
import kechengfenleiList from '../pages/kechengfenlei/list'
import kechengfenleiDetail from '../pages/kechengfenlei/detail'
import kechengfenleiAdd from '../pages/kechengfenlei/add'
import xuankexinxiList from '../pages/xuankexinxi/list'
import xuankexinxiDetail from '../pages/xuankexinxi/detail'
import xuankexinxiAdd from '../pages/xuankexinxi/add'
import kaoshianpaiList from '../pages/kaoshianpai/list'
import kaoshianpaiDetail from '../pages/kaoshianpai/detail'
import kaoshianpaiAdd from '../pages/kaoshianpai/add'
import xueshengchengjiList from '../pages/xueshengchengji/list'
import xueshengchengjiDetail from '../pages/xueshengchengji/detail'
import xueshengchengjiAdd from '../pages/xueshengchengji/add'
import kaoshichengjiList from '../pages/kaoshichengji/list'
import kaoshichengjiDetail from '../pages/kaoshichengji/detail'
import kaoshichengjiAdd from '../pages/kaoshichengji/add'
import xueshengkaoqinList from '../pages/xueshengkaoqin/list'
import xueshengkaoqinDetail from '../pages/xueshengkaoqin/detail'
import xueshengkaoqinAdd from '../pages/xueshengkaoqin/add'
import banjixinxiList from '../pages/banjixinxi/list'
import banjixinxiDetail from '../pages/banjixinxi/detail'
import banjixinxiAdd from '../pages/banjixinxi/add'
import jiaoxuerenwuList from '../pages/jiaoxuerenwu/list'
import jiaoxuerenwuDetail from '../pages/jiaoxuerenwu/detail'
import jiaoxuerenwuAdd from '../pages/jiaoxuerenwu/add'
import kejianList from '../pages/kejian/list'
import kejianDetail from '../pages/kejian/detail'
import kejianAdd from '../pages/kejian/add'
import ziliaogongxiangList from '../pages/ziliaogongxiang/list'
import ziliaogongxiangDetail from '../pages/ziliaogongxiang/detail'
import ziliaogongxiangAdd from '../pages/ziliaogongxiang/add'
import ziliaofenleiList from '../pages/ziliaofenlei/list'
import ziliaofenleiDetail from '../pages/ziliaofenlei/detail'
import ziliaofenleiAdd from '../pages/ziliaofenlei/add'
import jiaoshiqingjiaList from '../pages/jiaoshiqingjia/list'
import jiaoshiqingjiaDetail from '../pages/jiaoshiqingjia/detail'
import jiaoshiqingjiaAdd from '../pages/jiaoshiqingjia/add'
import xueshengqingjiaList from '../pages/xueshengqingjia/list'
import xueshengqingjiaDetail from '../pages/xueshengqingjia/detail'
import xueshengqingjiaAdd from '../pages/xueshengqingjia/add'
import pingjiayufankuiList from '../pages/pingjiayufankui/list'
import pingjiayufankuiDetail from '../pages/pingjiayufankui/detail'
import pingjiayufankuiAdd from '../pages/pingjiayufankui/add'
import pingjiaolaoshiList from '../pages/pingjiaolaoshi/list'
import pingjiaolaoshiDetail from '../pages/pingjiaolaoshi/detail'
import pingjiaolaoshiAdd from '../pages/pingjiaolaoshi/add'
import kaoshibaomingList from '../pages/kaoshibaoming/list'
import kaoshibaomingDetail from '../pages/kaoshibaoming/detail'
import kaoshibaomingAdd from '../pages/kaoshibaoming/add'
import jiaoshikaoheList from '../pages/jiaoshikaohe/list'
import jiaoshikaoheDetail from '../pages/jiaoshikaohe/detail'
import jiaoshikaoheAdd from '../pages/jiaoshikaohe/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import popupremindList from '../pages/popupremind/list'
import popupremindDetail from '../pages/popupremind/detail'
import popupremindAdd from '../pages/popupremind/add'
import aboutusList from '../pages/aboutus/list'
import aboutusDetail from '../pages/aboutus/detail'
import aboutusAdd from '../pages/aboutus/add'
import systemintroList from '../pages/systemintro/list'
import systemintroDetail from '../pages/systemintro/detail'
import systemintroAdd from '../pages/systemintro/add'
import discussziliaogongxiangList from '../pages/discussziliaogongxiang/list'
import discussziliaogongxiangDetail from '../pages/discussziliaogongxiang/detail'
import discussziliaogongxiangAdd from '../pages/discussziliaogongxiang/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'xuesheng',
					component: xueshengList
				},
				{
					path: 'xueshengDetail',
					component: xueshengDetail
				},
				{
					path: 'xueshengAdd',
					component: xueshengAdd
				},
				{
					path: 'jiaoshi',
					component: jiaoshiList
				},
				{
					path: 'jiaoshiDetail',
					component: jiaoshiDetail
				},
				{
					path: 'jiaoshiAdd',
					component: jiaoshiAdd
				},
				{
					path: 'xueji',
					component: xuejiList
				},
				{
					path: 'xuejiDetail',
					component: xuejiDetail
				},
				{
					path: 'xuejiAdd',
					component: xuejiAdd
				},
				{
					path: 'kechengxinxi',
					component: kechengxinxiList
				},
				{
					path: 'kechengxinxiDetail',
					component: kechengxinxiDetail
				},
				{
					path: 'kechengxinxiAdd',
					component: kechengxinxiAdd
				},
				{
					path: 'kechengfenlei',
					component: kechengfenleiList
				},
				{
					path: 'kechengfenleiDetail',
					component: kechengfenleiDetail
				},
				{
					path: 'kechengfenleiAdd',
					component: kechengfenleiAdd
				},
				{
					path: 'xuankexinxi',
					component: xuankexinxiList
				},
				{
					path: 'xuankexinxiDetail',
					component: xuankexinxiDetail
				},
				{
					path: 'xuankexinxiAdd',
					component: xuankexinxiAdd
				},
				{
					path: 'kaoshianpai',
					component: kaoshianpaiList
				},
				{
					path: 'kaoshianpaiDetail',
					component: kaoshianpaiDetail
				},
				{
					path: 'kaoshianpaiAdd',
					component: kaoshianpaiAdd
				},
				{
					path: 'xueshengchengji',
					component: xueshengchengjiList
				},
				{
					path: 'xueshengchengjiDetail',
					component: xueshengchengjiDetail
				},
				{
					path: 'xueshengchengjiAdd',
					component: xueshengchengjiAdd
				},
				{
					path: 'kaoshichengji',
					component: kaoshichengjiList
				},
				{
					path: 'kaoshichengjiDetail',
					component: kaoshichengjiDetail
				},
				{
					path: 'kaoshichengjiAdd',
					component: kaoshichengjiAdd
				},
				{
					path: 'xueshengkaoqin',
					component: xueshengkaoqinList
				},
				{
					path: 'xueshengkaoqinDetail',
					component: xueshengkaoqinDetail
				},
				{
					path: 'xueshengkaoqinAdd',
					component: xueshengkaoqinAdd
				},
				{
					path: 'banjixinxi',
					component: banjixinxiList
				},
				{
					path: 'banjixinxiDetail',
					component: banjixinxiDetail
				},
				{
					path: 'banjixinxiAdd',
					component: banjixinxiAdd
				},
				{
					path: 'jiaoxuerenwu',
					component: jiaoxuerenwuList
				},
				{
					path: 'jiaoxuerenwuDetail',
					component: jiaoxuerenwuDetail
				},
				{
					path: 'jiaoxuerenwuAdd',
					component: jiaoxuerenwuAdd
				},
				{
					path: 'kejian',
					component: kejianList
				},
				{
					path: 'kejianDetail',
					component: kejianDetail
				},
				{
					path: 'kejianAdd',
					component: kejianAdd
				},
				{
					path: 'ziliaogongxiang',
					component: ziliaogongxiangList
				},
				{
					path: 'ziliaogongxiangDetail',
					component: ziliaogongxiangDetail
				},
				{
					path: 'ziliaogongxiangAdd',
					component: ziliaogongxiangAdd
				},
				{
					path: 'ziliaofenlei',
					component: ziliaofenleiList
				},
				{
					path: 'ziliaofenleiDetail',
					component: ziliaofenleiDetail
				},
				{
					path: 'ziliaofenleiAdd',
					component: ziliaofenleiAdd
				},
				{
					path: 'jiaoshiqingjia',
					component: jiaoshiqingjiaList
				},
				{
					path: 'jiaoshiqingjiaDetail',
					component: jiaoshiqingjiaDetail
				},
				{
					path: 'jiaoshiqingjiaAdd',
					component: jiaoshiqingjiaAdd
				},
				{
					path: 'xueshengqingjia',
					component: xueshengqingjiaList
				},
				{
					path: 'xueshengqingjiaDetail',
					component: xueshengqingjiaDetail
				},
				{
					path: 'xueshengqingjiaAdd',
					component: xueshengqingjiaAdd
				},
				{
					path: 'pingjiayufankui',
					component: pingjiayufankuiList
				},
				{
					path: 'pingjiayufankuiDetail',
					component: pingjiayufankuiDetail
				},
				{
					path: 'pingjiayufankuiAdd',
					component: pingjiayufankuiAdd
				},
				{
					path: 'pingjiaolaoshi',
					component: pingjiaolaoshiList
				},
				{
					path: 'pingjiaolaoshiDetail',
					component: pingjiaolaoshiDetail
				},
				{
					path: 'pingjiaolaoshiAdd',
					component: pingjiaolaoshiAdd
				},
				{
					path: 'kaoshibaoming',
					component: kaoshibaomingList
				},
				{
					path: 'kaoshibaomingDetail',
					component: kaoshibaomingDetail
				},
				{
					path: 'kaoshibaomingAdd',
					component: kaoshibaomingAdd
				},
				{
					path: 'jiaoshikaohe',
					component: jiaoshikaoheList
				},
				{
					path: 'jiaoshikaoheDetail',
					component: jiaoshikaoheDetail
				},
				{
					path: 'jiaoshikaoheAdd',
					component: jiaoshikaoheAdd
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
				{
					path: 'popupremind',
					component: popupremindList
				},
				{
					path: 'popupremindDetail',
					component: popupremindDetail
				},
				{
					path: 'popupremindAdd',
					component: popupremindAdd
				},
				{
					path: 'aboutus',
					component: aboutusList
				},
				{
					path: 'aboutusDetail',
					component: aboutusDetail
				},
				{
					path: 'aboutusAdd',
					component: aboutusAdd
				},
				{
					path: 'systemintro',
					component: systemintroList
				},
				{
					path: 'systemintroDetail',
					component: systemintroDetail
				},
				{
					path: 'systemintroAdd',
					component: systemintroAdd
				},
				{
					path: 'discussziliaogongxiang',
					component: discussziliaogongxiangList
				},
				{
					path: 'discussziliaogongxiangDetail',
					component: discussziliaogongxiangDetail
				},
				{
					path: 'discussziliaogongxiangAdd',
					component: discussziliaogongxiangAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
