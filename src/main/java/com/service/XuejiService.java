package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.XuejiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.XuejiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.XuejiView;


/**
 * 学籍
 *
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
public interface XuejiService extends IService<XuejiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XuejiVO> selectListVO(Wrapper<XuejiEntity> wrapper);
   	
   	XuejiVO selectVO(@Param("ew") Wrapper<XuejiEntity> wrapper);
   	
   	List<XuejiView> selectListView(Wrapper<XuejiEntity> wrapper);
   	
   	XuejiView selectView(@Param("ew") Wrapper<XuejiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XuejiEntity> wrapper);

   	

}

