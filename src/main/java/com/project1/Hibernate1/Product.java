package com.project1.Hibernate1;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="product_tab")

public class Product {
	@Id
	@Column(name="p_id")
	private Integer pId;
	@Column(name="p_name")
	private String pName;
	@Column(name="p_description")
	private String pDescription;
	@Column(name="p_cost")
	private Float pCost;
	public Product() {
		super();
		
	}
	public Product(Integer pId, String pName, String pDescription, Float pCost) {
		super();
		this.pId = pId;
		this.pName = pName;
		this.pDescription = pDescription;
		this.pCost = pCost;
	}
	public Integer getpId() {
		return pId;
	}
	public void setpId(Integer pId) {
		this.pId = pId;
	}
	public String getpName() {
		return pName;
	}
	public void setpName(String pName) {
		this.pName = pName;
	}
	public String getpDescription() {
		return pDescription;
	}
	public void setpDescription(String pDescription) {
		this.pDescription = pDescription;
	}
	public Float getpCost() {
		return pCost;
	}
	public void setpCost(Float pCost) {
		this.pCost = pCost;
	}
	@Override
	public String toString() {
		return "Product [pId=" + pId + ", pName=" + pName + ", pDescription=" + pDescription + ", pCost=" + pCost + "]";
	}
	
}
