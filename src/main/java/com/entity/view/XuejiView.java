package com.entity.view;

import com.entity.XuejiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 学籍
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
@TableName("xueji")
public class XuejiView  extends XuejiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public XuejiView(){
	}
 
 	public XuejiView(XuejiEntity xuejiEntity){
 	try {
			BeanUtils.copyProperties(this, xuejiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
