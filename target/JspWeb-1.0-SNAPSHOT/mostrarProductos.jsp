<%-- 
    Document   : mostrarUsuarios
    Created on : 10/11/2025, 6:04:18 p. m.
    Author     : kevin
--%>

<%@page import="java.util.List"%>
<%@page import="modelo.Productos"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Mostrar Producto</title>
    </head>
    <body>
        <h1>Tabla de Productos</h1>
        <a href="index.jsp">Regresar al Menu</a>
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
