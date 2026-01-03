package servlet;

import dao.ReaderDao;
import entity.Reader;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class ReaderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        try {
            // 1️⃣ 添加用户
            if ("add".equals(action)) {
                String username = request.getParameter("username");

                Reader r = new Reader();
                r.setUsername(username);

                ReaderDao.add(r);

                response.sendRedirect("ReaderServlet?action=list");
                return;
            }

            // 2️⃣ 查询所有用户
            if ("list".equals(action)) {
                List<Reader> list = ReaderDao.findAll();
                request.setAttribute("list", list);
                request.getRequestDispatcher("reader_list.jsp")
                       .forward(request, response);
                return;
            }

            // 3️⃣ 🔥 按用户名查询用户
            if ("search".equals(action)) {
                String username = request.getParameter("username");

                List<Reader> list = ReaderDao.search(username);
                request.setAttribute("list", list);

                request.getRequestDispatcher("reader_list.jsp")
                       .forward(request, response);
                return;
            }
            
         // ✅ 删除用户
            if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                ReaderDao.deleteById(id);
                response.sendRedirect("ReaderServlet?action=list");
                return;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
