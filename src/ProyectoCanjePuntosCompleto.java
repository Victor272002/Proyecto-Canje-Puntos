import java.util.*;

// =========================================================================
// Clase Arco (Estructura interna del Grafo)
// =========================================================================
class Arco {
    private final String destino;
    private final double tasaCambio;
    private final double pesoTransformado;

    public Arco(String destino, double tasaCambio) {
        this.destino = destino;
        this.tasaCambio = tasaCambio;
        this.pesoTransformado = -Math.log(tasaCambio); 
    }

    public String getDestino() { return destino; }
    public double getTasaCambio() { return tasaCambio; }
    public double getPesoTransformado() { return pesoTransformado; }
}

// =========================================================================
// Clase GrafoOfertas (Listas de Adyacencia con Arreglos Tradicionales)
// =========================================================================
class GrafoOfertas {
    // Reemplazo de HashMap por arreglos fijos (Capacidad máxima de 10 puntos)
    private final String[] nombresVertices = new String[10];
    private final Arco[][] adyacencia = new Arco[10][50]; // Hasta 50 arcos por vértice
    private final int[] cantidadArcos = new int[10];
    private int totalVertices = 0;

    public void agregarVertice(String v) {
        if (buscarIndice(v) == -1 && totalVertices < 10) {
            nombresVertices[totalVertices] = v;
            cantidadArcos[totalVertices] = 0;
            totalVertices++;
        }
    }

    public void agregarOferta(String origen, String destino, double tasaCambio) {
        agregarVertice(origen);
        agregarVertice(destino);
        
        int idxOrigen = buscarIndice(origen);
        int posArco = cantidadArcos[idxOrigen];
        
        if (posArco < 50) {
            adyacencia[idxOrigen][posArco] = new Arco(destino, tasaCambio);
            cantidadArcos[idxOrigen]++;
        }
    }

    // Métodos auxiliares para simular el comportamiento de las colecciones viejas
    public int buscarIndice(String nombre) {
        for (int i = 0; i < totalVertices; i++) {
            if (nombresVertices[i].equalsIgnoreCase(nombre.trim())) return i;
        }
        return -1;
    }

    public String[] getVertices() {
        String[] activos = new String[totalVertices];
        System.arraycopy(nombresVertices, 0, activos, 0, totalVertices);
        return activos;
    }

    public boolean contieneVertice(String v) {
        return buscarIndice(v) != -1;
    }

    public Arco[] getArcosDe(String v) {
        int idx = buscarIndice(v);
        if (idx == -1) return new Arco[0];
        int cant = cantidadArcos[idx];
        Arco[] resultado = new Arco[cant];
        System.arraycopy(adyacencia[idx], 0, resultado, 0, cant);
        return resultado;
    }

    public boolean isEmpty() { return totalVertices == 0; }

    public void limpiarGrafo() {
        totalVertices = 0;
        for (int i = 0; i < 10; i++) {
            nombresVertices[i] = null;
            cantidadArcos[i] = 0;
            for (int j = 0; j < 50; j++) adyacencia[i][j] = null;
        }
    }

    public void mostrarGrafo() {
        System.out.println("\n--- OFERTAS DE CANJE VIGENTES (GRAFO) ---");
        if (isEmpty()) {
            System.out.println("  [!] El grafo no tiene nodos ni ofertas registradas.");
            return;
        }
        for (int i = 0; i < totalVertices; i++) {
            String origen = nombresVertices[i];
            System.out.print("  Vértice [" + origen + "] -> Conexiones: ");
            int cant = cantidadArcos[i];
            if (cant == 0) {
                System.out.print("Ninguna (Producto Final)");
            }
            for (int j = 0; j < cant; j++) {
                Arco arco = adyacencia[i][j];
                System.out.print("[" + arco.getDestino() + " (x" + arco.getTasaCambio() + ")] ");
            }
            System.out.println();
        }
    }
}

// =========================================================================
// Clase Principal con Menú y Validaciones de Entrada Persistentes
// =========================================================================
public class ProyectoCanjePuntosCompleto {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GrafoOfertas sistema = new GrafoOfertas();

        // Carga inicial automática de un escenario con trampa/arbitraje
        cargarEscenarioArbitraje(sistema);

