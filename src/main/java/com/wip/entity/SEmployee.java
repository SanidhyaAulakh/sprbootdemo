package com.wip.entity;


import jakarta.persistence.*;

@Entity
public class SEmployee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eid;

    private String ename;

    public Long getEid() { return eid; }
    public void setEid(Long eid) { this.eid = eid; }

    public String getEname() { return ename; }
    public void setEname(String ename) { this.ename = ename; }
}