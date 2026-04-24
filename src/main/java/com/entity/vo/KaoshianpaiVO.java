package com.entity.vo;

import com.entity.KaoshianpaiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 考试安排
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
public class KaoshianpaiVO  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 考试地点
	 */
	
	private String kaoshididian;
		
	/**
	 * 考试时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date kaoshishijian;
		
	/**
	 * 考试要求
	 */
	
	private String kaoshiyaoqiu;
		
	/**
	 * 考试封面
	 */
	
	private String kaoshifengmian;
		
	/**
	 * 教师工号
	 */
	
	private String jiaoshigonghao;
		
	/**
	 * 监考教师
	 */
	
	private String jiaoshixingming;
				
	
	/**
	 * 设置：考试地点
	 */
	 
	public void setKaoshididian(String kaoshididian) {
		this.kaoshididian = kaoshididian;
	}
	
	/**
	 * 获取：考试地点
	 */
	public String getKaoshididian() {
		return kaoshididian;
	}
				
	
	/**
	 * 设置：考试时间
	 */
	 
	public void setKaoshishijian(Date kaoshishijian) {
		this.kaoshishijian = kaoshishijian;
	}
	
	/**
	 * 获取：考试时间
	 */
	public Date getKaoshishijian() {
		return kaoshishijian;
	}
				
	
	/**
	 * 设置：考试要求
	 */
	 
	public void setKaoshiyaoqiu(String kaoshiyaoqiu) {
		this.kaoshiyaoqiu = kaoshiyaoqiu;
	}
	
	/**
	 * 获取：考试要求
	 */
	public String getKaoshiyaoqiu() {
		return kaoshiyaoqiu;
	}
				
	
	/**
	 * 设置：考试封面
	 */
	 
	public void setKaoshifengmian(String kaoshifengmian) {
		this.kaoshifengmian = kaoshifengmian;
	}
	
	/**
	 * 获取：考试封面
	 */
	public String getKaoshifengmian() {
		return kaoshifengmian;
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
	 * 设置：监考教师
	 */
	 
	public void setJiaoshixingming(String jiaoshixingming) {
		this.jiaoshixingming = jiaoshixingming;
	}
	
	/**
	 * 获取：监考教师
	 */
	public String getJiaoshixingming() {
		return jiaoshixingming;
	}
			
}
