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


import com.dao.DiscussziliaogongxiangDao;
import com.entity.DiscussziliaogongxiangEntity;
import com.service.DiscussziliaogongxiangService;
import com.entity.vo.DiscussziliaogongxiangVO;
import com.entity.view.DiscussziliaogongxiangView;

@Service("discussziliaogongxiangService")
public class DiscussziliaogongxiangServiceImpl extends ServiceImpl<DiscussziliaogongxiangDao, DiscussziliaogongxiangEntity> implements DiscussziliaogongxiangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussziliaogongxiangEntity> page = this.selectPage(
                new Query<DiscussziliaogongxiangEntity>(params).getPage(),
                new EntityWrapper<DiscussziliaogongxiangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussziliaogongxiangEntity> wrapper) {
		  Page<DiscussziliaogongxiangView> page =new Query<DiscussziliaogongxiangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussziliaogongxiangVO> selectListVO(Wrapper<DiscussziliaogongxiangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussziliaogongxiangVO selectVO(Wrapper<DiscussziliaogongxiangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussziliaogongxiangView> selectListView(Wrapper<DiscussziliaogongxiangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussziliaogongxiangView selectView(Wrapper<DiscussziliaogongxiangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
