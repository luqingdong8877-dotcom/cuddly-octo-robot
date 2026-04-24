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


import com.dao.XuejiDao;
import com.entity.XuejiEntity;
import com.service.XuejiService;
import com.entity.vo.XuejiVO;
import com.entity.view.XuejiView;

@Service("xuejiService")
public class XuejiServiceImpl extends ServiceImpl<XuejiDao, XuejiEntity> implements XuejiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XuejiEntity> page = this.selectPage(
                new Query<XuejiEntity>(params).getPage(),
                new EntityWrapper<XuejiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XuejiEntity> wrapper) {
		  Page<XuejiView> page =new Query<XuejiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<XuejiVO> selectListVO(Wrapper<XuejiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public XuejiVO selectVO(Wrapper<XuejiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<XuejiView> selectListView(Wrapper<XuejiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XuejiView selectView(Wrapper<XuejiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
