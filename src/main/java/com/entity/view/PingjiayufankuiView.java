package com.entity.view;

import com.entity.PingjiayufankuiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 评价与反馈
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
@TableName("pingjiayufankui")
public class PingjiayufankuiView  extends PingjiayufankuiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public PingjiayufankuiView(){
	}
 
 	public PingjiayufankuiView(PingjiayufankuiEntity pingjiayufankuiEntity){
 	try {
			BeanUtils.copyProperties(this, pingjiayufankuiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
