package com.app.servlets;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionAttributeListener;
import jakarta.servlet.http.HttpSessionBindingEvent;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class SessionListener implements HttpSessionListener,HttpSessionAttributeListener
{
	public void sessioncreated(HttpSessionEvent hse)
	{
		System.out.println("session object is Initialized");
	}
	public void sessionDestroyed(HttpSessionEvent hse)
	{
		System.out.println("session object is Destroyed");
	}
	public void attributeAdded(HttpSessionBindingEvent ha)
	{
		System.out.println("Attribute added to the HttpSession object");
		System.out.println("Attribute Name : "+ha.getName());
	}
	public void attributeRemoved(HttpSessionBindingEvent ha)
	{
		System.out.println("Attribute removed to the HttpSession object");
	}
}
