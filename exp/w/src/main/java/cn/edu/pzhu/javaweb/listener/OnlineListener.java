package cn.edu.pzhu.javaweb.listener;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionBindingEvent;

/**
 * Application Lifecycle Listener implementation class OnlineListener
 *
 */
@WebListener
public class OnlineListener implements HttpSessionAttributeListener {
    
	private int online=0;
    /**
     * Default constructor. 
     */
    public OnlineListener() {
        // TODO Auto-generated constructor stub
    }

	/**
     * @see HttpSessionAttributeListener#attributeAdded(HttpSessionBindingEvent)
     */
    public void attributeAdded(HttpSessionBindingEvent se)  { 
         // TODO Auto-generated method stub
    	if(se.getName().equals("username")) {
    		synchronized (OnlineListener.class) {
				Object object=se.getSession().getServletContext().getAttribute("online");
				if(object==null) {
					online=1;
				}else {
					online=(Integer)object+1;
				}
				System.out.println("用户"+se.getValue()+"登陆了系统，当前在线人数是"+online);
				se.getSession().getServletContext().setAttribute("online", online);
				}
    	}
    }

	/**
     * @see HttpSessionAttributeListener#attributeRemoved(HttpSessionBindingEvent)
     */
    public void attributeRemoved(HttpSessionBindingEvent se)  { 
         // TODO Auto-generated method stub
    	if(se.getName().equals("username")) {
    		synchronized (OnlineListener.class) {
				Object object=se.getSession().getServletContext().getAttribute("online");
				if(object==null) {
					online=1;
				}else {
					online=(Integer)object-1;
				}
				se.getSession().getServletContext().setAttribute("online", online);
				}
    	}
    }

	/**
     * @see HttpSessionAttributeListener#attributeReplaced(HttpSessionBindingEvent)
     */
    public void attributeReplaced(HttpSessionBindingEvent se)  { 
         // TODO Auto-generated method stub
    }
	
}
