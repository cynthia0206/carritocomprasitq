package com.cynthia.aplicacionweb.manejosesiones.controllers;

import com.cynthia.aplicacionweb.manejosesiones.models.DetalleCarro;
import com.cynthia.aplicacionweb.manejosesiones.models.ItemCarro;
import com.cynthia.aplicacionweb.manejosesiones.models.Producto;
import com.cynthia.aplicacionweb.manejosesiones.services.ProductoService;
import com.cynthia.aplicacionweb.manejosesiones.services.ProductoServiceImplement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Optional;

@WebServlet("/agregar-carro")
public class AgregarCarroServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Verificar que el usuario esté logueado
        HttpSession session = req.getSession();
        if (session.getAttribute("username") == null) {
            session.setAttribute("error", "Debes iniciar sesión para agregar productos al carrito");
            resp.sendRedirect(req.getContextPath() + "/Login");
            return;
        }
        int id = Integer.parseInt(req.getParameter("id"));
        ProductoService service = new ProductoServiceImplement();
        Optional<Producto> producto = service.PorId(id);
        if (producto.isPresent()) {
            ItemCarro item = new ItemCarro(1, producto.get());
            DetalleCarro detalleCarro;
            if (session.getAttribute("carro") == null) {
                detalleCarro = new DetalleCarro();
                session.setAttribute("carro", detalleCarro);
            } else {
                detalleCarro = (DetalleCarro) session.getAttribute("carro");
            }
            detalleCarro.addItemCarro(item);
            
            // Agregar mensaje de éxito
            session.setAttribute("mensaje", "✅ Producto agregado al carrito: " + producto.get().getNombre());
        } else {
            // Agregar mensaje de error
            session.setAttribute("error", "Error: Producto no encontrado");
        }
        resp.sendRedirect(req.getContextPath() + "/ver-carro");
    }
}