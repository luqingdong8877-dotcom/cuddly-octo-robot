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

import com.entity.DiscussziliaogongxiangEntity;
import com.entity.view.DiscussziliaogongxiangView;

import com.service.DiscussziliaogongxiangService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 资料共享评论表
 * 后端接口
 * @author 
 * @email 
 * @date 2030-05-06 21:12:52
 */
@RestController
@RequestMapping("/discussziliaogongxiang")
public class DiscussziliaogongxiangController {
    @Autowired
    private DiscussziliaogongxiangService discussziliaogongxiangService;




    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiscussziliaogongxiangEntity discussziliaogongxiang,
		HttpServletRequest request){
        EntityWrapper<DiscussziliaogongxiangEntity> ew = new EntityWrapper<DiscussziliaogongxiangEntity>();

		PageUtils page = discussziliaogongxiangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussziliaogongxiang), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,DiscussziliaogongxiangEntity discussziliaogongxiang, 
		HttpServletRequest request){
        EntityWrapper<DiscussziliaogongxiangEntity> ew = new EntityWrapper<DiscussziliaogongxiangEntity>();

		PageUtils page = discussziliaogongxiangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussziliaogongxiang), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiscussziliaogongxiangEntity discussziliaogongxiang){
       	EntityWrapper<DiscussziliaogongxiangEntity> ew = new EntityWrapper<DiscussziliaogongxiangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( discussziliaogongxiang, "discussziliaogongxiang")); 
        return R.ok().put("data", discussziliaogongxiangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiscussziliaogongxiangEntity discussziliaogongxiang){
        EntityWrapper< DiscussziliaogongxiangEntity> ew = new EntityWrapper< DiscussziliaogongxiangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( discussziliaogongxiang, "discussziliaogongxiang")); 
		DiscussziliaogongxiangView discussziliaogongxiangView =  discussziliaogongxiangService.selectView(ew);
		return R.ok("查询资料共享评论表成功").put("data", discussziliaogongxiangView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiscussziliaogongxiangEntity discussziliaogongxiang = discussziliaogongxiangService.selectById(id);
        return R.ok().put("data", discussziliaogongxiang);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiscussziliaogongxiangEntity discussziliaogongxiang = discussziliaogongxiangService.selectById(id);
        return R.ok().put("data", discussziliaogongxiang);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiscussziliaogongxiangEntity discussziliaogongxiang, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discussziliaogongxiang);
        discussziliaogongxiangService.insert(discussziliaogongxiang);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiscussziliaogongxiangEntity discussziliaogongxiang, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(discussziliaogongxiang);
        discussziliaogongxiangService.insert(discussziliaogongxiang);
        return R.ok();
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        DiscussziliaogongxiangEntity discussziliaogongxiang = discussziliaogongxiangService.selectOne(new EntityWrapper<DiscussziliaogongxiangEntity>().eq("", username));
        return R.ok().put("data", discussziliaogongxiang);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody DiscussziliaogongxiangEntity discussziliaogongxiang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(discussziliaogongxiang);
        discussziliaogongxiangService.updateById(discussziliaogongxiang);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        discussziliaogongxiangService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	
	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,DiscussziliaogongxiangEntity discussziliaogongxiang, HttpServletRequest request,String pre){
        EntityWrapper<DiscussziliaogongxiangEntity> ew = new EntityWrapper<DiscussziliaogongxiangEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");
		PageUtils page = discussziliaogongxiangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, discussziliaogongxiang), params), params));
        return R.ok().put("data", page);
    }










}
