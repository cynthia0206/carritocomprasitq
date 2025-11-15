package com.cynthia.aplicacionweb.manejosesiones.controllers;

import com.cynthia.aplicacionweb.manejosesiones.models.Producto;
import com.cynthia.aplicacionweb.manejosesiones.services.LoginService;
import com.cynthia.aplicacionweb.manejosesiones.services.LoginServiceSessionImplement;
import com.cynthia.aplicacionweb.manejosesiones.services.ProductoService;
import com.cynthia.aplicacionweb.manejosesiones.services.ProductoServiceImplement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;
@WebServlet({"/productos.html", "/productos"})
public class ProductoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        ProductoService service = new ProductoServiceImplement();
        List<Producto> productos = service.listar();
        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> usernameOptional = auth.getUsername(req);
        resp.setContentType("text/html; charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset=\"UTF-8\">");
            out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
            out.println("<title>Listado de Productos</title>");
            out.println("<style>");
            out.println("* { margin: 0; padding: 0; box-sizing: border-box; }");
            out.println("body { font-family: Arial, sans-serif; background-color: #f5f5f5; color: #333; padding: 20px; }");
            out.println(".container { max-width: 1000px; margin: 0 auto; background-color: #ffffff; padding: 30px; border: 1px solid #ddd; }");
            out.println(".title { text-align: center; color: #333; margin-bottom: 30px; font-size: 24px; font-weight: normal; }");
            out.println(".welcome { background-color: #4a90e2; color: white; padding: 15px; margin-bottom: 20px; text-align: center; font-size: 14px; }");
            out.println(".not-logged { background-color: #e74c3c; color: white; padding: 15px; margin-bottom: 20px; text-align: center; }");
            out.println("table { width: 100%; border-collapse: collapse; margin-bottom: 20px; border: 1px solid #ddd; }");
            out.println("th { background-color: #4a90e2; color: white; padding: 12px; text-align: center; font-weight: normal; }");
            out.println("td { padding: 12px; text-align: center; border-bottom: 1px solid #ddd; }");
            out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
            out.println("tr:nth-child(odd) { background-color: #ffffff; }");
            out.println(".buy-btn { background-color: #28a745; color: white; padding: 8px 16px; border: none; cursor: pointer; text-decoration: none; font-weight: normal; display: inline-block; font-size: 12px; }");
            out.println(".price { font-weight: bold; color: #333; font-size: 14px; }");
            out.println(".login-notice { text-align: center; margin: 20px 0; padding: 15px; background-color: #f9f9f9; border: 1px solid #ddd; border-left: 3px solid #e74c3c; }");
            out.println(".nav-links { text-align: center; margin-top: 20px; }");
            out.println(".nav-links a { display: inline-block; margin: 0 10px; padding: 10px 20px; background-color: #666; color: white; text-decoration: none; font-weight: normal; }");
            out.println("@media (max-width: 768px) { .container { padding: 15px; margin: 10px; } table { font-size: 12px; } th, td { padding: 8px; } .title { font-size: 20px; } }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class=\"container\">");
            out.println("<h1 class=\"title\">Catálogo de Productos</h1>");
            
            if(usernameOptional.isPresent()) {
                out.println("<div class=\"welcome\">¡Hola " + usernameOptional.get() + "! Bienvenido a nuestra tienda</div>");
            } else {
                out.println("<div class=\"not-logged\">Inicia sesión para ver precios y comprar productos</div>");
            }

            out.println("<table>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Producto</th>");
            out.println("<th>Categoría</th>");
            if(usernameOptional.isPresent()) {
                out.println("<th>Precio</th>");
                out.println("<th>Acción</th>");
            }
            out.println("</tr>");
            productos.forEach(p-> {
                out.println("<tr>");
                out.println("<td>" + p.getIdProducto() + "</td>");
                out.println("<td><strong>" + p.getNombre() + "</strong></td>");
                out.println("<td>" + p.getCategoria() + "</td>");

                if(usernameOptional.isPresent()) {
                    out.println("<td class=\"price\">$" + String.format("%.2f", p.getPrecio()) + "</td>");
                    out.println("<td><a href=\""
                            + req.getContextPath()
                            + "/agregar-carro?id="
                            + p.getIdProducto()
                            + "\" class=\"buy-btn\">Agregar</a></td>");
                } else {
                    out.println("<td colspan=\"2\" class=\"login-notice\"><a href=\"" + req.getContextPath() + "/Login\">Inicia sesión</a> para ver precios y comprar</td>");
                }
                out.println("</tr>");
            });

            out.println("</table>");
            
            if(!usernameOptional.isPresent()) {
                out.println("<div class=\"login-notice\">");
                out.println("<p>Para acceder a todas las funcionalidades de la tienda, incluyendo precios y compras, por favor inicia sesión.</p>");
                out.println("</div>");
            }
            
            out.println("<div class=\"nav-links\">");
            out.println("<a href=\"" + req.getContextPath() + "/index.html\">Inicio</a>");
            if(usernameOptional.isPresent()) {
                out.println("<a href=\"" + req.getContextPath() + "/ver-carro\">Ver Carrito</a>");
                out.println("<a href=\"" + req.getContextPath() + "/logout\">Cerrar Sesión</a>");
            } else {
                out.println("<a href=\"" + req.getContextPath() + "/Login\">Iniciar Sesión</a>");
            }
            out.println("</div>");
            
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
    }
}