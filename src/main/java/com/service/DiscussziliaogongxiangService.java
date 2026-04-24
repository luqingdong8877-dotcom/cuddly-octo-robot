package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussziliaogongxiangEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussziliaogongxiangVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussziliaogongxiangView;


/**
 * 资料共享评论表
 *
 * @author 
 * @email 
 * @date 2030-05-06 21:12:52
 */
public interface DiscussziliaogongxiangService extends IService<DiscussziliaogongxiangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussziliaogongxiangVO> selectListVO(Wrapper<DiscussziliaogongxiangEntity> wrapper);
   	
   	DiscussziliaogongxiangVO selectVO(@Param("ew") Wrapper<DiscussziliaogongxiangEntity> wrapper);
   	
   	List<DiscussziliaogongxiangView> selectListView(Wrapper<DiscussziliaogongxiangEntity> wrapper);
   	
   	DiscussziliaogongxiangView selectView(@Param("ew") Wrapper<DiscussziliaogongxiangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussziliaogongxiangEntity> wrapper);

   	

}

