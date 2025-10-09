package com.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@Table(name = "DATA_JPA_ACTOR")
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class Actor {
	@Id
	@Column(name = "ACTOR_ID")
	@GeneratedValue(strategy = GenerationType.AUTO)
	
	private Integer aid;
	@Column(name = "ACTOR_NAME", length = 20)
	
	private String aname;
	@NonNull
	@Column(name = "ACTOR_CATEGORY", length = 20)
	private String category;
	@Column(name = "ACTOR_MOBILENO")
	@NonNull
	private Long mobileNo;

//    public Actor() {
//    }

//    public Actor(Integer aid, String aname, String category, Long mobileNo) {
//        this.aid = aid;
//        this.aname = aname;
//        this.category = category;
//        this.mobileNo = mobileNo;
//    }

//    public Integer getAid() {
//        return aid;
//    }
//
//    public void setAid(Integer aid) {
//        this.aid = aid;
//    }
//
//    public String getAname() {
//        return aname;
//    }
//
//    public void setAname(String aname) {
//        this.aname = aname;
//    }
//
//    public String getCategory() {
//        return category;
//    }
//
//    public void setCategory(String category) {
//        this.category = category;
//    }
//
//    public Long getMobileNo() {
//        return mobileNo;
//    }
//
//    public void setMobileNo(Long mobileNo) {
//        this.mobileNo = mobileNo;
//    }
}
