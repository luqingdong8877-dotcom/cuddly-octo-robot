package com.entity.model;

import com.entity.PingjiaolaoshiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 评教老师
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
public class PingjiaolaoshiModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 课程名称
	 */
	
	private String kechengmingcheng;
		
	/**
	 * 课程分类
	 */
	
	private String kechengfenlei;
		
	/**
	 * 教师工号
	 */
	
	private String jiaoshigonghao;
		
	/**
	 * 教师姓名
	 */
	
	private String jiaoshixingming;
		
	/**
	 * 学号
	 */
	
	private String xuehao;
		
	/**
	 * 学生姓名
	 */
	
	private String xueshengxingming;
		
	/**
	 * 图片
	 */
	
	private String tupian;
		
	/**
	 * 教学态度
	 */
	
	private Integer jiaoxuetaidu;
		
	/**
	 * 教学内容
	 */
	
	private Integer jiaoxueneirong;
		
	/**
	 * 教学方法
	 */
	
	private Integer jiaoxuefangfa;
		
	/**
	 * 课堂互动
	 */
	
	private Integer ketanghudong;
		
	/**
	 * 评教总分
	 */
	
	private Integer pingjiaozongfen;
		
	/**
	 * 评教时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date pingjiaoshijian;
				
	
	/**
	 * 设置：课程名称
	 */
	 
	public void setKechengmingcheng(String kechengmingcheng) {
		this.kechengmingcheng = kechengmingcheng;
	}
	
	/**
	 * 获取：课程名称
	 */
	public String getKechengmingcheng() {
		return kechengmingcheng;
	}
				
	
	/**
	 * 设置：课程分类
	 */
	 
	public void setKechengfenlei(String kechengfenlei) {
		this.kechengfenlei = kechengfenlei;
	}
	
	/**
	 * 获取：课程分类
	 */
	public String getKechengfenlei() {
		return kechengfenlei;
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
	 * 设置：教学态度
	 */
	 
	public void setJiaoxuetaidu(Integer jiaoxuetaidu) {
		this.jiaoxuetaidu = jiaoxuetaidu;
	}
	
	/**
	 * 获取：教学态度
	 */
	public Integer getJiaoxuetaidu() {
		return jiaoxuetaidu;
	}
				
	
	/**
	 * 设置：教学内容
	 */
	 
	public void setJiaoxueneirong(Integer jiaoxueneirong) {
		this.jiaoxueneirong = jiaoxueneirong;
	}
	
	/**
	 * 获取：教学内容
	 */
	public Integer getJiaoxueneirong() {
		return jiaoxueneirong;
	}
				
	
	/**
	 * 设置：教学方法
	 */
	 
	public void setJiaoxuefangfa(Integer jiaoxuefangfa) {
		this.jiaoxuefangfa = jiaoxuefangfa;
	}
	
	/**
	 * 获取：教学方法
	 */
	public Integer getJiaoxuefangfa() {
		return jiaoxuefangfa;
	}
				
	
	/**
	 * 设置：课堂互动
	 */
	 
	public void setKetanghudong(Integer ketanghudong) {
		this.ketanghudong = ketanghudong;
	}
	
	/**
	 * 获取：课堂互动
	 */
	public Integer getKetanghudong() {
		return ketanghudong;
	}
				
	
	/**
	 * 设置：评教总分
	 */
	 
	public void setPingjiaozongfen(Integer pingjiaozongfen) {
		this.pingjiaozongfen = pingjiaozongfen;
	}
	
	/**
	 * 获取：评教总分
	 */
	public Integer getPingjiaozongfen() {
		return pingjiaozongfen;
	}
				
	
	/**
	 * 设置：评教时间
	 */
	 
	public void setPingjiaoshijian(Date pingjiaoshijian) {
		this.pingjiaoshijian = pingjiaoshijian;
	}
	
	/**
	 * 获取：评教时间
	 */
	public Date getPingjiaoshijian() {
		return pingjiaoshijian;
	}
			
}
