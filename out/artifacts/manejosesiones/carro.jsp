<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.cynthia.aplicacionweb.manejosesiones.models.DetalleCarro" %>
<%@ page import="com.cynthia.aplicacionweb.manejosesiones.models.ItemCarro" %>
<%
    DetalleCarro detalleCarro = (DetalleCarro) request.getAttribute("carro");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>🛍️ Carrito de Compras</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Arial', sans-serif;
            background: linear-gradient(135deg, #ff6b6b, #4ecdc4, #45b7d1, #96ceb4);
            background-size: 400% 400%;
            animation: gradientShift 15s ease infinite;
            min-height: 100vh;
            padding: 2rem;
        }
        
        @keyframes gradientShift {
            0% { background-position: 0% 50%; }
            50% { background-position: 100% 50%; }
            100% { background-position: 0% 50%; }
        }
        
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background: rgba(255, 255, 255, 0.95);
            padding: 2rem;
            border-radius: 20px;
            box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1);
            backdrop-filter: blur(10px);
        }
        
        .title {
            text-align: center;
            color: #333;
            margin-bottom: 2rem;
            font-size: 2.5rem;
            font-weight: 700;
            background: linear-gradient(45deg, #ff6b6b, #4ecdc4);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
            background-clip: text;
        }
        
        .empty-cart {
            text-align: center;
            padding: 3rem;
            background: linear-gradient(45deg, rgba(255,107,107,0.1), rgba(78,205,196,0.1));
            border-radius: 15px;
            color: #666;
            font-size: 1.2rem;
            border: 2px dashed #ccc;
        }
        
        .cart-table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 2rem;
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
        }
        
        .cart-table th {
            background: linear-gradient(45deg, #667eea, #764ba2);
            color: white;
            padding: 1rem;
            text-align: center;
            font-weight: 600;
            text-transform: uppercase;
            letter-spacing: 1px;
        }
        
        .cart-table td {
            padding: 1rem;
            text-align: center;
            border-bottom: 1px solid #eee;
            vertical-align: middle;
        }
        
        .cart-table tr:nth-child(even) {
            background: linear-gradient(45deg, rgba(255,107,107,0.05), rgba(78,205,196,0.05));
        }
        
        .cart-table tr:nth-child(odd) {
            background: rgba(255, 255, 255, 0.8);
        }
        
        .cart-table tr:hover {
            background: linear-gradient(45deg, rgba(102,126,234,0.1), rgba(118,75,162,0.1));
            transform: scale(1.01);
            transition: all 0.3s ease;
        }
        
        .product-name {
            font-weight: bold;
            color: #333;
        }
        
        .price {
            color: #27ae60;
            font-weight: bold;
            font-size: 1.1rem;
        }
        
        .quantity {
            background: linear-gradient(45deg, #4ecdc4, #44a08d);
            color: white;
            padding: 0.5rem 1rem;
            border-radius: 20px;
            font-weight: bold;
        }
        
        .subtotal-row {
            background: linear-gradient(45deg, rgba(78,205,196,0.2), rgba(68,160,141,0.2)) !important;
            font-weight: bold;
            font-size: 1.1rem;
        }
        
        .iva-row {
            background: linear-gradient(45deg, rgba(255,107,107,0.2), rgba(255,142,83,0.2)) !important;
            font-weight: bold;
            color: #e74c3c;
        }
        
        .total-row {
            background: linear-gradient(45deg, #667eea, #764ba2) !important;
            color: white !important;
            font-weight: bold;
            font-size: 1.3rem;
        }
        
        .summary-section {
            background: rgba(255, 255, 255, 0.8);
            padding: 1.5rem;
            border-radius: 15px;
            margin-bottom: 2rem;
            border-left: 5px solid #4ecdc4;
        }
        
        .actions {
            display: flex;
            justify-content: center;
            gap: 1rem;
            flex-wrap: wrap;
            margin-top: 2rem;
        }
        
        .btn {
            padding: 1rem 2rem;
            border: none;
            border-radius: 25px;
            font-weight: 600;
            text-decoration: none;
            color: white;
            transition: all 0.3s ease;
            display: inline-flex;
            align-items: center;
            gap: 0.5rem;
            cursor: pointer;
            font-size: 1rem;
        }
        
        .btn-primary {
            background: linear-gradient(45deg, #4ecdc4, #44a08d);
        }
        
        .btn-secondary {
            background: linear-gradient(45deg, #667eea, #764ba2);
        }
        
        .btn-success {
            background: linear-gradient(45deg, #27ae60, #2ecc71);
        }
        
        .btn:hover {
            transform: translateY(-3px);
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.3);
        }
        
        @media (max-width: 768px) {
            .container {
                padding: 1rem;
                margin: 0.5rem;
            }
            
            .title {
                font-size: 2rem;
            }
            
            .cart-table {
                font-size: 0.8rem;
            }
            
            .cart-table th,
            .cart-table td {
                padding: 0.5rem;
            }
            
            .actions {
                flex-direction: column;
                align-items: center;
            }
            
            .btn {
                width: 100%;
                max-width: 300px;
                justify-content: center;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <h1 class="title">Mi Carrito de Compras</h1>
        
        <%
        if (detalleCarro == null || detalleCarro.getItem().isEmpty()) { %>
            <div class="empty-cart">
                <h2>Tu carrito está vacío</h2>
                <p>¡No hay productos en tu carrito de compras!</p>
            </div>
        <%} else { %>
            <table class="cart-table">
                <thead>
                    <tr>
                        <th>🆔 ID</th>
                        <th>📦 Producto</th>
                        <th>💰 Precio Unit.</th>
                        <th>📊 Cantidad</th>
                        <th>💵 Subtotal</th>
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
                    </tr>
                    <% } %>
                </tbody>
                <tfoot>
                    <tr class="subtotal-row">
                        <td colspan="4" style="text-align: right; font-weight: bold;">💼 Subtotal:</td>
                        <td class="price">$<%=String.format("%.2f", detalleCarro.getSubtotal())%></td>
                    </tr>
                    <tr class="iva-row">
                        <td colspan="4" style="text-align: right; font-weight: bold;">📊 IVA (15%):</td>
                        <td class="price">$<%=String.format("%.2f", detalleCarro.getIva())%></td>
                    </tr>
                    <tr class="total-row">
                        <td colspan="4" style="text-align: right; font-weight: bold; color: white;">🏆 TOTAL:</td>
                        <td style="color: white; font-weight: bold; font-size: 1.3rem;">$<%=String.format("%.2f", detalleCarro.getTotal())%></td>
                    </tr>
                </tfoot>
            </table>
            
            <div class="summary-section">
                <h3>📋 Resumen de Compra</h3>
                <p><strong>Productos:</strong> <%= detalleCarro.getItem().size() %> artículos diferentes</p>
                <p><strong>Subtotal:</strong> $<%=String.format("%.2f", detalleCarro.getSubtotal())%></p>
                <p><strong>IVA (15%):</strong> $<%=String.format("%.2f", detalleCarro.getIva())%></p>
                <p><strong>Total a Pagar:</strong> $<%=String.format("%.2f", detalleCarro.getTotal())%></p>
            </div>
        <% } %>
        
        <div class="actions">
            <a href="<%= request.getContextPath()%>/productos" class="btn btn-primary">
                🛒 Seguir Comprando
            </a>
            <a href="<%= request.getContextPath()%>/index.html" class="btn btn-secondary">
                🏠 Volver al Inicio
            </a>
            <% if (detalleCarro != null && !detalleCarro.getItem().isEmpty()) { %>
            <a href="<%= request.getContextPath()%>/generar-pdf" class="btn btn-success">
                📄 Generar Factura PDF
            </a>
            <% } %>
        </div>
    </div>
</body>
</html>