package com.dao;

import com.entity.JiaoxuerenwuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JiaoxuerenwuVO;
import com.entity.view.JiaoxuerenwuView;


/**
 * 教学任务
 * 
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
public interface JiaoxuerenwuDao extends BaseMapper<JiaoxuerenwuEntity> {
	
	List<JiaoxuerenwuVO> selectListVO(@Param("ew") Wrapper<JiaoxuerenwuEntity> wrapper);
	
	JiaoxuerenwuVO selectVO(@Param("ew") Wrapper<JiaoxuerenwuEntity> wrapper);
	
	List<JiaoxuerenwuView> selectListView(@Param("ew") Wrapper<JiaoxuerenwuEntity> wrapper);

	List<JiaoxuerenwuView> selectListView(Pagination page,@Param("ew") Wrapper<JiaoxuerenwuEntity> wrapper);

	
	JiaoxuerenwuView selectView(@Param("ew") Wrapper<JiaoxuerenwuEntity> wrapper);
	

}
