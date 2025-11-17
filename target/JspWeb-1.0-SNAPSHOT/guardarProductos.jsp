<%-- 
    Document   : guardarUsuarios
    Created on : 10/11/2025, 6:18:20 p. m.
    Author     : kevin
--%>

<%@page import="java.util.List"%>
<%@page import="modelo.Productos"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Guardar Producto</h1>
        <a href="index.jsp">Regresar al Menu</a>
        <form action="servletProductos" method="POST">
            <p><label>Id Producto:</label><input type="text" name="Idproducto">
            <p><label>Modelo:</label><input type="text" name="Modelo">
            <p><label>Marca:</label><input type="text" name="Marca">
            <p><label>Serie:</label><input type="text" name="Serie">
            <p><label>Precio:</label><input type="number" name="Precio">
                <button type="submit" name="action" value="guardar">Guardar </button>
        </form>
        <h3>Lista Productos</h3>
                <table border ="1">
            <tr>
                <th>Id</th>
                <th>Modelo</th>
                <th>Marca</th>
                <th>Serie</th>
                <th>Precio</th>
            </tr>
            <%
                List<Productos> productos = (List<Productos>) request.getAttribute("listaproductos");
                for(Productos producto: productos){
                
                
            %>
            <<tr>
                <td><%= producto.getIdproducto() %></td>
                <td><%= producto.getMarca() %></td>
                <td><%= producto.getModelo() %></td>
                <td><%= producto.getSerie() %></td>
                <td><%= producto.getPrecio() %></td>
            </tr>
            <%
                }
               %>
        </table> 
    </body>
</html>
