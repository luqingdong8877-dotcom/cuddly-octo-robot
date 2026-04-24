package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.PingjiayufankuiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.PingjiayufankuiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.PingjiayufankuiView;


/**
 * 评价与反馈
 *
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
public interface PingjiayufankuiService extends IService<PingjiayufankuiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<PingjiayufankuiVO> selectListVO(Wrapper<PingjiayufankuiEntity> wrapper);
   	
   	PingjiayufankuiVO selectVO(@Param("ew") Wrapper<PingjiayufankuiEntity> wrapper);
   	
   	List<PingjiayufankuiView> selectListView(Wrapper<PingjiayufankuiEntity> wrapper);
   	
   	PingjiayufankuiView selectView(@Param("ew") Wrapper<PingjiayufankuiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<PingjiayufankuiEntity> wrapper);

   	

}

