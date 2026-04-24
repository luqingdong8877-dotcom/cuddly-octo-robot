package com.entity.model;

import com.entity.XuejiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 学籍
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
public class XuejiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 学生姓名
	 */
	
	private String xueshengxingming;
		
	/**
	 * 学籍情况
	 */
	
	private String xuejiqingkuang;
		
	/**
	 * 变动时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date biandongshijian;
		
	/**
	 * 变动说明
	 */
	
	private String biandongshuoming;
		
	/**
	 * 头像
	 */
	
	private String touxiang;
				
	
	/**
	 * 设置：学生姓名
	 */
	 
	public void setXueshengxingming(String xueshengxingming) {
		this.xueshengxingming = xueshengxingming;
	}
	
	/**
	 * 获取：学生姓名
	 */
	public String getXueshengxingming() {
		return xueshengxingming;
	}
				
	
	/**
	 * 设置：学籍情况
	 */
	 
	public void setXuejiqingkuang(String xuejiqingkuang) {
		this.xuejiqingkuang = xuejiqingkuang;
	}
	
	/**
	 * 获取：学籍情况
	 */
	public String getXuejiqingkuang() {
		return xuejiqingkuang;
	}
				
	
	/**
	 * 设置：变动时间
	 */
	 
	public void setBiandongshijian(Date biandongshijian) {
		this.biandongshijian = biandongshijian;
	}
	
	/**
	 * 获取：变动时间
	 */
	public Date getBiandongshijian() {
		return biandongshijian;
	}
				
	
	/**
	 * 设置：变动说明
	 */
	 
	public void setBiandongshuoming(String biandongshuoming) {
		this.biandongshuoming = biandongshuoming;
	}
	
	/**
	 * 获取：变动说明
	 */
	public String getBiandongshuoming() {
		return biandongshuoming;
	}
				
	
	/**
	 * 设置：头像
	 */
	 
	public void setTouxiang(String touxiang) {
		this.touxiang = touxiang;
	}
	
	/**
	 * 获取：头像
	 */
	public String getTouxiang() {
		return touxiang;
	}
			
}
