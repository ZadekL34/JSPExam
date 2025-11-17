/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author kevin
 */
public class Productos {
    private String Idproducto; 
   private String Modelo;
   private String Marca;
   private String Serie;
   private Double Precio;
   //-------------Constructor-------------------
 
//--------------------Getter---------------
    public String getIdproducto() {
        return Idproducto;
    }

    public String getModelo() {
        return Modelo;
    }

    public String getMarca() {
        return Marca;
    }

    public String getSerie() {
        return Serie;
    }
    public Double getPrecio(){
        return Precio;
    }
   //--------------------Setter-------------------

    public void setIdproducto(String Idproducto) {
        this.Idproducto = Idproducto;
    }

    public void setModelo(String Modelo) {
        this.Modelo = Modelo;
    }

    public void setMarca(String Marca) {
        this.Marca = Marca;
    }

    public void setSerie(String Serie) {
        this.Serie = Serie;
    }
    public void setPrecio(Double Precio){
        this.Precio = Precio;
    }

    @Override
    public String toString() {
        return "Productos{" + "Idproducto=" + Idproducto + ", Modelo=" + Modelo + ", Marca=" + Marca + ", Serie=" + Serie + ", Precio=" + Precio + '}';
    }
}
