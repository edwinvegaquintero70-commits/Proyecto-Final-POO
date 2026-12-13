/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectofinal;

import java.util.Scanner;
import java.util.ArrayList;

public class ProyectoFinal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CalcularNomina X = new CalcularNomina();

        ArrayList<Empleado> listaEmpleados = new ArrayList<>();

        int opcion;
        double totalNomina = 0;

        do {

            System.out.println("\n========== MENU PRINCIPAL ==========");
            System.out.println("1. Ingresar empleados");
            System.out.println("2. Ver registro de empleados");
            System.out.println("3. Ver total de la nomina");
            System.out.println("4. Salir");
            System.out.println("====================================");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    int continuar;

                    do {

                        Empleado empleado;

                        System.out.println("\n----- REGISTRO DE EMPLEADO -----");

                        System.out.println("Ingrese el nombre del empleado:");
                        String nombre = sc.nextLine();

                        System.out.println("Ingrese el cargo del empleado:");
                        String cargo = sc.nextLine();

                        System.out.println("Ingrese el sueldo base:");
                        double sueldoBase = sc.nextDouble();

                        System.out.println("Ingrese las horas extras:");
                        int horasExt = sc.nextInt();
                        sc.nextLine();

                        if (sueldoBase < 3900000) {

                            empleado = new EmpleadoRngBajo();

                        } else if (sueldoBase <= 6500000) {

                            empleado = new EmpleadoRngMedio();

                        } else {

                            empleado = new EmpleadoRngAlto();

                        }

                        empleado.setNombre(nombre);
                        empleado.setCargo(cargo);
                        empleado.setSueldoBase(sueldoBase);
                        empleado.setHorasExt(horasExt);

                        X.RegistrarEmpleado(empleado);

                        listaEmpleados.add(empleado);

                        double salarioNeto = empleado.CalcularSalarioN();

                        totalNomina += salarioNeto;

                        System.out.println("\n----- RESULTADO DE LA NOMINA -----");

                        System.out.println("Nombre: " + nombre);
                        System.out.println("Cargo: " + cargo);
                        System.out.println("Sueldo base: " + sueldoBase);

                        System.out.println("Pago horas extras: "
                                + empleado.CalcularPaHext());

                        System.out.println("Descuento total: "
                                + empleado.CalcularDescTotal());

                        System.out.println("Salario neto: "
                                + salarioNeto);

                        System.out.println("\n¿Desea ingresar otro empleado?");
                        System.out.println("1. Si");
                        System.out.println("2. No");
                        System.out.print("Seleccione: ");

                        continuar = sc.nextInt();
                        sc.nextLine();

                    } while (continuar == 1);

                    break;

                case 2:

                    System.out.println("\n===== REGISTRO DE EMPLEADOS =====");

                    if (listaEmpleados.isEmpty()) {

                        System.out.println("No hay empleados registrados.");

                    } else {

                        for (int i = 0; i < listaEmpleados.size(); i++) {

                            Empleado e = listaEmpleados.get(i);

                            System.out.println("\nEmpleado #" + (i + 1));
                            System.out.println("Nombre: " + e.getNombre());
                            System.out.println("Cargo: " + e.getCargo());
                            System.out.println("Sueldo base: $" + e.getSueldoBase());
                            System.out.println("Horas extras: " + e.getHorasExt());
                            System.out.println("Salario neto: $" + e.CalcularSalarioN());

                        }

                    }

                    break;

                case 3:

                    System.out.println("\n===== TOTAL DE LA NOMINA =====");

                    System.out.println("Cantidad de empleados: "
                            + listaEmpleados.size());

                    System.out.printf("Total de la nomina: $%,.0f%n", totalNomina);

                    break;

                case 4:

                    System.out.println("\nGracias por utilizar el sistema de nomina.");

                    break;

                default:

                    System.out.println("\nOpcion no valida. Intente nuevamente.");

            }

        } while (opcion != 4);

        

    }
}