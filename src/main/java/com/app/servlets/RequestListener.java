package com.app.servlets;

import jakarta.servlet.ServletRequestAttributeEvent;
import jakarta.servlet.ServletRequestAttributeListener;
import jakarta.servlet.ServletRequestEvent;
import jakarta.servlet.ServletRequestListener;
import jakarta.servlet.annotation.WebListener;

//@WebListener
public class RequestListener implements ServletRequestListener,ServletRequestAttributeListener
{
	@Override
	public void requestInitialized(ServletRequestEvent sre)
	{
		System.out.println("Request object is Initialized");
	}
	public void requestDestroyed(ServletRequestEvent sre)
	{
		System.out.println("Request object is Destroyed");
	}
	public void attributeAdded(ServletRequestAttributeEvent se)
	{
		System.out.println("Attribute added to the ServletRequest object");
		System.out.println("Attribute Name : "+se.getName());
	}
	public void attributeRemoved(ServletRequestAttributeEvent se)
	{
		System.out.println("Attribute removed to the ServletRequest object");
	}
}
