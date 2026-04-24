package com.dao;

import com.entity.JiaoshikaoheEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JiaoshikaoheVO;
import com.entity.view.JiaoshikaoheView;


/**
 * 教师考核
 * 
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
public interface JiaoshikaoheDao extends BaseMapper<JiaoshikaoheEntity> {
	
	List<JiaoshikaoheVO> selectListVO(@Param("ew") Wrapper<JiaoshikaoheEntity> wrapper);
	
	JiaoshikaoheVO selectVO(@Param("ew") Wrapper<JiaoshikaoheEntity> wrapper);
	
	List<JiaoshikaoheView> selectListView(@Param("ew") Wrapper<JiaoshikaoheEntity> wrapper);

	List<JiaoshikaoheView> selectListView(Pagination page,@Param("ew") Wrapper<JiaoshikaoheEntity> wrapper);

	
	JiaoshikaoheView selectView(@Param("ew") Wrapper<JiaoshikaoheEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JiaoshikaoheEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JiaoshikaoheEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JiaoshikaoheEntity> wrapper);



}
