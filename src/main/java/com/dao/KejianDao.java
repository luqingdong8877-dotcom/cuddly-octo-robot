package com.dao;

import com.entity.KejianEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.KejianVO;
import com.entity.view.KejianView;


/**
 * 课件
 * 
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
public interface KejianDao extends BaseMapper<KejianEntity> {
	
	List<KejianVO> selectListVO(@Param("ew") Wrapper<KejianEntity> wrapper);
	
	KejianVO selectVO(@Param("ew") Wrapper<KejianEntity> wrapper);
	
	List<KejianView> selectListView(@Param("ew") Wrapper<KejianEntity> wrapper);

	List<KejianView> selectListView(Pagination page,@Param("ew") Wrapper<KejianEntity> wrapper);

	
	KejianView selectView(@Param("ew") Wrapper<KejianEntity> wrapper);
	

}
