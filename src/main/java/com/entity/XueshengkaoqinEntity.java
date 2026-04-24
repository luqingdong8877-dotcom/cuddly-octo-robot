package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 学生考勤
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2030-05-06 21:12:50
 */
@TableName("xueshengkaoqin")
public class XueshengkaoqinEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public XueshengkaoqinEntity() {
		
	}
	
	public XueshengkaoqinEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
    @TableId(type = IdType.AUTO)
    private Long id;
	/**
	 * 学生姓名
	 */
					
	private String xueshengxingming;
	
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
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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
