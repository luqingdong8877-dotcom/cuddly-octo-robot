package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.KejianEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.KejianVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.KejianView;


/**
 * 课件
 *
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
public interface KejianService extends IService<KejianEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KejianVO> selectListVO(Wrapper<KejianEntity> wrapper);
   	
   	KejianVO selectVO(@Param("ew") Wrapper<KejianEntity> wrapper);
   	
   	List<KejianView> selectListView(Wrapper<KejianEntity> wrapper);
   	
   	KejianView selectView(@Param("ew") Wrapper<KejianEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<KejianEntity> wrapper);

   	

}

