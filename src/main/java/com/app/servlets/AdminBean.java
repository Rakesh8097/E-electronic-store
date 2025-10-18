package com.app.servlets;

import java.io.Serializable;

public class AdminBean implements Serializable
{
	String a_name;
	String a_pwd;
	String a_fname;
	String a_lname;
	String a_addr;
	String a_mail;
	String a_phone;
	
	public String getA_name() {
		return a_name;
	}
	public void setA_name(String a_name) {
		this.a_name = a_name;
	}
	public String getA_pwd() {
		return a_pwd;
	}
	public void setA_pwd(String a_pwd) {
		this.a_pwd = a_pwd;
	}
	public String getA_fname() {
		return a_fname;
	}
	public void setA_fname(String a_fname) {
		this.a_fname = a_fname;
	}
	public String getA_lname() {
		return a_lname;
	}
	public void setA_lname(String a_lname) {
		this.a_lname = a_lname;
	}
	public String getA_addr() {
		return a_addr;
	}
	public void setA_addr(String a_addr) {
		this.a_addr = a_addr;
	}
	public String getA_mail() {
		return a_mail;
	}
	public void setA_mail(String a_mail) {
		this.a_mail = a_mail;
	}
	public String getA_phone() {
		return a_phone;
	}
	public void setA_phone(String a_phone) {
		this.a_phone = a_phone;
	}
	
	public AdminBean() {}
}
