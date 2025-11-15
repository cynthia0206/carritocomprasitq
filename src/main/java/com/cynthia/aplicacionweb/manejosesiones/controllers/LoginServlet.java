package com.cynthia.aplicacionweb.manejosesiones.controllers;

import com.cynthia.aplicacionweb.manejosesiones.services.LoginService;
import com.cynthia.aplicacionweb.manejosesiones.services.LoginServiceSessionImplement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;


@WebServlet({"/Login", "/Login.html"})
public class LoginServlet extends HttpServlet {
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> usernameOptional = auth.getUsername(request);

        if (usernameOptional.isPresent()) {
            response.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = response.getWriter()) {

                out.println("<!DOCTYPE html>");
                out.println("<html lang=\"es\">");
                out.println("<head>");
                out.println("<meta charset=\"UTF-8\">");
                out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
                out.println("<title>Bienvenido " + usernameOptional.get() + "</title>");
                out.println("<style>");
                out.println("* { margin: 0; padding: 0; box-sizing: border-box; }");
                out.println("body { font-family: 'Arial', sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; display: flex; justify-content: center; align-items: center; }");
                out.println(".welcome-container { background: rgba(255, 255, 255, 0.95); padding: 3rem; border-radius: 20px; box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1); text-align: center; max-width: 600px; width: 90%; backdrop-filter: blur(10px); }");
                out.println(".welcome-icon { font-size: 4rem; margin-bottom: 1rem; }");
                out.println(".welcome-title { color: #333; margin-bottom: 1rem; font-size: 2.5rem; font-weight: 700; background: linear-gradient(45deg, #ff6b6b, #4ecdc4); -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text; }");
                out.println(".welcome-message { color: #666; margin-bottom: 2rem; font-size: 1.2rem; line-height: 1.6; }");
                out.println(".features { background: rgba(78, 205, 196, 0.1); padding: 1.5rem; border-radius: 15px; margin-bottom: 2rem; }");
                out.println(".features h3 { color: #333; margin-bottom: 1rem; }");
                out.println(".features ul { list-style: none; }");
                out.println(".features li { margin: 0.5rem 0; color: #555; }");
                out.println(".actions { display: flex; gap: 1rem; justify-content: center; flex-wrap: wrap; }");
                out.println(".btn { padding: 1rem 2rem; border: none; border-radius: 25px; font-weight: 600; text-decoration: none; color: white; transition: all 0.3s ease; display: inline-flex; align-items: center; gap: 0.5rem; cursor: pointer; font-size: 1rem; }");
                out.println(".btn-primary { background: linear-gradient(45deg, #4ecdc4, #44a08d); }");
                out.println(".btn-secondary { background: linear-gradient(45deg, #667eea, #764ba2); }");
                out.println(".btn-danger { background: linear-gradient(45deg, #ff6b6b, #ff8e53); }");
                out.println(".btn:hover { transform: translateY(-3px); box-shadow: 0 10px 25px rgba(0, 0, 0, 0.3); }");
                out.println("@media (max-width: 768px) { .welcome-container { padding: 2rem; margin: 1rem; } .welcome-title { font-size: 2rem; } .actions { flex-direction: column; } .btn { width: 100%; justify-content: center; } }");
                out.println("</style>");
                out.println("</head>");
                out.println("<body>");
                out.println("<div class=\"welcome-container\">");
                out.println("<div class=\"welcome-icon\">🎉</div>");
                out.println("<h1 class=\"welcome-title\">¡Bienvenido, " + usernameOptional.get() + "!</h1>");
                
                out.println("<div class=\"features\">");
                out.println("<h3>¿Qué puedes hacer ahora?</h3>");
                out.println("<ul>");
                out.println("<li>Ver el catálogo completo con precios</li>");
                out.println("<li>Agregar productos a tu carrito</li>");
                out.println("<li>Calcular totales con IVA incluido</li>");
                out.println("<li>Generar facturas en PDF</li>");
                out.println("</ul>");
                out.println("</div>");
                
                out.println("<div class=\"actions\">");
                out.println("<a href=\"" + request.getContextPath() + "/productos\" class=\"btn btn-primary\">🛒 Ver Productos</a>");
                out.println("<a href=\"" + request.getContextPath() + "/ver-carro\" class=\"btn btn-secondary\">🛍️ Mi Carrito</a>");
                out.println("<a href=\"" + request.getContextPath() + "/index.html\" class=\"btn btn-secondary\">🏠 Inicio</a>");
                out.println("<a href=\"" + request.getContextPath() + "/logout\" class=\"btn btn-danger\">🚪 Cerrar Sesión</a>");
                out.println("</div>");
                out.println("</div>");
                out.println("</body>");
                out.println("</html>");
            }
        } else {
            // Si no está logeado, reenvía al JSP del login
            getServletContext().getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("username", username);
            // Redirige al mismo servlet que maneja la vista de usuario logeado
            response.sendRedirect(request.getContextPath() + "/Login.html");
        } else {
            // Redirigir al login con mensaje de error
            request.setAttribute("error", "Usuario o contraseña incorrectos. Por favor, inténtalo de nuevo.");
            getServletContext().getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}

