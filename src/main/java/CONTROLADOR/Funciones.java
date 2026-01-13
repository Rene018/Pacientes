package CONTROLADOR;

import MODELO.persona;
import java.util.Scanner;

public class Funciones {

    public String menuPrincipal() {
        return "1- Registrar paciente\n2- Mostrar pacientes registrados\n3- Atender paciente\n4- eliminar paciente\n5- salir";
    }

    public String menuEstPaciente() {
        return "Ingrese el estado del paciente:\n1- Disponible\n2- Registrado\n3- Atendido";
    }

    public int validarEntrada(int min, int max, String mensaje) {

        boolean boleanito = false;
        int op = 0;
        do {
            try {
                System.out.println(mensaje);
                op = new Scanner(System.in).nextInt();
                while (op < min || op > max) {
                    System.out.println("Error, Opcion no valida");
                    op = new Scanner(System.in).nextInt();
                }
                boleanito = true;
            } catch (Exception e) {
                System.out.println("Error, Solo se adminten numeros");
            }
        } while (boleanito == false);
        return op;
    }

    public int validarEntradaEdad(int min, int max, String mensaje) {

        boolean boleanito = false;
        int op = 0;
        do {
            try {
                System.out.println(mensaje);
                op = new Scanner(System.in).nextInt();
                while (op < min || op > max) {
                    System.out.println("Error, rango de edad no permitido");
                    System.out.println("ingrese su edad");
                    op = new Scanner(System.in).nextInt();

                }
                boleanito = true;
            } catch (Exception e) {
                System.out.println("Error, Solo se adminten numeros");
            }
        } while (boleanito == false);
        return op;
    }

    public String llenarSalida(persona paciente) {
        String mensajito = paciente == null ? "" : paciente.mostrar_paciente() + "\n";
        return mensajito;

    }

    public persona registrarPersona() {

        System.out.println("ingrese su nombre completo");
        String nombre_completo = new Scanner(System.in).nextLine();
        System.out.println("ingrese su numero de documeto");
        String numero_documento = new Scanner(System.in).nextLine();
        int edad = validarEntradaEdad(0, 150, "ingrese su edad");
        System.out.println("escriba su motivo de la consulta");
        String motivo_de_consulta = new Scanner(System.in).nextLine();
        System.out.println("ingrese sus telefonos separados por coma");
        String telefonos = new Scanner(System.in).nextLine();
        persona p = new persona(nombre_completo, numero_documento, edad, motivo_de_consulta, telefonos);

        return p;
    }
}
