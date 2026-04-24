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


import com.dao.PingjiayufankuiDao;
import com.entity.PingjiayufankuiEntity;
import com.service.PingjiayufankuiService;
import com.entity.vo.PingjiayufankuiVO;
import com.entity.view.PingjiayufankuiView;

@Service("pingjiayufankuiService")
public class PingjiayufankuiServiceImpl extends ServiceImpl<PingjiayufankuiDao, PingjiayufankuiEntity> implements PingjiayufankuiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<PingjiayufankuiEntity> page = this.selectPage(
                new Query<PingjiayufankuiEntity>(params).getPage(),
                new EntityWrapper<PingjiayufankuiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<PingjiayufankuiEntity> wrapper) {
		  Page<PingjiayufankuiView> page =new Query<PingjiayufankuiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<PingjiayufankuiVO> selectListVO(Wrapper<PingjiayufankuiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public PingjiayufankuiVO selectVO(Wrapper<PingjiayufankuiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<PingjiayufankuiView> selectListView(Wrapper<PingjiayufankuiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public PingjiayufankuiView selectView(Wrapper<PingjiayufankuiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
