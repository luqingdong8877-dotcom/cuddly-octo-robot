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

import com.entity.ZiliaogongxiangEntity;
import com.entity.view.ZiliaogongxiangView;

import com.service.ZiliaogongxiangService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 资料共享
 * 后端接口
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
@RestController
@RequestMapping("/ziliaogongxiang")
public class ZiliaogongxiangController {
    @Autowired
    private ZiliaogongxiangService ziliaogongxiangService;

    @Autowired
    private StoreupService storeupService;



    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZiliaogongxiangEntity ziliaogongxiang,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("xuesheng")) {
			ziliaogongxiang.setXuehao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<ZiliaogongxiangEntity> ew = new EntityWrapper<ZiliaogongxiangEntity>();

		PageUtils page = ziliaogongxiangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, ziliaogongxiang), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZiliaogongxiangEntity ziliaogongxiang, 
		HttpServletRequest request){
        EntityWrapper<ZiliaogongxiangEntity> ew = new EntityWrapper<ZiliaogongxiangEntity>();

		PageUtils page = ziliaogongxiangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, ziliaogongxiang), params), params));
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZiliaogongxiangEntity ziliaogongxiang){
       	EntityWrapper<ZiliaogongxiangEntity> ew = new EntityWrapper<ZiliaogongxiangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( ziliaogongxiang, "ziliaogongxiang")); 
        return R.ok().put("data", ziliaogongxiangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZiliaogongxiangEntity ziliaogongxiang){
        EntityWrapper< ZiliaogongxiangEntity> ew = new EntityWrapper< ZiliaogongxiangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( ziliaogongxiang, "ziliaogongxiang")); 
		ZiliaogongxiangView ziliaogongxiangView =  ziliaogongxiangService.selectView(ew);
		return R.ok("查询资料共享成功").put("data", ziliaogongxiangView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZiliaogongxiangEntity ziliaogongxiang = ziliaogongxiangService.selectById(id);
        return R.ok().put("data", ziliaogongxiang);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZiliaogongxiangEntity ziliaogongxiang = ziliaogongxiangService.selectById(id);
        return R.ok().put("data", ziliaogongxiang);
    }
    


    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        ZiliaogongxiangEntity ziliaogongxiang = ziliaogongxiangService.selectById(id);
        if(type.equals("1")) {
        	ziliaogongxiang.setThumbsupnum(ziliaogongxiang.getThumbsupnum()+1);
        } else {
        	ziliaogongxiang.setCrazilynum(ziliaogongxiang.getCrazilynum()+1);
        }
        ziliaogongxiangService.updateById(ziliaogongxiang);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZiliaogongxiangEntity ziliaogongxiang, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(ziliaogongxiang);
        ziliaogongxiangService.insert(ziliaogongxiang);
        return R.ok();
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZiliaogongxiangEntity ziliaogongxiang, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(ziliaogongxiang);
        ziliaogongxiangService.insert(ziliaogongxiang);
        return R.ok();
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZiliaogongxiangEntity ziliaogongxiang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(ziliaogongxiang);
        ziliaogongxiangService.updateById(ziliaogongxiang);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        ziliaogongxiangService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	










}
