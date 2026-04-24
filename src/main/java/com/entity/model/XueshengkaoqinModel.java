package com.entity.model;

import com.entity.XueshengkaoqinEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 学生考勤
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
public class XueshengkaoqinModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 考勤周数
	 */
	
	private String kaoqinzhoushu;
		
	/**
	 * 出勤天数
	 */
	
	private Integer chuqintianshu;
		
	/**
	 * 请假天数
	 */
	
	private Integer qingjiatianshu;
		
	/**
	 * 休假天数
	 */
	
	private Integer xiujiatianshu;
		
	/**
	 * 早退天数
	 */
	
	private Integer zaotuitianshu;
		
	/**
	 * 迟到天数
	 */
	
	private Integer chidaotianshu;
		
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
	 * 学号
	 */
	
	private String xuehao;
		
	/**
	 * 班级
	 */
	
	private String banji;
				
	
	/**
	 * 设置：考勤周数
	 */
	 
	public void setKaoqinzhoushu(String kaoqinzhoushu) {
		this.kaoqinzhoushu = kaoqinzhoushu;
	}
	
	/**
	 * 获取：考勤周数
	 */
	public String getKaoqinzhoushu() {
		return kaoqinzhoushu;
	}
				
	
	/**
	 * 设置：出勤天数
	 */
	 
	public void setChuqintianshu(Integer chuqintianshu) {
		this.chuqintianshu = chuqintianshu;
	}
	
	/**
	 * 获取：出勤天数
	 */
	public Integer getChuqintianshu() {
		return chuqintianshu;
	}
				
	
	/**
	 * 设置：请假天数
	 */
	 
	public void setQingjiatianshu(Integer qingjiatianshu) {
		this.qingjiatianshu = qingjiatianshu;
	}
	
	/**
	 * 获取：请假天数
	 */
	public Integer getQingjiatianshu() {
		return qingjiatianshu;
	}
				
	
	/**
	 * 设置：休假天数
	 */
	 
	public void setXiujiatianshu(Integer xiujiatianshu) {
		this.xiujiatianshu = xiujiatianshu;
	}
	
	/**
	 * 获取：休假天数
	 */
	public Integer getXiujiatianshu() {
		return xiujiatianshu;
	}
				
	
	/**
	 * 设置：早退天数
	 */
	 
	public void setZaotuitianshu(Integer zaotuitianshu) {
		this.zaotuitianshu = zaotuitianshu;
	}
	
	/**
	 * 获取：早退天数
	 */
	public Integer getZaotuitianshu() {
		return zaotuitianshu;
	}
				
	
	/**
	 * 设置：迟到天数
	 */
	 
	public void setChidaotianshu(Integer chidaotianshu) {
		this.chidaotianshu = chidaotianshu;
	}
	
	/**
	 * 获取：迟到天数
	 */
	public Integer getChidaotianshu() {
		return chidaotianshu;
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
				
	
	/**
	 * 设置：学号
	 */
	 
	public void setXuehao(String xuehao) {
		this.xuehao = xuehao;
	}
	
	/**
	 * 获取：学号
	 */
	public String getXuehao() {
		return xuehao;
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
			
}
