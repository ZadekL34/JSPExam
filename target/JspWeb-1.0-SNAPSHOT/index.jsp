<%-- 
    Document   : index
    Created on : 10/11/2025, 5:47:39 p. m.
    Author     : kevin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Index</title>
        <style>
            .button-container{
                text-align: center;
            }
            .button-container button{
                margin: 5px;
            }
        </style>
    </head>
    <body>
        <h1>MENU PRINCIPAL</h1>
        <div class="button-container">
            <form action="servletProductos" method="GET">

        <button type="submit" name="action" value="mostrar">Mostrar Usuarios</button>
        <button type="submit" name="action" value="guardar">Guardar Usuarios</button>
        <button type="submit" name="action" value="modificar">Modificar Usuario</button>
        <button type="submit" name="action" value="eliminar">Eliminar Usuario</button>

    </form>
            
        </div>
    </body>
</html>
