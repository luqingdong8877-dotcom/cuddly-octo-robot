package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JiaoxuerenwuEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JiaoxuerenwuVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JiaoxuerenwuView;


/**
 * 教学任务
 *
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
public interface JiaoxuerenwuService extends IService<JiaoxuerenwuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiaoxuerenwuVO> selectListVO(Wrapper<JiaoxuerenwuEntity> wrapper);
   	
   	JiaoxuerenwuVO selectVO(@Param("ew") Wrapper<JiaoxuerenwuEntity> wrapper);
   	
   	List<JiaoxuerenwuView> selectListView(Wrapper<JiaoxuerenwuEntity> wrapper);
   	
   	JiaoxuerenwuView selectView(@Param("ew") Wrapper<JiaoxuerenwuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiaoxuerenwuEntity> wrapper);

   	

}

