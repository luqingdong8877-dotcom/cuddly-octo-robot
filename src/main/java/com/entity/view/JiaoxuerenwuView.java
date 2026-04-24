package com.entity.view;

import com.entity.JiaoxuerenwuEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 教学任务
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
@TableName("jiaoxuerenwu")
public class JiaoxuerenwuView  extends JiaoxuerenwuEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public JiaoxuerenwuView(){
	}
 
 	public JiaoxuerenwuView(JiaoxuerenwuEntity jiaoxuerenwuEntity){
 	try {
			BeanUtils.copyProperties(this, jiaoxuerenwuEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
