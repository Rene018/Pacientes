package VISTA;

import MODELO.persona;
import CONTROLADOR.Funciones;
import java.util.Scanner;

public class Pacientes {

    public static void main(String[] args) {
        Funciones f = new Funciones();
        int op = 0;
        int op2 = 0;
        persona p1 = null;
        persona p2 = null;
        persona p3 = null;
        persona p4 = null;
        do {
            op = f.validarEntrada(1, 5, f.menuPrincipal());
            switch (op) {
                case 1:
                    if (p1 != null && p2 != null && p3 != null && p4 != null) {
                        System.out.println("se ha llenado el numero de cupos de pacientes");
                        break;
                    } else {
                        persona p = f.registrarPersona();
                        if (p1 == null) {
                            p1 = p;
                        } else {
                            if (p2 == null) {
                                p2 = p;
                            } else {
                                if (p3 == null) {
                                    p3 = p;
                                } else {
                                    if (p4 == null) {
                                        p4 = p;
                                    }
                                }
                            }
                        }
                    }

                    break;
                case 2:
                    if (p1 == null && p2 == null && p3 == null && p4 == null) {
                        System.out.println("no hay pacientes");
                    }
                    StringBuilder mensajito = new StringBuilder();
                    mensajito.append(f.llenarSalida(p1));
                    mensajito.append(f.llenarSalida(p2));
                    mensajito.append(f.llenarSalida(p3));
                    mensajito.append(f.llenarSalida(p4));
                    System.out.println(mensajito);
                    break;
                case 3:

                    if (p1 == null && p2 == null && p3 == null && p4 == null) {
                        System.out.println("no hay pacientes");
                    } else {
                        try {
                            System.out.println("********************");
                            System.out.println("Escoja el paciente");
                            if (p1.getEstado().equals("Registrado")) {
                                System.out.println("1. " + p1.getNombre_completo());
                            }
                            if (p2.getEstado().equals("Registrado")) {
                                System.out.println("2. " + p2.getNombre_completo());
                            }
                            if (p3.getEstado().equals("Registrado")) {
                                System.out.println("3. " + p3.getNombre_completo());
                            }
                            if (p4.getEstado().equals("Registrado")) {
                                System.out.println("4. " + p4.getNombre_completo());
                            }

                        } catch (Exception e) {

                        }
                        System.out.println("ingrese el numero del paciente a atender");
                        op2 = new Scanner(System.in).nextInt();
                        if (op2 == 1) {
                            p1.setEstado("Atendido");
                            System.out.println("paciente atendido");
                        }
                        if (op2 == 2) {
                            p2.setEstado("Atendido");
                            System.out.println("paciente atendido");

                        }
                        if (op2 == 3) {
                            p3.setEstado("Atendido");
                            System.out.println("paciente atendido");

                        }
                        if (op2 == 4) {
                            p4.setEstado("Atendido");
                            System.out.println("paciente atendido");

                        }
                    }

                    break;
                case 4:
                    if (p1 == null && p2 == null && p3 == null && p4 == null) {
                        System.out.println("no hay pacientes");
                    } else {
                        try {
                            System.out.println("********************");
                            System.out.println("Escoja el paciente");
                            if (p1.getEstado().equals("Registrado")) {
                                System.out.println("1. " + p1.getNombre_completo());
                            }
                            if (p2.getEstado().equals("Registrado")) {
                                System.out.println("2. " + p2.getNombre_completo());
                            }
                            if (p3.getEstado().equals("Registrado")) {
                                System.out.println("3. " + p3.getNombre_completo());
                            }
                            if (p4.getEstado().equals("Registrado")) {
                                System.out.println("4. " + p4.getNombre_completo());
                            }

                        } catch (Exception e) {

                        }
                        System.out.println("ingrese el numero del paciente a atender");
                        op2 = new Scanner(System.in).nextInt();
                        if (op2 == 1) {
                            p1 = null;
                            System.out.println("paciente eliminado");
                        }
                        if (op2 == 2) {
                            p2 = null;
                            System.out.println("paciente eliminado");

                        }
                        if (op2 == 3) {
                            p3 = null;
                            System.out.println("paciente eliminado");

                        }
                        if (op2 == 4) {
                            p4 = null;
                            System.out.println("paciente eliminado");

                        }
                    }
            }
        } while (op != 5);

    }
}
