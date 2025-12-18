package cn.edu.pzhu.javaweb.listener;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

/**
 * Application Lifecycle Listener implementation class VisitorListener
 *
 */
@WebListener
public class VisitorListener implements HttpSessionListener {
    private int count=0;
    /**
     * Default constructor. 
     */
    public VisitorListener() {
        // TODO Auto-generated constructor stub
    }

	/**
     * @see HttpSessionListener#sessionCreated(HttpSessionEvent)
     */
    public void sessionCreated(HttpSessionEvent se)  { 
    	synchronized (VisitorListener.class) {
    		Object object = se.getSession().getServletContext().getAttribute("visitor");
			if (object==null) {
    			count=1;
    		}else {
    			count=(Integer)object+1;
    		}
    		se.getSession().getServletContext().setAttribute("visitor", count);
    	}
         
    }

	/**
     * @see HttpSessionListener#sessionDestroyed(HttpSessionEvent)
     */
    public void sessionDestroyed(HttpSessionEvent se)  { 
         // TODO Auto-generated method stub
    }
	
}