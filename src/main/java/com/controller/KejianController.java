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

import com.entity.KejianEntity;
import com.entity.view.KejianView;

import com.service.KejianService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 课件
 * 后端接口
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
@RestController
@RequestMapping("/kejian")
public class KejianController {
    @Autowired
    private KejianService kejianService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KejianEntity kejian,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiaoshi")) {
			kejian.setJiaoshigonghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<KejianEntity> ew = new EntityWrapper<KejianEntity>();

		PageUtils page = kejianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kejian), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,KejianEntity kejian, 
		HttpServletRequest request){
        EntityWrapper<KejianEntity> ew = new EntityWrapper<KejianEntity>();

		PageUtils page = kejianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kejian), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( KejianEntity kejian){
       	EntityWrapper<KejianEntity> ew = new EntityWrapper<KejianEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kejian, "kejian")); 
        return R.ok().put("data", kejianService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KejianEntity kejian){
        EntityWrapper< KejianEntity> ew = new EntityWrapper< KejianEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kejian, "kejian")); 
		KejianView kejianView =  kejianService.selectView(ew);
		return R.ok("查询课件成功").put("data", kejianView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KejianEntity kejian = kejianService.selectById(id);
        return R.ok().put("data", kejian);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KejianEntity kejian = kejianService.selectById(id);
        return R.ok().put("data", kejian);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody KejianEntity kejian, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(kejian);
        kejianService.insert(kejian);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody KejianEntity kejian, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(kejian);
        kejianService.insert(kejian);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody KejianEntity kejian, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kejian);
        kejianService.updateById(kejian);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        kejianService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
