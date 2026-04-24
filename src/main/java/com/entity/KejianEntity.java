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
 * 课件
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2030-05-06 21:12:51
 */
@TableName("kejian")
public class KejianEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public KejianEntity() {
		
	}
	
	public KejianEntity(T t) {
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
	 * 教师工号
	 */
					
	private String jiaoshigonghao;
	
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
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date shangchuanriqi;
	
	/**
	 * 课件封面
	 */
					
	private String kejianfengmian;
	
	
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
