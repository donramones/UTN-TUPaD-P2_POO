/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp4_poo;

/**
 *
 * @author rivar
 */
public class Empleado {
    private static int totalEmpleados;
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    
    public Empleado(String nombre, String puesto){
        totalEmpleados++;
        this.id = totalEmpleados;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 90000; //base por defecto
    }
    public Empleado(int id, String nombre, String puesto, double salario){
        totalEmpleados++;
        this.id = id;
        this.nombre = nombre;
        this.puesto =  puesto;
        this.salario = salario;
        
    }
    public static int mostrarTotalEmpleados(){
        return Empleado.totalEmpleados;
    }
    public void actualizarSalario(double porcentaje) {
        this.salario *= (1 + porcentaje / 100);
    }
    public void actualizarSalario(int monto) {
        this.salario += monto;
    }

    @Override
    public String toString() {
        return "Empleado{" + "id=" + id + ", nombre=" + nombre + ", puesto=" + puesto + ", salario=" + salario + '}';
    }
    
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setSalario(double salario) {
        this.salario = salario;
        
    }
                  
}
