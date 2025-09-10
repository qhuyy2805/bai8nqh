package murach.email;

import java.io.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import murach.business.User;
import murach.data.UserBD;

@WebServlet(name = "EmailListServlet", urlPatterns = {"/emailList"})
public class EmailListServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String url = "/index.html";
        String action = request.getParameter("action");
        if (action == null) action = "join";

        if (action.equals("join")) {
            url = "/index.html";
        } else if (action.equals("add")) {
            // Lấy dữ liệu từ form
            String firstName = request.getParameter("firstName");
            String lastName  = request.getParameter("lastName");
            String email     = request.getParameter("email");

            User user = new User(firstName, lastName, email);
            UserBD.insert(user);

            // Lưu user hiện tại vào request
            request.setAttribute("user", user);

            // Lưu ngày hiện tại vào request
            Date currentDate = new Date();
            request.setAttribute("currentDate", currentDate);

            // Lấy danh sách user từ session, nếu chưa có thì tạo mới
            HttpSession session = request.getSession();
            List<User> users = (List<User>) session.getAttribute("users");
            if (users == null) {
                users = new ArrayList<>();
            }
            users.add(user);
            session.setAttribute("users", users);

            url = "/thanks.jsp";
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
