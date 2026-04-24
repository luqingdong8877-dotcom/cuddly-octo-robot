package com.dao;

import com.entity.ZiliaogongxiangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ZiliaogongxiangVO;
import com.entity.view.ZiliaogongxiangView;


/**
 * 资料共享
 * 
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
public interface ZiliaogongxiangDao extends BaseMapper<ZiliaogongxiangEntity> {
	
	List<ZiliaogongxiangVO> selectListVO(@Param("ew") Wrapper<ZiliaogongxiangEntity> wrapper);
	
	ZiliaogongxiangVO selectVO(@Param("ew") Wrapper<ZiliaogongxiangEntity> wrapper);
	
	List<ZiliaogongxiangView> selectListView(@Param("ew") Wrapper<ZiliaogongxiangEntity> wrapper);

	List<ZiliaogongxiangView> selectListView(Pagination page,@Param("ew") Wrapper<ZiliaogongxiangEntity> wrapper);

	
	ZiliaogongxiangView selectView(@Param("ew") Wrapper<ZiliaogongxiangEntity> wrapper);
	

}
