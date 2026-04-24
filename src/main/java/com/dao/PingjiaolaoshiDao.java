package com.dao;

import com.entity.PingjiaolaoshiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.PingjiaolaoshiVO;
import com.entity.view.PingjiaolaoshiView;


/**
 * 评教老师
 * 
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
public interface PingjiaolaoshiDao extends BaseMapper<PingjiaolaoshiEntity> {
	
	List<PingjiaolaoshiVO> selectListVO(@Param("ew") Wrapper<PingjiaolaoshiEntity> wrapper);
	
	PingjiaolaoshiVO selectVO(@Param("ew") Wrapper<PingjiaolaoshiEntity> wrapper);
	
	List<PingjiaolaoshiView> selectListView(@Param("ew") Wrapper<PingjiaolaoshiEntity> wrapper);

	List<PingjiaolaoshiView> selectListView(Pagination page,@Param("ew") Wrapper<PingjiaolaoshiEntity> wrapper);

	
	PingjiaolaoshiView selectView(@Param("ew") Wrapper<PingjiaolaoshiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<PingjiaolaoshiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<PingjiaolaoshiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<PingjiaolaoshiEntity> wrapper);



}
