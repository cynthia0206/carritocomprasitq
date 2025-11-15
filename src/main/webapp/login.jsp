<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Iniciar Sesión</title>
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
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }
        
        .login-container {
            background-color: #ffffff;
            padding: 30px;
            border: 1px solid #ddd;
            width: 100%;
            max-width: 400px;
        }
        
        .login-title {
            text-align: center;
            color: #333;
            margin-bottom: 30px;
            font-size: 24px;
            font-weight: normal;
        }
        
        .form-group {
            margin-bottom: 20px;
        }
        
        .form-group label {
            display: block;
            margin-bottom: 8px;
            color: #333;
            font-weight: normal;
        }
        
        .form-group input {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            font-size: 14px;
            background-color: #ffffff;
        }
        
        .form-group input:focus {
            outline: none;
            border-color: #4a90e2;
        }
        
        .login-btn {
            width: 100%;
            padding: 12px;
            background-color: #4a90e2;
            color: white;
            border: none;
            font-size: 14px;
            font-weight: normal;
            cursor: pointer;
        }
        
        .back-link {
            text-align: center;
            margin-top: 20px;
        }
        
        .back-link a {
            color: #4a90e2;
            text-decoration: none;
            font-weight: normal;
        }
        
        .credentials-info {
            background-color: #f9f9f9;
            padding: 15px;
            margin-bottom: 20px;
            border: 1px solid #ddd;
            border-left: 3px solid #4a90e2;
        }
        
        .credentials-info p {
            margin: 5px 0;
            color: #333;
            font-size: 13px;
        }
        
        @media (max-width: 480px) {
            .login-container {
                margin: 10px;
                padding: 20px;
            }
            
            .login-title {
                font-size: 20px;
            }
        }
    </style>
</head>
<body>
    <div class="login-container">
        <h1 class="login-title">Iniciar Sesión</h1>
        
        <% if (request.getAttribute("error") != null) { %>
        <div style="background-color: #f9f9f9; padding: 15px; margin-bottom: 20px; border: 1px solid #e74c3c; border-left: 3px solid #e74c3c; color: #e74c3c;">
            <p><strong>Error:</strong> <%= request.getAttribute("error") %></p>
        </div>
        <% } %>
        
       
        <form method="post" action="<%= request.getContextPath() %>/Login">
            <div class="form-group">
                <label for="username">Usuario:</label>
                <input type="text" id="username" name="username" required>
            </div>
            
            <div class="form-group">
                <label for="password">Contraseña:</label>
                <input type="password" id="password" name="password" required>
            </div>
            
            <button type="submit" class="login-btn">Iniciar Sesión</button>
        </form>
        
        <div class="back-link">
            <a href="<%= request.getContextPath() %>/index.html">Volver al inicio</a>
        </div>
    </div>
</body>
</html>