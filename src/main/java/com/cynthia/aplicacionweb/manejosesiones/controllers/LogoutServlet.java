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

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> username = auth.getUsername(req);
        
        resp.setContentType("text/html;charset=UTF-8");
        
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"es\">");
            out.println("<head>");
            out.println("<meta charset=\"UTF-8\">");
            out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
            out.println("<title>Sesión Cerrada</title>");
            out.println("<style>");
            out.println("* { margin: 0; padding: 0; box-sizing: border-box; }");
            out.println("body { font-family: 'Arial', sans-serif; background: linear-gradient(135deg, #ff6b6b, #4ecdc4, #45b7d1, #96ceb4); background-size: 400% 400%; animation: gradientShift 10s ease infinite; min-height: 100vh; display: flex; justify-content: center; align-items: center; }");
            out.println("@keyframes gradientShift { 0% { background-position: 0% 50%; } 50% { background-position: 100% 50%; } 100% { background-position: 0% 50%; } }");
            out.println(".logout-container { background: rgba(255, 255, 255, 0.95); padding: 3rem; border-radius: 20px; box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1); text-align: center; max-width: 500px; width: 90%; backdrop-filter: blur(10px); border: 1px solid rgba(255, 255, 255, 0.2); }");
            out.println(".logout-icon { font-size: 4rem; margin-bottom: 1rem; }");
            out.println(".logout-title { color: #333; margin-bottom: 1rem; font-size: 2rem; font-weight: 700; background: linear-gradient(45deg, #ff6b6b, #4ecdc4); -webkit-background-clip: text; -webkit-text-fill-color: transparent; background-clip: text; }");
            out.println(".logout-message { color: #666; margin-bottom: 2rem; font-size: 1.1rem; line-height: 1.6; }");
            out.println(".actions { display: flex; gap: 1rem; justify-content: center; flex-wrap: wrap; }");
            out.println(".btn { padding: 1rem 2rem; border: none; border-radius: 25px; font-weight: 600; text-decoration: none; color: white; transition: all 0.3s ease; display: inline-flex; align-items: center; gap: 0.5rem; cursor: pointer; font-size: 1rem; }");
            out.println(".btn-primary { background: linear-gradient(45deg, #4ecdc4, #44a08d); }");
            out.println(".btn-secondary { background: linear-gradient(45deg, #667eea, #764ba2); }");
            out.println(".btn:hover { transform: translateY(-3px); box-shadow: 0 10px 25px rgba(0, 0, 0, 0.3); }");
            out.println("@media (max-width: 480px) { .logout-container { padding: 2rem; margin: 1rem; } .logout-title { font-size: 1.5rem; } .actions { flex-direction: column; } .btn { width: 100%; justify-content: center; } }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class=\"logout-container\">");
            out.println("<div class=\"logout-icon\">👋</div>");
            
            if (username.isPresent()) {
                out.println("<h1 class=\"logout-title\">¡Hasta luego, " + username.get() + "!</h1>");
                out.println("<p class=\"logout-message\">Tu sesión ha sido cerrada correctamente. Gracias por usar nuestra tienda online.</p>");
                
                // Invalidar la sesión después de mostrar el mensaje
                HttpSession session = req.getSession();
                session.invalidate();
            } else {
                out.println("<h1 class=\"logout-title\">Sesión Cerrada</h1>");
                out.println("<p class=\"logout-message\">No había ninguna sesión activa.</p>");
            }
            
            out.println("<div class=\"actions\">");
            out.println("<a href=\"" + req.getContextPath() + "/Login\" class=\"btn btn-primary\">🔐 Iniciar Sesión</a>");
            out.println("<a href=\"" + req.getContextPath() + "/index.html\" class=\"btn btn-secondary\">🏠 Ir al Inicio</a>");
            out.println("</div>");
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}
