package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ZiliaogongxiangEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ZiliaogongxiangVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ZiliaogongxiangView;


/**
 * 资料共享
 *
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
public interface ZiliaogongxiangService extends IService<ZiliaogongxiangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZiliaogongxiangVO> selectListVO(Wrapper<ZiliaogongxiangEntity> wrapper);
   	
   	ZiliaogongxiangVO selectVO(@Param("ew") Wrapper<ZiliaogongxiangEntity> wrapper);
   	
   	List<ZiliaogongxiangView> selectListView(Wrapper<ZiliaogongxiangEntity> wrapper);
   	
   	ZiliaogongxiangView selectView(@Param("ew") Wrapper<ZiliaogongxiangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZiliaogongxiangEntity> wrapper);

   	

}

