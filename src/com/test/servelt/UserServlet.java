package com.test.servelt;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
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


1.servlet-api引入问题
导入问E编码的时候需要，运行的时候，在服务器的环境中，由服务软件(Tomcat)提供servlet-api因此，我们的JAVAWEB项目中，在打包/构建的时候，是无需携带servlet-api的jar包
 */
@WebServlet("/userName")//注解可避免配置web.xml文件，解决请求路径，web.xml与注解配置任选其一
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
//        且应该设计Content-type响应头
        response.setContentType("text/html");
        PrintWriter writer = response.getWriter();
        writer.write(info);
    }
}