        int opcion = 0;
        do {
            System.out.println("\n========================================");
            System.out.println("  UNEG - TÉCNICAS DE PROGRAMACIÓN 3      ");
            System.out.println("========================================");
            System.out.println("1. Mostrar Estructura del Grafo");
            System.out.println("2. Registrar nuevo Tipo de Punto (Vértice)");
            System.out.println("3. Registrar nueva Oferta de Canje (Arco)");
            System.out.println("4. Simular Arbitraje Financiero (Bellman-Ford)");
            System.out.println("5. Cambiar Escenario de Prueba (Con/Sin Arbitraje)");
            System.out.println("6. Salir");
            System.out.print("Elija una opción (1-6): ");
            
            String entradaOpcion = scanner.nextLine();
            
            // VALIDACIÓN ESTILO PELUQUERÍA: Analiza carácter por carácter
            if (!esNumeroValido(entradaOpcion)) {
                System.out.println("[ERROR] La opción debe ser un número entero entre 1 y 6.");
                continue;
            }
            opcion = Integer.parseInt(entradaOpcion.trim());

            switch (opcion) {
                case 1:
                    sistema.mostrarGrafo();
                    break;
                    
                case 2:
                    String nuevoVertice = "";
                    while (true) {
                        System.out.print("Nombre del nuevo punto (ej. Puntos_Cine): ");
                        nuevoVertice = scanner.nextLine();
                        if (!esTextoValido(nuevoVertice)) {
                            System.out.println("[ERROR] Nombre inválido. Use solo letras, números o guiones bajos.");
                        } else if (sistema.contieneVertice(nuevoVertice.trim())) {
                            System.out.println("[AVISO] El punto ya existe en el sistema. Intente con otro.");
                        } else {
                            break; // Validado perfectamente, sale del bucle de captura
                        }
                    }
                    sistema.agregarVertice(nuevoVertice.trim());
                    System.out.println("¡Vértice registrado con éxito!");
                    break;
                    
                case 3:
                    System.out.println("\nPuntos en el sistema: " + Arrays.toString(sistema.getVertices()));
                    String origTrim = "";
                    String destTrim = "";
                    
                    // Bucle persistente para el punto de ORIGEN
                    while (true) {
                        System.out.print("Punto de ORIGEN: ");
                        String orig = scanner.nextLine();
                        if (!esTextoValido(orig)) {
                            System.out.println("[ERROR] El nombre contiene caracteres inválidos.");
                        } else if (!sistema.contieneVertice(orig.trim())) {
                            System.out.println("[ERROR] El punto origen debe existir en el grafo. Intente de nuevo.");
                        } else {
                            origTrim = orig.trim();
                            break;
                        }
                    }

                    // Bucle persistente para el punto de DESTINO
                    while (true) {
                        System.out.print("Punto de DESTINO: ");
                        String dest = scanner.nextLine();
                        if (!esTextoValido(dest)) {
                            System.out.println("[ERROR] El nombre contiene caracteres inválidos.");
                        } else if (!sistema.contieneVertice(dest.trim())) {
                            System.out.println("[ERROR] El punto destino debe existir en el grafo. Intente de nuevo.");
                        } else if (origTrim.equalsIgnoreCase(dest.trim())) {
                            System.out.println("[ERROR] El punto de origen y destino no pueden ser iguales.");
                        } else {
                            destTrim = dest.trim();
                            break;
                        }
                    }
                    
                    // Bucle persistente para la TASA DE CAMBIO
                    double tasa = 0;
                    while (true) {
                        System.out.print("Tasa de cambio (ej. 1.35): ");
                        String entradaTasa = scanner.nextLine();
                        if (!esNumeroValido(entradaTasa)) {
                            System.out.println("[ERROR] La tasa debe ser un número decimal o entero positivo.");
                        } else {
                            tasa = Double.parseDouble(entradaTasa.trim());
                            if (tasa <= 0) {
                                System.out.println("[ERROR] La tasa de cambio debe ser mayor a cero.");
                            } else {
                                break;
                            }
                        }
                    }
                    
                    sistema.agregarOferta(origTrim, destTrim, tasa);
                    System.out.println("¡Oferta añadida al modelo!");
                    break;
                    
                case 4:
                    String inicioTrim = "";
                    while (true) {
                        System.out.print("¿Qué puntos posee en su cuenta actualmente?: ");
                        String inicio = scanner.nextLine();
                        if (!esTextoValido(inicio)) {
                            System.out.println("[ERROR] El nombre del punto ingresado contiene caracteres inválidos.");
                        } else if (!sistema.contieneVertice(inicio.trim())) {
                            System.out.println("[ERROR] El punto '" + inicio.trim() + "' no existe en el sistema.");
                        } else {
                            inicioTrim = inicio.trim();
                            break;
                        }
                    }
                    
                    double balanceInicial = 0;
                    while (true) {
                        System.out.print("¿Cuántos puntos tiene disponibles para el canje?: ");
                        String entradaBalance = scanner.nextLine();
                        if (!esNumeroValido(entradaBalance)) {
                            System.out.println("[ERROR] La cantidad de puntos debe ser un valor numérico válido.");
                        } else {
                            balanceInicial = Double.parseDouble(entradaBalance.trim());
                            if (balanceInicial <= 0) {
                                System.out.println("[ERROR] El balance inicial debe ser mayor a cero.");
                            } else {
                                break;
                            }
                        }
                    }
                    
                    simularArbitrajeConBalance(sistema, inicioTrim, balanceInicial);
                    break;
                    
                case 5:
                    System.out.println("\nSeleccione Escenario de Prueba:");
                    System.out.println("1. Mercado con Oportunidad de Arbitraje (+18.8%)");
                    System.out.println("2. Mercado Equilibrado (Tasas estables)");
                    
                    int esc = 0;
                    while (true) {
                        System.out.print("Selección (1-2): ");
                        String entradaEsc = scanner.nextLine();
                        if (!esNumeroValido(entradaEsc)) {
                            System.out.println("[ERROR] Selección inválida. Debe ser un número.");
                        } else {
                            esc = Integer.parseInt(entradaEsc.trim());
                            if (esc == 1 || esc == 2) {
                                break;
                            } else {
                                System.out.println("[ERROR] Opción fuera de rango (Solo 1 o 2).");
                            }
                        }
                    }
                    
                    if (esc == 1) {
                        cargarEscenarioArbitraje(sistema);
                    } else {
                        cargarEscenarioEquilibrado(sistema);
                    }
                    break;
                    
                case 6:
                    System.out.println("Cerrando el simulador. ¡Éxito en la defensa de TP3!");
                    break;
                default:
                    System.out.println("[ERROR] Opción inválida.");
            }
        } while (opcion != 6);
        
