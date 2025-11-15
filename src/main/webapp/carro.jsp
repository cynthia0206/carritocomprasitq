<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.cynthia.aplicacionweb.manejosesiones.models.DetalleCarro" %>
<%@ page import="com.cynthia.aplicacionweb.manejosesiones.models.ItemCarro" %>
<%
    DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Carrito de Compras</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
            color: #333;
            padding: 20px;
        }
        
        .container {
            max-width: 1000px;
            margin: 0 auto;
            background-color: #ffffff;
            padding: 30px;
            border: 1px solid #ddd;
        }
        
        .title {
            text-align: center;
            color: #333;
            margin-bottom: 30px;
            font-size: 24px;
            font-weight: normal;
        }
        
        .empty-cart {
            text-align: center;
            padding: 40px;
            background-color: #f9f9f9;
            color: #666;
            border: 1px solid #ddd;
        }
        
        .cart-table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 20px;
            border: 1px solid #ddd;
        }
        
        .cart-table th {
            background-color: #4a90e2;
            color: white;
            padding: 12px;
            text-align: center;
            font-weight: normal;
        }
        
        .cart-table td {
            padding: 12px;
            text-align: center;
            border-bottom: 1px solid #ddd;
        }
        
        .cart-table tr:nth-child(even) {
            background-color: #f9f9f9;
        }
        
        .product-name {
            font-weight: bold;
            color: #333;
        }
        
        .price {
            color: #333;
            font-weight: bold;
        }
        
        .quantity {
            background-color: #4a90e2;
            color: white;
            padding: 4px 8px;
            display: inline-block;
        }
        
        .subtotal-row, .iva-row {
            background-color: #f0f0f0;
            font-weight: bold;
        }
        
        .total-row {
            background-color: #e74c3c;
            color: white;
            font-weight: bold;
        }
        
        .summary-section {
            background-color: #f9f9f9;
            padding: 20px;
            margin-bottom: 20px;
            border: 1px solid #ddd;
        }
        
        .actions {
            display: flex;
            justify-content: center;
            gap: 15px;
            flex-wrap: wrap;
            margin-top: 20px;
        }
        
        .btn {
            padding: 10px 20px;
            border: none;
            text-decoration: none;
            color: white;
            cursor: pointer;
            font-size: 14px;
            display: inline-block;
        }
        
        .btn-primary {
            background-color: #4a90e2;
        }
        
        .btn-secondary {
            background-color: #666;
        }
        
        .btn-success {
            background-color: #28a745;
        }
        
        .btn-danger {
            background-color: #e74c3c;
        }
        
        .action-buttons {
            display: flex;
            justify-content: center;
            gap: 10px;
        }
        
        .btn-add, .btn-remove {
            padding: 5px 10px;
            text-decoration: none;
            color: white;
            font-weight: bold;
            display: inline-block;
            font-size: 12px;
        }
        
        .btn-add {
            background-color: #28a745;
        }
        
        .btn-remove {
            background-color: #e74c3c;
        }
        
        @media (max-width: 768px) {
            .container {
                padding: 15px;
            }
            
            .cart-table {
                font-size: 12px;
            }
            
            .cart-table th,
            .cart-table td {
                padding: 8px;
            }
            
            .actions {
                flex-direction: column;
                align-items: center;
            }
            
            .btn {
                width: 100%;
                max-width: 250px;
                text-align: center;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <h1 class="title">Carrito de Compras</h1>
        
        <% 
        // Mostrar mensajes de éxito o error
        String mensaje = (String) session.getAttribute("mensaje");
        String error = (String) session.getAttribute("error");
        if (mensaje != null) { 
            session.removeAttribute("mensaje"); %>
            <div style="background: linear-gradient(45deg, rgba(39, 174, 96, 0.1), rgba(46, 204, 113, 0.1)); 
                        padding: 1rem; border-radius: 10px; margin-bottom: 1.5rem; 
                        border-left: 4px solid #27ae60; color: #27ae60;">
                <%= mensaje %>
            </div>
        <% } 
        if (error != null) { 
            session.removeAttribute("error"); %>
            <div style="background: rgba(231, 76, 60, 0.1); padding: 1rem; border-radius: 10px; 
                        margin-bottom: 1.5rem; border-left: 4px solid #e74c3c; color: #c0392b;">
                <%= error %>
            </div>
        <% } %>
        
        <%
        if (detalleCarro == null || detalleCarro.getItem().isEmpty()) { %>
            <div class="empty-cart">
                <h2>Tu carrito está vacío</h2>
                <p>No hay productos en tu carrito de compras</p>
                <p>Explora nuestro catálogo y encuentra productos</p>
                <div style="margin-top: 20px;">
                    <a href="<%= request.getContextPath()%>/productos" class="btn btn-primary">
                        Explorar Productos
                    </a>
                </div>
            </div>
        <%} else { %>
            <table class="cart-table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Producto</th>
                        <th>Precio Unit.</th>
                        <th>Cantidad</th>
                        <th>Subtotal</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                    for (ItemCarro item: detalleCarro.getItem()) { %>
                    <tr>
                        <td><%= item.getProducto().getIdProducto()%></td>
                        <td class="product-name"><%=item.getProducto().getNombre()%></td>
                        <td class="price">$<%=String.format("%.2f", item.getProducto().getPrecio())%></td>
                        <td><span class="quantity"><%= item.getCantidad()%></span></td>
                        <td class="price">$<%=String.format("%.2f", item.getSubtotal())%></td>
                        <td>
                            <div class="action-buttons">
                                <a href="<%=request.getContextPath()%>/agregar-carro?id=<%=item.getProducto().getIdProducto()%>" 
                                   class="btn-add">+</a>
                                <a href="<%=request.getContextPath()%>/remover-carro?id=<%=item.getProducto().getIdProducto()%>" 
                                   class="btn-remove">-</a>
                            </div>
                        </td>
                    </tr>
                    <% } %>
                </tbody>
                <tfoot>
                    <tr class="subtotal-row">
                        <td colspan="5" style="text-align: right; font-weight: bold;">Subtotal:</td>
                        <td class="price">$<%=String.format("%.2f", detalleCarro.getSubtotal())%></td>
                    </tr>
                    <tr class="iva-row">
                        <td colspan="5" style="text-align: right; font-weight: bold;">IVA (15%):</td>
                        <td class="price">$<%=String.format("%.2f", detalleCarro.getIva())%></td>
                    </tr>
                    <tr class="total-row">
                        <td colspan="5" style="text-align: right; font-weight: bold; color: white;">TOTAL:</td>
                        <td style="color: white; font-weight: bold; font-size: 1.3rem;">$<%=String.format("%.2f", detalleCarro.getTotal())%></td>
                    </tr>
                </tfoot>
            </table>
            
            <div class="summary-section">
                <h3>Resumen de Compra</h3>
                <p><strong>Productos:</strong> <%= detalleCarro.getItem().size() %> artículos diferentes</p>
                <p><strong>Subtotal:</strong> $<%=String.format("%.2f", detalleCarro.getSubtotal())%></p>
                <p><strong>IVA (15%):</strong> $<%=String.format("%.2f", detalleCarro.getIva())%></p>
                <p><strong>Total a Pagar:</strong> $<%=String.format("%.2f", detalleCarro.getTotal())%></p>
            </div>
        <% } %>
        
        <div class="actions">
            <a href="<%= request.getContextPath()%>/productos" class="btn btn-primary">
                Seguir Comprando
            </a>
            <a href="<%= request.getContextPath()%>/index.html" class="btn btn-secondary">
                Volver al Inicio
            </a>
            <% if (detalleCarro != null && !detalleCarro.getItem().isEmpty()) { %>
            <a href="<%= request.getContextPath()%>/generar-pdf" class="btn btn-success">
                Generar Factura PDF
            </a>
            <% } %>
        </div>
    </div>
</body>
</html>