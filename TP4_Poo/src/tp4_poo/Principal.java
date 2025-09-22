/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp4_poo;

/**
 *
 * @author rivar
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Empleado emp1 = new Empleado("Monkey", "capitan");
        Empleado emp2 = new Empleado(33548679,"Nico", "Arqueologa", 1200000);
        Empleado emp3 = new Empleado(33548679,"Franky", "Carpintero", 1400000);
        Empleado emp4 = new Empleado("Sanji", "Cocinero");
        
        System.out.println("Datos del Empleado 1:\n"+emp1);
        System.out.println("Datos del Empleado 2:\n"+emp2);
        System.out.println("Datos del Empleado 3:\n"+emp3);
        System.out.println("Datos del Empleado 4:\n"+emp4);
        
        emp1.actualizarSalario(10.00);
        emp2.actualizarSalario(20.00);
      
        System.out.println("Información actalizada del empleado 1:\n"+emp1);
        System.out.println("Información actalizada del empleado 2:\n"+emp2+"\n");
        
        System.out.print("Total de empleados creados: " + Empleado.mostrarTotalEmpleados()+"\n");
        
        System.out.println("");
        
    }
    
}
