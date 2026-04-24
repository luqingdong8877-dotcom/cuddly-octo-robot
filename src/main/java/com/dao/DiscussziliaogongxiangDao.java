package com.dao;

import com.entity.DiscussziliaogongxiangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussziliaogongxiangVO;
import com.entity.view.DiscussziliaogongxiangView;


/**
 * 资料共享评论表
 * 
 * @author 
 * @email 
 * @date 2030-05-06 21:12:52
 */
public interface DiscussziliaogongxiangDao extends BaseMapper<DiscussziliaogongxiangEntity> {
	
	List<DiscussziliaogongxiangVO> selectListVO(@Param("ew") Wrapper<DiscussziliaogongxiangEntity> wrapper);
	
	DiscussziliaogongxiangVO selectVO(@Param("ew") Wrapper<DiscussziliaogongxiangEntity> wrapper);
	
	List<DiscussziliaogongxiangView> selectListView(@Param("ew") Wrapper<DiscussziliaogongxiangEntity> wrapper);

	List<DiscussziliaogongxiangView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussziliaogongxiangEntity> wrapper);

	
	DiscussziliaogongxiangView selectView(@Param("ew") Wrapper<DiscussziliaogongxiangEntity> wrapper);
	

}
