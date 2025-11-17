<%-- 
    Document   : eliminarUsuario
    Created on : 10/11/2025, 6:44:14 p. m.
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
        <h1>Eliminar Usuario</h1>
        <a href="index.jsp">Regresar al Menu</a>
        <form action="servletProductos" method = "POST">
            <p><label>Id Producto:</label><input type="text" name="Idproducto" id ="idIdproducto" readonly></p>
            <p><label>Modelo:</label><input type="text" name="Modelo" id ="idModelo"></p>
            <p><label>Marca:</label><input type="text" name="Marca"id ="idMarca"></p>
            <p><label>Serie:</label><input type="text" name="Serie" id ="idSerie"></p>
            <p><label>Precio:</label><input type="number" name="Precio" id ="idPrecio"></p>
                <button type="submit" name = "action" value="eliminar">Eliminar </button>
        </form>
        <h3>Lista Usuarios</h3>
                <table border ="1" id="mitabla">
            <tr>
                <th>Id</th>
                <th>Marca</th>
                <th>Modelo</th>
                <th>Serie</th>
                <th>Precio</th>
                <th>Accion</th>
            </tr>
            <%
                List<Productos> productos = (List<Productos>) request.getAttribute("listaproductos");
                for(Productos producto: productos){
                
                
            %>
            <tr>
                <td><%= producto.getIdproducto() %></td>
                <td><%= producto.getMarca() %></td>
                <td><%= producto.getModelo() %></td>
                <td><%= producto.getSerie() %></td>
                <td><%= producto.getPrecio() %></td>
                <td>
                    <button type = "submit" onClick="Seleccionar()">Seleccionar</button>
                </td>
            </tr>
            <%
                }
               %>
        </table> 
    </body>
</html>
<script>
    function Seleccionar(){
      var table = document.getElementById("mitabla");
      for(var i=1;i<table.rows.length;i++){
          table.rows[i].onclick = function(){
              document.getElementById('idIdproducto').value = this.cells[0].innerHTML;
              document.getElementById('idMarca').value = this.cells[1].innerHTML;
              document.getElementById('idModelo').value = this.cells[2].innerHTML;
              document.getElementById('idSerie').value = this.cells[3].innerHTML;
              document.getElementById('idPrecio').value = this.cells[4].innerHTML;
          };
        
      }
    }
    </script>