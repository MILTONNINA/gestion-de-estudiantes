/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestionestudiantes;

/**
 *
 * @author MILTON NINASUNTA
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class GestionEstudiantes {

    public static void main(String[] args){
        ArrayList<String> listaNombre = new ArrayList<>();
        HashMap<String, Double> registroNotas = new HashMap<>();
        
        Scanner leer = new Scanner(System.in);
        int opcion;
        
        do{
            System.out.println("Sistema de gestion academica");
            System.out.println("1. Agregar estudiante y nota");
            System.out.println("2. Mostra todos los registro");
            System.out.println("3. Buscar nota de un estudiante");
            System.out.println("4. Eliminar un estudiante");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion");
            opcion = leer.nextInt();
            leer.nextLine();
            
           switch (opcion){
               case 1:
                   System.out.print("Ingrese elnombre del estudiante");
                   String nombre = leer.nextLine();
                   System.out.print("ingrese la nota" + nombre +":");
                   double nota = leer.nextDouble();
                   
                   listaNombre.add(nombre);
                   registroNotas.put(nombre, nota);
                   System.out.print("Datos guardados correctamente");
                   break;
                   
              case 2:
                  System.out.print("lista de estudiantes y calificaciones");
                  if (registroNotas.isEmpty()){
                      System.out.println("No hay datos registrados");
                  } else {
                      for (Map.Entry<String, Double> entrada : registroNotas.entrySet()){
                          System.out.println("Estudiante " + entrada.getKey()+ "| Nota:" + entrada.getValue());
                      }
                  }
                  break;
              case 3:
                  System.out.print("Ingrese el nombre a buscar");
                  String busqueda = leer.nextLine();
                  if (registroNotas.containsKey(busqueda)){
                      System.out.println("La nota de " + busqueda + " es: " + registroNotas.get(busqueda));
                  } else {
                      System.out.println("Estudiante no encontrado.");
                  }
                  break;
                  
              case 4:
                  System.out.print("Ingrese el nombre del estudiante a eliminar: ");
                    String eliminar = leer.nextLine();
                    if (registroNotas.containsKey(eliminar)) {
                        registroNotas.remove(eliminar);
                        listaNombre.remove(eliminar);
                        System.out.println("Registro eliminado.");
                    } else {
                        System.out.println("El nombre no existe.");
                    }
                    break;
              default:
                  if(opcion != 5) System.out.println("Opción no válida.");
                  break;
            }
        } while (opcion != 5);

        System.out.println("Programa finalizado.");
        
                          
                          
                      }
                   
              
                   
                }
                   
           
        
    

