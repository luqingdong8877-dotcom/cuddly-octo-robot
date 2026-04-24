package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.PingjiaolaoshiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.PingjiaolaoshiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.PingjiaolaoshiView;


/**
 * 评教老师
 *
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
public interface PingjiaolaoshiService extends IService<PingjiaolaoshiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<PingjiaolaoshiVO> selectListVO(Wrapper<PingjiaolaoshiEntity> wrapper);
   	
   	PingjiaolaoshiVO selectVO(@Param("ew") Wrapper<PingjiaolaoshiEntity> wrapper);
   	
   	List<PingjiaolaoshiView> selectListView(Wrapper<PingjiaolaoshiEntity> wrapper);
   	
   	PingjiaolaoshiView selectView(@Param("ew") Wrapper<PingjiaolaoshiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<PingjiaolaoshiEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<PingjiaolaoshiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<PingjiaolaoshiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<PingjiaolaoshiEntity> wrapper);



}

