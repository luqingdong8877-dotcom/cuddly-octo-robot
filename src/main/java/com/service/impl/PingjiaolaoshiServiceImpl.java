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


import com.dao.PingjiaolaoshiDao;
import com.entity.PingjiaolaoshiEntity;
import com.service.PingjiaolaoshiService;
import com.entity.vo.PingjiaolaoshiVO;
import com.entity.view.PingjiaolaoshiView;

@Service("pingjiaolaoshiService")
public class PingjiaolaoshiServiceImpl extends ServiceImpl<PingjiaolaoshiDao, PingjiaolaoshiEntity> implements PingjiaolaoshiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<PingjiaolaoshiEntity> page = this.selectPage(
                new Query<PingjiaolaoshiEntity>(params).getPage(),
                new EntityWrapper<PingjiaolaoshiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<PingjiaolaoshiEntity> wrapper) {
		  Page<PingjiaolaoshiView> page =new Query<PingjiaolaoshiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<PingjiaolaoshiVO> selectListVO(Wrapper<PingjiaolaoshiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public PingjiaolaoshiVO selectVO(Wrapper<PingjiaolaoshiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<PingjiaolaoshiView> selectListView(Wrapper<PingjiaolaoshiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public PingjiaolaoshiView selectView(Wrapper<PingjiaolaoshiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<PingjiaolaoshiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<PingjiaolaoshiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<PingjiaolaoshiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
