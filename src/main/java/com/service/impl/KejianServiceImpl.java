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


import com.dao.KejianDao;
import com.entity.KejianEntity;
import com.service.KejianService;
import com.entity.vo.KejianVO;
import com.entity.view.KejianView;

@Service("kejianService")
public class KejianServiceImpl extends ServiceImpl<KejianDao, KejianEntity> implements KejianService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KejianEntity> page = this.selectPage(
                new Query<KejianEntity>(params).getPage(),
                new EntityWrapper<KejianEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<KejianEntity> wrapper) {
		  Page<KejianView> page =new Query<KejianView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<KejianVO> selectListVO(Wrapper<KejianEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public KejianVO selectVO(Wrapper<KejianEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<KejianView> selectListView(Wrapper<KejianEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KejianView selectView(Wrapper<KejianEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
