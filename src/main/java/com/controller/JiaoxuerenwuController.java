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

import com.entity.JiaoxuerenwuEntity;
import com.entity.view.JiaoxuerenwuView;

import com.service.JiaoxuerenwuService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 教学任务
 * 后端接口
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
@RestController
@RequestMapping("/jiaoxuerenwu")
public class JiaoxuerenwuController {
    @Autowired
    private JiaoxuerenwuService jiaoxuerenwuService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,JiaoxuerenwuEntity jiaoxuerenwu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiaoshi")) {
			jiaoxuerenwu.setJiaoshigonghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<JiaoxuerenwuEntity> ew = new EntityWrapper<JiaoxuerenwuEntity>();

		PageUtils page = jiaoxuerenwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiaoxuerenwu), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,JiaoxuerenwuEntity jiaoxuerenwu, 
		HttpServletRequest request){
        EntityWrapper<JiaoxuerenwuEntity> ew = new EntityWrapper<JiaoxuerenwuEntity>();

		PageUtils page = jiaoxuerenwuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, jiaoxuerenwu), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( JiaoxuerenwuEntity jiaoxuerenwu){
       	EntityWrapper<JiaoxuerenwuEntity> ew = new EntityWrapper<JiaoxuerenwuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( jiaoxuerenwu, "jiaoxuerenwu")); 
        return R.ok().put("data", jiaoxuerenwuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(JiaoxuerenwuEntity jiaoxuerenwu){
        EntityWrapper< JiaoxuerenwuEntity> ew = new EntityWrapper< JiaoxuerenwuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( jiaoxuerenwu, "jiaoxuerenwu")); 
		JiaoxuerenwuView jiaoxuerenwuView =  jiaoxuerenwuService.selectView(ew);
		return R.ok("查询教学任务成功").put("data", jiaoxuerenwuView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        JiaoxuerenwuEntity jiaoxuerenwu = jiaoxuerenwuService.selectById(id);
        return R.ok().put("data", jiaoxuerenwu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        JiaoxuerenwuEntity jiaoxuerenwu = jiaoxuerenwuService.selectById(id);
        return R.ok().put("data", jiaoxuerenwu);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody JiaoxuerenwuEntity jiaoxuerenwu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jiaoxuerenwu);
        jiaoxuerenwuService.insert(jiaoxuerenwu);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody JiaoxuerenwuEntity jiaoxuerenwu, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(jiaoxuerenwu);
        jiaoxuerenwuService.insert(jiaoxuerenwu);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody JiaoxuerenwuEntity jiaoxuerenwu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(jiaoxuerenwu);
        jiaoxuerenwuService.updateById(jiaoxuerenwu);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        jiaoxuerenwuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
