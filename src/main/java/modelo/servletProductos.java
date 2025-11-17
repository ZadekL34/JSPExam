/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package modelo;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
/**
 *
 * @author kevin
 */
@WebServlet(name = "servletProductos", urlPatterns = {"/servletProductos"})
public class servletProductos extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
            String action = request.getParameter("action");
            if("mostrar".equals(action)){
                mostrarProductos(request,response);
            }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
          String action = request.getParameter("action");
          if("mostrar".equals(action)){
           mostrarProductos(request, response);
          }else if("guardar".equals(action)){
           mostrarProductosGuardar(request, response);
          }else if("modificar".equals(action)){
           mostrarProductosModificar(request, response);
          }else if("eliminar".equals(action)){
           mostrarProductosEliminar(request, response);
          }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if("guardar".equals(action)){
            guardarProductos(request, response);
        }else if("modificar".equals(action)){
            modificarProducto(request, response);
        }else if("eliminar".equals(action)){
            eliminarProducto(request, response);
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>
    public void guardarProductos(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException{
      
       String Idproducto = request.getParameter("Idproducto");
       String Modelo = request.getParameter("Modelo");
       String Marca = request.getParameter("Marca");
       String Serie = request.getParameter("Serie");
       Double Precio = Double.valueOf(request.getParameter("Precio"));
       productosDao productoDao = new productosDao();
       productoDao.insertarProducto(Idproducto,Modelo,Marca,Serie,Precio);
       mostrarProductosGuardar(request, response);
       
    }
    public void mostrarProductos (HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException{
        productosDao productoDao = new productosDao();
        List<Productos>productos = productoDao.obtenerProductos();
        request.setAttribute("listaproductos", productos);
        request.getRequestDispatcher("mostrarProductos.jsp").forward(request, response);
    }
    public void mostrarProductosGuardar (HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException{
        productosDao productoDao = new productosDao();
        List<Productos>productos = productoDao.obtenerProductos();
        request.setAttribute("listaproductos", productos);
        request.getRequestDispatcher("guardarProductos.jsp").forward(request, response);
    }
    public void modificarProducto(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException{
      
       String Idproducto = request.getParameter("Idproducto");
       String Modelo = request.getParameter("Modelo");
       String Marca = request.getParameter("Marca");
       String Serie = request.getParameter("Serie");
       Double Precio = Double.valueOf(request.getParameter("Precio"));
       productosDao productoDao = new productosDao();
       productoDao.modificarProducto(Idproducto,Modelo,Marca,Serie,Precio);
       mostrarProductosModificar(request, response);
       
    }
     public void mostrarProductosModificar (HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException{
        productosDao productoDao = new productosDao();
        List<Productos>productos = productoDao.obtenerProductos();
        request.setAttribute("listaproductos", productos);
        request.getRequestDispatcher("modificarProductos.jsp").forward(request, response);
        
    }
     public void mostrarProductosEliminar (HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException{
        productosDao productoDao = new productosDao();
        List<Productos>productos = productoDao.obtenerProductos();
        request.setAttribute("listaproductos", productos);
        request.getRequestDispatcher("eliminarProductos.jsp").forward(request, response);
    }
     public void eliminarProducto(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException{
      
       String Idproducto = request.getParameter("Idproducto");
       
       productosDao productoDao = new productosDao();
       productoDao.elimiarProducto(Idproducto);
       mostrarProductosEliminar(request, response);
       
    }
}
