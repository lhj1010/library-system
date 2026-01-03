package servlet;

import dao.BookDao;
import entity.Book;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class BookServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            // 添加图书
            if ("add".equals(action)) {
                Book b = new Book();
                b.setIsbn(request.getParameter("isbn"));
                b.setName(request.getParameter("name"));
                b.setAuthor(request.getParameter("author"));
                b.setPublisher(request.getParameter("publisher"));
                b.setLocation(request.getParameter("location"));
                b.setCount(Integer.parseInt(request.getParameter("count")));

                BookDao.add(b);
                response.sendRedirect("book_list.jsp");
            }

            // 删除图书
            if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                BookDao.deleteById(id);
                response.sendRedirect("book_list.jsp");
            }

            // ✅ 查询图书（你缺的就是这个）
            if ("search".equals(action)) {
                String name = request.getParameter("name");
                List<Book> list = BookDao.search(name);
                request.setAttribute("bookList", list);
                request.getRequestDispatcher("book_list.jsp")
                       .forward(request, response);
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
