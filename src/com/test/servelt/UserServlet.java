package com.test.servelt;


import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/*
servlet开发流程
1.创建javaweb项目，并且将tomcat添加为当前项目依赖
2.重写service方法service(HttpServletRequest request, HttpServletResponse response)
3.在service中定义业务逻辑代码
4.在web.xml中配置配置servlet请求的路径
 */

public class UserServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        super.service(request,response);
//        1.从request请求体中获取请求的任何数据
        String userName = request.getParameter("userName");
//        2.处理业务逻辑的代码
        String info = "yes";
        String nameKey = "tom";
        if(nameKey.equals(userName)){
            info = "no";
        }
//        3.将响应的数据放到response响应体中
        PrintWriter writer = response.getWriter();
        writer.write(info);
    }
}
