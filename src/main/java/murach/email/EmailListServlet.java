package murach.email;

import java.io.IOException;
import jakarta.mail.MessagingException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import murach.business.User;
import murach.data.UserDB;
import murach.util.MailUtil;

@WebServlet("/emailList")
public class EmailListServlet extends HttpServlet {

    private static final int MAX_EMAIL_LENGTH = 254;
    private static final int MAX_NAME_LENGTH = 100;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String url = "/index.jsp";
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        if (action.equals("join")) {
            url = "/index.jsp";
        } else if (action.equals("add")) {
            String firstName = trim(request.getParameter("firstName"));
            String lastName = trim(request.getParameter("lastName"));
            String email = trim(request.getParameter("email"));

            User user = new User(firstName, lastName, email);

            String message;
            if (!isValidInput(firstName, lastName, email)) {
                message = "Enter a first name and last name (up to 100 characters each) "
                        + "and a valid email address (up to 254 characters).";
                url = "/index.jsp";
            } else if (UserDB.emailExists(email)) {
                message = "This email address already exists. Please enter another email address.";
                url = "/index.jsp";
            } else if (UserDB.getLastError() != null) {
                message = "Database error: " + UserDB.getLastError();
                url = "/index.jsp";
            } else {
                int rows = UserDB.insert(user);
                if (rows == 0 || UserDB.getLastError() != null) {
                    message = "Database error: "
                            + (UserDB.getLastError() != null ? UserDB.getLastError() : "Could not save user.");
                    url = "/index.jsp";
                } else {
                    String from = "your-email@gmail.com"; // Đổi thành email gửi đi của bạn
                    String subject = "Welcome to our email list";
                    String body = "Chào " + firstName + " " + lastName + ",\n\n"
                            + "Cảm ơn bạn đã đăng ký nhận bản tin từ hệ thống của chúng tôi.";

                    try {
                        MailUtil.sendMail(email, from, subject, body, false);
                        message = "";
                    } catch (MessagingException e) {
                        message = "Đã lưu thông tin nhưng không thể gửi email xác nhận: " + e.getMessage();
                        getServletContext().log("Unable to send email to " + email, e);
                    }
                    url = "/thanks.jsp";
                }
            }

            request.setAttribute("user", user);
            request.setAttribute("message", message);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }

    private static boolean isValidInput(String firstName, String lastName, String email) {
        return !firstName.isEmpty() && firstName.length() <= MAX_NAME_LENGTH
                && !lastName.isEmpty() && lastName.length() <= MAX_NAME_LENGTH
                && email.length() <= MAX_EMAIL_LENGTH
                && email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    }
}