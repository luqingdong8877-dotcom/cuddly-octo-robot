package com.dao;

import com.entity.PingjiayufankuiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.PingjiayufankuiVO;
import com.entity.view.PingjiayufankuiView;


/**
 * 评价与反馈
 * 
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
public interface PingjiayufankuiDao extends BaseMapper<PingjiayufankuiEntity> {
	
	List<PingjiayufankuiVO> selectListVO(@Param("ew") Wrapper<PingjiayufankuiEntity> wrapper);
	
	PingjiayufankuiVO selectVO(@Param("ew") Wrapper<PingjiayufankuiEntity> wrapper);
	
	List<PingjiayufankuiView> selectListView(@Param("ew") Wrapper<PingjiayufankuiEntity> wrapper);

	List<PingjiayufankuiView> selectListView(Pagination page,@Param("ew") Wrapper<PingjiayufankuiEntity> wrapper);

	
	PingjiayufankuiView selectView(@Param("ew") Wrapper<PingjiayufankuiEntity> wrapper);
	

}
