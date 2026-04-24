package com.entity.model;

import com.entity.XueshengchengjiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 学生成绩
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
public class XueshengchengjiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 学生姓名
	 */
	
	private String xueshengxingming;
		
	/**
	 * 班级
	 */
	
	private String banji;
		
	/**
	 * 平时成绩
	 */
	
	private Double pingshichengji;
		
	/**
	 * 期末成绩
	 */
	
	private Double qimochengji;
		
	/**
	 * 百分之60
	 */
	
	private Double baifenzhi;
		
	/**
	 * 总成绩
	 */
	
	private Double zongchengji;
		
	/**
	 * 绩点
	 */
	
	private Double jidian;
		
	/**
	 * 教师工号
	 */
	
	private String jiaoshigonghao;
		
	/**
	 * 教师姓名
	 */
	
	private String jiaoshixingming;
		
	/**
	 * 图片
	 */
	
	private String tupian;
				
	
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
	 * 设置：班级
	 */
	 
	public void setBanji(String banji) {
		this.banji = banji;
	}
	
	/**
	 * 获取：班级
	 */
	public String getBanji() {
		return banji;
	}
				
	
	/**
	 * 设置：平时成绩
	 */
	 
	public void setPingshichengji(Double pingshichengji) {
		this.pingshichengji = pingshichengji;
	}
	
	/**
	 * 获取：平时成绩
	 */
	public Double getPingshichengji() {
		return pingshichengji;
	}
				
	
	/**
	 * 设置：期末成绩
	 */
	 
	public void setQimochengji(Double qimochengji) {
		this.qimochengji = qimochengji;
	}
	
	/**
	 * 获取：期末成绩
	 */
	public Double getQimochengji() {
		return qimochengji;
	}
				
	
	/**
	 * 设置：百分之60
	 */
	 
	public void setBaifenzhi(Double baifenzhi) {
		this.baifenzhi = baifenzhi;
	}
	
	/**
	 * 获取：百分之60
	 */
	public Double getBaifenzhi() {
		return baifenzhi;
	}
				
	
	/**
	 * 设置：总成绩
	 */
	 
	public void setZongchengji(Double zongchengji) {
		this.zongchengji = zongchengji;
	}
	
	/**
	 * 获取：总成绩
	 */
	public Double getZongchengji() {
		return zongchengji;
	}
				
	
	/**
	 * 设置：绩点
	 */
	 
	public void setJidian(Double jidian) {
		this.jidian = jidian;
	}
	
	/**
	 * 获取：绩点
	 */
	public Double getJidian() {
		return jidian;
	}
				
	
	/**
	 * 设置：教师工号
	 */
	 
	public void setJiaoshigonghao(String jiaoshigonghao) {
		this.jiaoshigonghao = jiaoshigonghao;
	}
	
	/**
	 * 获取：教师工号
	 */
	public String getJiaoshigonghao() {
		return jiaoshigonghao;
	}
				
	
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
	 * 设置：图片
	 */
	 
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
			
}
