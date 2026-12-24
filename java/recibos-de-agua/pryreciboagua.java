package pryreciboagua;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class pryreciboagua {

    public static void main(String[] args) {
        ArrayList<ReciboAgua> listaAgua = new ArrayList<>();
        int opcion;
        do {
            Integer elegida = pedirEntero(
                    "1. agregar Recibo de Agua \n"
                    + "2. mostrar Recibos \n"
                    + "3. total de recibos \n"
                    + "4. total m³ consumidos \n"
                    + "5. valor promedio a pagar \n"
                    + "6. salir"
            );
            // Cancelar el menú equivale a salir.
            opcion = elegida == null ? 6 : elegida;

            switch (opcion) {
                case 1:
                    String ref = JOptionPane.showInputDialog("Digite número de referencia");
                    if (ref == null) break;
                    Integer estrato = pedirEntero("Digite estrato");
                    if (estrato == null) break;
                    Double m3 = pedirDecimal("Digite cantidad m³");
                    if (m3 == null) break;
                    Double val = pedirDecimal("Digite valor a pagar");
                    if (val == null) break;
                    listaAgua.add(new ReciboAgua(ref, estrato, m3, val));
                    break;

                case 2:
                    if (listaAgua.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "no hay recibos cargados");
                    } else {
                        StringBuilder sb = new StringBuilder();
                        for (ReciboAgua r : listaAgua) {
                            sb.append(r).append("\n");
                        }
                        JOptionPane.showMessageDialog(null, sb.toString());
                    }
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null,
                            "todos los recibos: " + listaAgua.size()
                    );
                    break;

                case 4:
                    double totalM3 = 0;
                    for (ReciboAgua r : listaAgua) {
                        totalM3 += r.getCantidadM3();
                    }
                    JOptionPane.showMessageDialog(null,
                            "los metros consumidos: " + totalM3
                    );
                    break;

                case 5:
                    if (listaAgua.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "no hay recibos para calcular promedio");
                    } else {
                        double suma = 0;
                        for (ReciboAgua r : listaAgua) {
                            suma += r.getValorPagar();
                        }
                        double prom = suma / listaAgua.size();
                        JOptionPane.showMessageDialog(null,
                                "valor promedio a pagar: " + prom
                        );
                    }
                    break;

                case 6:
                    System.exit(0);
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "esa opcion no es valida");
            }
        } while (opcion != 6);
    }

    /** Pide un entero hasta que sea válido. Devuelve null si se cancela. */
    private static Integer pedirEntero(String mensaje) {
        while (true) {
            String texto = JOptionPane.showInputDialog(mensaje);
            if (texto == null) return null;
            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Escriba un número entero");
            }
        }
    }

    /** Pide un número decimal hasta que sea válido. Devuelve null si se cancela. */
    private static Double pedirDecimal(String mensaje) {
        while (true) {
            String texto = JOptionPane.showInputDialog(mensaje);
            if (texto == null) return null;
            try {
                return Double.parseDouble(texto.trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Escriba un número");
            }
        }
    }
} //fin de clase
