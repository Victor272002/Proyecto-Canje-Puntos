package proyectocanjepuntoscompleto;

public class AlgoritmoArbitraje {

    public static String[] detectarCiclo(GrafoOfertas grafo, String nodoInicio) {
        String[] vertices = grafo.getVertices();
        int numVertices = vertices.length;

     
        double[] distancias = new double[numVertices];
        String[] predecesores = new String[numVertices];

        for (int i = 0; i < numVertices; i++) {
            distancias[i] = Double.MAX_VALUE;
            predecesores[i] = null;
        }
        
        int idxInicio = grafo.buscarIndice(nodoInicio);
        if (idxInicio == -1) return null; // Resguardo por si el nodo no existe
        distancias[idxInicio] = 0.0;

       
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

      
        if (nodoEnCiclo == null) {
            return null;
        }


        String actual = nodoEnCiclo;
        for (int i = 0; i < numVertices; i++) {
            int idxActual = grafo.buscarIndice(actual);
            if (predecesores[idxActual] != null) {
                actual = predecesores[idxActual];
            }
        }

        String[] cicloPuroTemp = new String[30];
        boolean[] visitadosCiclo = new boolean[numVertices];
        int cuentaCiclo = 0;
        
        while (actual != null) {
            int idx = grafo.buscarIndice(actual);
            if (visitadosCiclo[idx]) {
                break;
            }
            visitadosCiclo[idx] = true;
            
          
            for (int i = cuentaCiclo; i > 0; i--) {
                cicloPuroTemp[i] = cicloPuroTemp[i - 1];
            }
            cicloPuroTemp[0] = actual;
            cuentaCiclo++;
            
            actual = predecesores[idx];
        }

       
        String[] caminoAContacto = new String[numVertices];
        int largoCamino = buscarCamino(grafo, nodoInicio, cicloPuroTemp, cuentaCiclo, caminoAContacto, 0, new boolean[numVertices]);

        if (largoCamino == 0) {
          
            String[] rutaCiclo = new String[cuentaCiclo + 1];
            System.arraycopy(cicloPuroTemp, 0, rutaCiclo, 0, cuentaCiclo);
            rutaCiclo[cuentaCiclo] = cicloPuroTemp[0];
            return rutaCiclo;
        }


        String puntoContacto = caminoAContacto[largoCamino - 1];
        
       
        String[] cicloReordenado = new String[cuentaCiclo];
        int idxPuntoContacto = -1;
        for (int i = 0; i < cuentaCiclo; i++) {
            if (cicloPuroTemp[i].equals(puntoContacto)) {
                idxPuntoContacto = i;
                break;
            }
        }
        
        for (int i = 0; i < cuentaCiclo; i++) {
            cicloReordenado[i] = cicloPuroTemp[(idxPuntoContacto + i) % cuentaCiclo];
        }


        int tamañoTotal = (largoCamino - 1) + cuentaCiclo + 1;
        String[] rutaFinal = new String[tamañoTotal];
        
        int puntero = 0;
        for (int i = 0; i < largoCamino - 1; i++) {
            rutaFinal[puntero++] = caminoAContacto[i];
        }
        for (int i = 0; i < cuentaCiclo; i++) {
            rutaFinal[puntero++] = cicloReordenado[i];
        }
        rutaFinal[puntero] = cicloReordenado[0]; // Cierre perfecto del bucle

        return rutaFinal;
    }

    
    private static int buscarCamino(GrafoOfertas grafo, String actual, String[] ciclo, int tamCiclo, String[] camino, int prof, boolean[] visitados) {
        int idx = grafo.buscarIndice(actual);
        if (idx == -1 || visitados[idx]) return 0;
        
        visitados[idx] = true;
        camino[prof] = actual;

        
        for (int i = 0; i < tamCiclo; i++) {
            if (ciclo[i].equals(actual)) {
                return prof + 1;
            }
        }

       
        for (Arco arco : grafo.getArcosDe(actual)) {
            int resultado = buscarCamino(grafo, arco.getDestino(), ciclo, tamCiclo, camino, prof + 1, visitados);
            if (resultado > 0) return resultado;
        }

        visitados[idx] = false; 
        return 0;
    }
}