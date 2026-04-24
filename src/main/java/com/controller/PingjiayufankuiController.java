package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.PingjiayufankuiEntity;
import com.entity.view.PingjiayufankuiView;

import com.service.PingjiayufankuiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 评价与反馈
 * 后端接口
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
@RestController
@RequestMapping("/pingjiayufankui")
public class PingjiayufankuiController {
    @Autowired
    private PingjiayufankuiService pingjiayufankuiService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,PingjiayufankuiEntity pingjiayufankui,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiaoshi")) {
			pingjiayufankui.setJiaoshigonghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("xuesheng")) {
			pingjiayufankui.setXuehao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<PingjiayufankuiEntity> ew = new EntityWrapper<PingjiayufankuiEntity>();

		PageUtils page = pingjiayufankuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, pingjiayufankui), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,PingjiayufankuiEntity pingjiayufankui, 
		HttpServletRequest request){
        EntityWrapper<PingjiayufankuiEntity> ew = new EntityWrapper<PingjiayufankuiEntity>();

		PageUtils page = pingjiayufankuiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, pingjiayufankui), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( PingjiayufankuiEntity pingjiayufankui){
       	EntityWrapper<PingjiayufankuiEntity> ew = new EntityWrapper<PingjiayufankuiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( pingjiayufankui, "pingjiayufankui")); 
        return R.ok().put("data", pingjiayufankuiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(PingjiayufankuiEntity pingjiayufankui){
        EntityWrapper< PingjiayufankuiEntity> ew = new EntityWrapper< PingjiayufankuiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( pingjiayufankui, "pingjiayufankui")); 
		PingjiayufankuiView pingjiayufankuiView =  pingjiayufankuiService.selectView(ew);
		return R.ok("查询评价与反馈成功").put("data", pingjiayufankuiView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        PingjiayufankuiEntity pingjiayufankui = pingjiayufankuiService.selectById(id);
        return R.ok().put("data", pingjiayufankui);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        PingjiayufankuiEntity pingjiayufankui = pingjiayufankuiService.selectById(id);
        return R.ok().put("data", pingjiayufankui);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody PingjiayufankuiEntity pingjiayufankui, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(pingjiayufankui);
        pingjiayufankuiService.insert(pingjiayufankui);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody PingjiayufankuiEntity pingjiayufankui, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(pingjiayufankui);
        pingjiayufankuiService.insert(pingjiayufankui);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody PingjiayufankuiEntity pingjiayufankui, HttpServletRequest request){
        //ValidatorUtils.validateEntity(pingjiayufankui);
        pingjiayufankuiService.updateById(pingjiayufankui);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        pingjiayufankuiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