        scanner.close();
    }

    // =========================================================================
    // TUS MÉTODOS DE VALIDACIÓN (Filtros estrictos posición por posición)
    // =========================================================================
    public static boolean esTextoValido(String texto) {
        if (texto == null || texto.trim().isEmpty()) return false;
        
        texto = texto.trim();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (!Character.isLetterOrDigit(c) && c != '_' && c != ' ') {
                return false;
            }
        }
        return true;
    }

    public static boolean esNumeroValido(String numero) {
        if (numero == null || numero.trim().isEmpty()) return false;
        
        numero = numero.trim();
        int puntosDecimales = 0;
        
        for (int i = 0; i < numero.length(); i++) {
            char c = numero.charAt(i);
            if (c == '.' || c == ',') {
                puntosDecimales++;
                if (puntosDecimales > 1) return false;
            } else if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    // =========================================================================
    // Escenarios de Prueba y Motor de Bellman-Ford
    // =========================================================================
    private static void cargarEscenarioArbitraje(GrafoOfertas g) {
        g.limpiarGrafo();
        g.agregarOferta("Puntos_Vuelo", "Puntos_Hotel", 1.2);
        g.agregarOferta("Puntos_Hotel", "Puntos_Tienda", 0.9);
        g.agregarOferta("Puntos_Tienda", "Puntos_Vuelo", 1.1);
        System.out.println("\n[SISTEMA] Escenario cargado automáticamente: Mercado con Arbitraje Act.");
    }

    private static void cargarEscenarioEquilibrado(GrafoOfertas g) {
        g.limpiarGrafo();
        g.agregarOferta("Puntos_Vuelo", "Puntos_Hotel", 1.0);
        g.agregarOferta("Puntos_Hotel", "Puntos_Tienda", 0.9);
        g.agregarOferta("Puntos_Tienda", "Puntos_Vuelo", 1.0); 
        System.out.println("\n[SISTEMA] Escenario cargado automáticamente: Mercado Equilibrado.");
    }

    public static void simularArbitrajeConBalance(GrafoOfertas grafo, String nodoInicio, double balanceInicial) {
        String[] vertices = grafo.getVertices();
        int numVertices = vertices.length;

        // Reemplazo de Map<String, Double> por arreglos paralelos indexados numéricamente
        double[] distancias = new double[numVertices];
        String[] predecesores = new String[numVertices];

        for (int i = 0; i < numVertices; i++) {
            distancias[i] = Double.MAX_VALUE;
            predecesores[i] = null;
        }
        
        int idxInicio = grafo.buscarIndice(nodoInicio);
        distancias[idxInicio] = 0.0;

        // Relajación de arcos V-1 veces
        for (int i = 0; i < numVertices - 1; i++) {
            for (String u : vertices) {
                int idxU = grafo.buscarIndice(u);
                for (Arco arco : grafo.getArcosDe(u)) {
                    if (distancias[idxU] != Double.MAX_VALUE) {
                        double nuevaDist = distancias[idxU] + arco.getPesoTransformado();
                        int idxDestino = grafo.buscarIndice(arco.getDestino());
                        if (nuevaDist < distancias[idxDestino]) {
                            distancias[idxDestino] = nuevaDist;
                            predecesores[idxDestino] = u;
                        }
                    }
                }
            }
        }

        // Detección del ciclo de costo negativo
        String nodoEnCiclo = null;
        for (String u : vertices) {
            int idxU = grafo.buscarIndice(u);
            for (Arco arco : grafo.getArcosDe(u)) {
                if (distancias[idxU] != Double.MAX_VALUE) {
                    int idxDestino = grafo.buscarIndice(arco.getDestino());
                    if (distancias[idxU] + arco.getPesoTransformado() < distancias[idxDestino]) {
                        nodoEnCiclo = arco.getDestino();
                        break;
                    }
                }
            }
            if (nodoEnCiclo != null) break;
        }

        if (nodoEnCiclo != null) {
            String actual = nodoEnCiclo;
            for (int i = 0; i < numVertices; i++) {
                int idxActual = grafo.buscarIndice(actual);
                if (predecesores[idxActual] != null) {
                    actual = predecesores[idxActual];
                }
            }

            // Reconstrucción del recorrido del ciclo utilizando arreglos fijos
            String[] rutaCicloTemp = new String[30];
            String[] visitadosTemp = new String[30];
            int cuentaRuta = 0;
            int cuentaVisitados = 0;
            
            boolean yaVisitado = false;
            while (actual != null) {
                // Simulación de contains() de un Set usando un bucle simple
                yaVisitado = false;
                for (int i = 0; i < cuentaVisitados; i++) {
                    if (visitadosTemp[i].equals(actual)) {
                        yaVisitado = true;
                        break;
                    }
                }
                if (yaVisitado) break;

                visitadosTemp[cuentaVisitados++] = actual;
                
                // Insertar al inicio (posición 0 del arreglo moviendo los elementos)
                for (int i = cuentaRuta; i > 0; i--) {
                    rutaCicloTemp[i] = rutaCicloTemp[i - 1];
                }
                rutaCicloTemp[0] = actual;
                cuentaRuta++;
                
                int idxActual = grafo.buscarIndice(actual);
                actual = predecesores[idxActual];
            }
            
            // Reempaquetado a un arreglo exacto para mantener la lógica original intacta
            String[] rutaCiclo = new String[cuentaRuta + (cuentaRuta > 0 ? 1 : 0)];
            System.arraycopy(rutaCicloTemp, 0, rutaCiclo, 0, cuentaRuta);
            if (cuentaRuta > 0) {
                rutaCiclo[cuentaRuta] = rutaCiclo[0];
            }

            // Impresión del reporte financiero solicitado por el enunciado
            System.out.println("\n========================================================");
            System.out.println(" ¡ALERTA! EL SISTEMA DETECTÓ UN FORMATO DE CANJE COMPUESTO ");
            System.out.println("========================================================");
            
            // Reemplazo de String.join por un formateador clásico interactivo de strings
            System.out.print("Ruta recomendada para ejecutar: ");
            for (int i = 0; i < rutaCiclo.length; i++) {
                System.out.print(rutaCiclo[i] + (i == rutaCiclo.length - 1 ? "" : " -> "));
            }
            System.out.println();

            System.out.println("\nSimulación paso a paso de tu saldo:");

            double saldoActual = balanceInicial;
            System.out.printf("  [Inicio] Posees un balance de: %,.2f %s\n", balanceInicial, rutaCiclo[0]);

            for (int i = 0; i < rutaCiclo.length - 1; i++) {
                String u = rutaCiclo[i];
                String v = rutaCiclo[i + 1];
                
                double tasaArco = 1.0;
                for (Arco arco : grafo.getArcosDe(u)) {
                    if (arco.getDestino().equals(v)) {
                        tasaArco = arco.getTasaCambio();
                        break;
                    }
                }
                saldoActual *= tasaArco;
                System.out.printf("  * Canjeas tus %s por %s (Tasa: x%.2f) -> Tu saldo pasa a: %,.2f %s\n", 
                                  u, v, tasaArco, saldoActual, v);
            }

            double gananciaNeta = saldoActual - balanceInicial;
            double porcentajeROI = (gananciaNeta / balanceInicial) * 100;

            System.out.println("--------------------------------------------------------");
            System.out.printf(" SALDO INICIAL: %,.2f %s\n", balanceInicial, nodoInicio);
            System.out.printf(" SALDO FINAL  : %,.2f %s\n", saldoActual, nodoInicio);
            System.out.printf(" GANANCIA NETA: +%,.2f %s (+%.2f%%)\n", gananciaNeta, nodoInicio, porcentajeROI);
            System.out.println("========================================================");

        } else {
            System.out.println("\n[INFO] El simulador no halló ninguna ruta de ventaja.");
            System.out.println("Si ejecuta canjes desde '" + nodoInicio + "', su saldo terminará igual o menor.");
        }
    }
}