package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.JiaoxuerenwuDao;
import com.entity.JiaoxuerenwuEntity;
import com.service.JiaoxuerenwuService;
import com.entity.vo.JiaoxuerenwuVO;
import com.entity.view.JiaoxuerenwuView;

@Service("jiaoxuerenwuService")
public class JiaoxuerenwuServiceImpl extends ServiceImpl<JiaoxuerenwuDao, JiaoxuerenwuEntity> implements JiaoxuerenwuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiaoxuerenwuEntity> page = this.selectPage(
                new Query<JiaoxuerenwuEntity>(params).getPage(),
                new EntityWrapper<JiaoxuerenwuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiaoxuerenwuEntity> wrapper) {
		  Page<JiaoxuerenwuView> page =new Query<JiaoxuerenwuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<JiaoxuerenwuVO> selectListVO(Wrapper<JiaoxuerenwuEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JiaoxuerenwuVO selectVO(Wrapper<JiaoxuerenwuEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JiaoxuerenwuView> selectListView(Wrapper<JiaoxuerenwuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiaoxuerenwuView selectView(Wrapper<JiaoxuerenwuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
