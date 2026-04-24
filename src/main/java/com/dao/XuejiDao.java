package com.dao;

import com.entity.XuejiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.XuejiVO;
import com.entity.view.XuejiView;


/**
 * 学籍
 * 
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
public interface XuejiDao extends BaseMapper<XuejiEntity> {
	
	List<XuejiVO> selectListVO(@Param("ew") Wrapper<XuejiEntity> wrapper);
	
	XuejiVO selectVO(@Param("ew") Wrapper<XuejiEntity> wrapper);
	
	List<XuejiView> selectListView(@Param("ew") Wrapper<XuejiEntity> wrapper);

	List<XuejiView> selectListView(Pagination page,@Param("ew") Wrapper<XuejiEntity> wrapper);

	
	XuejiView selectView(@Param("ew") Wrapper<XuejiEntity> wrapper);
	

}
