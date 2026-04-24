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


import com.dao.JiaoshikaoheDao;
import com.entity.JiaoshikaoheEntity;
import com.service.JiaoshikaoheService;
import com.entity.vo.JiaoshikaoheVO;
import com.entity.view.JiaoshikaoheView;

@Service("jiaoshikaoheService")
public class JiaoshikaoheServiceImpl extends ServiceImpl<JiaoshikaoheDao, JiaoshikaoheEntity> implements JiaoshikaoheService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiaoshikaoheEntity> page = this.selectPage(
                new Query<JiaoshikaoheEntity>(params).getPage(),
                new EntityWrapper<JiaoshikaoheEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiaoshikaoheEntity> wrapper) {
		  Page<JiaoshikaoheView> page =new Query<JiaoshikaoheView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<JiaoshikaoheVO> selectListVO(Wrapper<JiaoshikaoheEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JiaoshikaoheVO selectVO(Wrapper<JiaoshikaoheEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JiaoshikaoheView> selectListView(Wrapper<JiaoshikaoheEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiaoshikaoheView selectView(Wrapper<JiaoshikaoheEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<JiaoshikaoheEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<JiaoshikaoheEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<JiaoshikaoheEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
