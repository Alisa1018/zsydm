package cn.bmxt.listener;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;


@WebListener
public class CountListener implements HttpSessionListener {

    public void sessionCreated(HttpSessionEvent se) {
        ServletContext context = se.getSession().getServletContext();
        if (context.getAttribute("onlineCount") == null) {
            Integer onlineCount = new Integer(1);
            context.setAttribute("onlineCount", onlineCount);
        } else {
            Integer onlineCount = (Integer) context.getAttribute("onlineCount");
            context.setAttribute("onlineCount", onlineCount + 1);
        }
    }

    public void sessionDestroyed(HttpSessionEvent se) {
        ServletContext context = se.getSession().getServletContext();
        Integer onlineCount = (Integer) context.getAttribute("onlineCount");
        context.setAttribute("onlineCount", onlineCount - 1);
    }
}
