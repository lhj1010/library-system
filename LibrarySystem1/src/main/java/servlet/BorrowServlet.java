package servlet;

import dao.BookDao;
import dao.BorrowDao;
import entity.Borrow;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class BorrowServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        try {
            // 1️⃣ 借书
            if ("borrow".equals(action)) {
                int bookId = Integer.parseInt(request.getParameter("bookId"));
                int readerId = Integer.parseInt(request.getParameter("readerId"));

                // 库存校验
                if (BookDao.getCount(bookId) <= 0) {
                    request.setAttribute("msg", "库存不足，无法借书");
                    request.getRequestDispatcher("borrow.jsp")
                           .forward(request, response);
                    return;
                }

                BorrowDao.borrow(bookId, readerId);
                BookDao.decrease(bookId);
                response.sendRedirect("BorrowServlet?action=list");
                return;
            }

            // 2️⃣ 还书
            if ("return".equals(action)) {
                int borrowId = Integer.parseInt(request.getParameter("borrowId"));
                int bookId = Integer.parseInt(request.getParameter("bookId"));

                BorrowDao.returnBook(borrowId);
                BookDao.increase(bookId);
                response.sendRedirect("BorrowServlet?action=list");
                return;
            }

            // ✅ 3️⃣ 查询借阅记录（关键）
            if ("list".equals(action)) {
                List<Borrow> list = BorrowDao.findAll();
                request.setAttribute("list", list);
                request.getRequestDispatcher("borrow_list.jsp")
                       .forward(request, response);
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
