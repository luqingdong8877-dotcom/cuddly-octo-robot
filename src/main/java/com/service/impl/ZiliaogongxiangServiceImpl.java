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


import com.dao.ZiliaogongxiangDao;
import com.entity.ZiliaogongxiangEntity;
import com.service.ZiliaogongxiangService;
import com.entity.vo.ZiliaogongxiangVO;
import com.entity.view.ZiliaogongxiangView;

@Service("ziliaogongxiangService")
public class ZiliaogongxiangServiceImpl extends ServiceImpl<ZiliaogongxiangDao, ZiliaogongxiangEntity> implements ZiliaogongxiangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZiliaogongxiangEntity> page = this.selectPage(
                new Query<ZiliaogongxiangEntity>(params).getPage(),
                new EntityWrapper<ZiliaogongxiangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZiliaogongxiangEntity> wrapper) {
		  Page<ZiliaogongxiangView> page =new Query<ZiliaogongxiangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ZiliaogongxiangVO> selectListVO(Wrapper<ZiliaogongxiangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZiliaogongxiangVO selectVO(Wrapper<ZiliaogongxiangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZiliaogongxiangView> selectListView(Wrapper<ZiliaogongxiangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZiliaogongxiangView selectView(Wrapper<ZiliaogongxiangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
