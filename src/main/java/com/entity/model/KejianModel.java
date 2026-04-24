package com.entity.model;

import com.entity.KejianEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 课件
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
public class KejianModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 教师姓名
	 */
	
	private String jiaoshixingming;
		
	/**
	 * 课件名称
	 */
	
	private String kejianmingcheng;
		
	/**
	 * 课件内容
	 */
	
	private String kejianneirong;
		
	/**
	 * 课件
	 */
	
	private String kejian;
		
	/**
	 * 上传日期
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date shangchuanriqi;
		
	/**
	 * 课件封面
	 */
	
	private String kejianfengmian;
				
	
	/**
	 * 设置：教师姓名
	 */
	 
	public void setJiaoshixingming(String jiaoshixingming) {
		this.jiaoshixingming = jiaoshixingming;
	}
	
	/**
	 * 获取：教师姓名
	 */
	public String getJiaoshixingming() {
		return jiaoshixingming;
	}
				
	
	/**
	 * 设置：课件名称
	 */
	 
	public void setKejianmingcheng(String kejianmingcheng) {
		this.kejianmingcheng = kejianmingcheng;
	}
	
	/**
	 * 获取：课件名称
	 */
	public String getKejianmingcheng() {
		return kejianmingcheng;
	}
				
	
	/**
	 * 设置：课件内容
	 */
	 
	public void setKejianneirong(String kejianneirong) {
		this.kejianneirong = kejianneirong;
	}
	
	/**
	 * 获取：课件内容
	 */
	public String getKejianneirong() {
		return kejianneirong;
	}
				
	
	/**
	 * 设置：课件
	 */
	 
	public void setKejian(String kejian) {
		this.kejian = kejian;
	}
	
	/**
	 * 获取：课件
	 */
	public String getKejian() {
		return kejian;
	}
				
	
	/**
	 * 设置：上传日期
	 */
	 
	public void setShangchuanriqi(Date shangchuanriqi) {
		this.shangchuanriqi = shangchuanriqi;
	}
	
	/**
	 * 获取：上传日期
	 */
	public Date getShangchuanriqi() {
		return shangchuanriqi;
	}
				
	
	/**
	 * 设置：课件封面
	 */
	 
	public void setKejianfengmian(String kejianfengmian) {
		this.kejianfengmian = kejianfengmian;
	}
	
	/**
	 * 获取：课件封面
	 */
	public String getKejianfengmian() {
		return kejianfengmian;
	}
			
}
