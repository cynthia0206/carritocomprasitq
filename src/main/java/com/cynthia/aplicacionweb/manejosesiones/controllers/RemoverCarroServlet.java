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

@WebServlet("/remover-carro")
public class RemoverCarroServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        HttpSession session = req.getSession();
        DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro");
        
        if (detalleCarro != null) {
            ProductoService service = new ProductoServiceImplement();
            Optional<Producto> producto = service.PorId(id);
            
            if (producto.isPresent()) {
                ItemCarro item = new ItemCarro(1, producto.get());
                detalleCarro.removeItemCarro(item);
                session.setAttribute("mensaje", "✅ Producto removido del carrito: " + producto.get().getNombre());
            } else {
                session.setAttribute("error", "❌ Error: Producto no encontrado");
            }
        } else {
            session.setAttribute("error", "❌ Error: Carrito vacío");
        }
        
        resp.sendRedirect(req.getContextPath() + "/ver-carro");
    }
}