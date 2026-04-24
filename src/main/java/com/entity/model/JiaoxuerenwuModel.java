package com.entity.model;

import com.entity.JiaoxuerenwuEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 教学任务
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
public class JiaoxuerenwuModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 教师姓名
	 */
	
	private String jiaoshixingming;
		
	/**
	 * 学科领域
	 */
	
	private String xuekelingyu;
		
	/**
	 * 教学任务
	 */
	
	private String jiaoxuerenwu;
		
	/**
	 * 评估标准
	 */
	
	private String pinggubiaozhun;
		
	/**
	 * 评估结果
	 */
	
	private String pinggujieguo;
		
	/**
	 * 反馈意见
	 */
	
	private String fankuiyijian;
		
	/**
	 * 完成时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date wanchengshijian;
		
	/**
	 * 分配对象
	 */
	
	private String fenpeiduixiang;
				
	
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
	 * 设置：学科领域
	 */
	 
	public void setXuekelingyu(String xuekelingyu) {
		this.xuekelingyu = xuekelingyu;
	}
	
	/**
	 * 获取：学科领域
	 */
	public String getXuekelingyu() {
		return xuekelingyu;
	}
				
	
	/**
	 * 设置：教学任务
	 */
	 
	public void setJiaoxuerenwu(String jiaoxuerenwu) {
		this.jiaoxuerenwu = jiaoxuerenwu;
	}
	
	/**
	 * 获取：教学任务
	 */
	public String getJiaoxuerenwu() {
		return jiaoxuerenwu;
	}
				
	
	/**
	 * 设置：评估标准
	 */
	 
	public void setPinggubiaozhun(String pinggubiaozhun) {
		this.pinggubiaozhun = pinggubiaozhun;
	}
	
	/**
	 * 获取：评估标准
	 */
	public String getPinggubiaozhun() {
		return pinggubiaozhun;
	}
				
	
	/**
	 * 设置：评估结果
	 */
	 
	public void setPinggujieguo(String pinggujieguo) {
		this.pinggujieguo = pinggujieguo;
	}
	
	/**
	 * 获取：评估结果
	 */
	public String getPinggujieguo() {
		return pinggujieguo;
	}
				
	
	/**
	 * 设置：反馈意见
	 */
	 
	public void setFankuiyijian(String fankuiyijian) {
		this.fankuiyijian = fankuiyijian;
	}
	
	/**
	 * 获取：反馈意见
	 */
	public String getFankuiyijian() {
		return fankuiyijian;
	}
				
	
	/**
	 * 设置：完成时间
	 */
	 
	public void setWanchengshijian(Date wanchengshijian) {
		this.wanchengshijian = wanchengshijian;
	}
	
	/**
	 * 获取：完成时间
	 */
	public Date getWanchengshijian() {
		return wanchengshijian;
	}
				
	
	/**
	 * 设置：分配对象
	 */
	 
	public void setFenpeiduixiang(String fenpeiduixiang) {
		this.fenpeiduixiang = fenpeiduixiang;
	}
	
	/**
	 * 获取：分配对象
	 */
	public String getFenpeiduixiang() {
		return fenpeiduixiang;
	}
			
}
