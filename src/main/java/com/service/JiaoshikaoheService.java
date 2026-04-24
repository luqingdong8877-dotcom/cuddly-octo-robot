package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JiaoshikaoheEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JiaoshikaoheVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JiaoshikaoheView;


/**
 * 教师考核
 *
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
public interface JiaoshikaoheService extends IService<JiaoshikaoheEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiaoshikaoheVO> selectListVO(Wrapper<JiaoshikaoheEntity> wrapper);
   	
   	JiaoshikaoheVO selectVO(@Param("ew") Wrapper<JiaoshikaoheEntity> wrapper);
   	
   	List<JiaoshikaoheView> selectListView(Wrapper<JiaoshikaoheEntity> wrapper);
   	
   	JiaoshikaoheView selectView(@Param("ew") Wrapper<JiaoshikaoheEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiaoshikaoheEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<JiaoshikaoheEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<JiaoshikaoheEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<JiaoshikaoheEntity> wrapper);



}

