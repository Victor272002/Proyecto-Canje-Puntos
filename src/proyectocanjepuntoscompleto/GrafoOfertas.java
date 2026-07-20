package proyectocanjepuntoscompleto;

public class GrafoOfertas {

    private String[] vertices;
    private Arco[][] matrizAdj; 
    private int[] cantidadArcos; 
    private int totalVertices;
    private final int MAX_VERTICES = 50;

    public GrafoOfertas() {
        vertices = new String[MAX_VERTICES];
        matrizAdj = new Arco[MAX_VERTICES][MAX_VERTICES];
        cantidadArcos = new int[MAX_VERTICES];
        totalVertices = 0;
    }

    public void agregarVertice(String nombre) {
        if (totalVertices < MAX_VERTICES && buscarIndice(nombre) == -1) {
            vertices[totalVertices] = nombre;
            cantidadArcos[totalVertices] = 0;
            totalVertices++;
        }
    }

    public void addOferta(String origen, String destino, double tasa) {
        agregarOferta(origen, destino, tasa);
    }

    public void agregarOferta(String origen, String destino, double tasa) {
        agregarVertice(origen);
        agregarVertice(destino);

        int idxOrigen = buscarIndice(origen);
        
        for (int i = 0; i < cantidadArcos[idxOrigen]; i++) {
            if (matrizAdj[idxOrigen][i].getDestino().equalsIgnoreCase(destino)) {
                matrizAdj[idxOrigen][i] = new Arco(destino, tasa);
                return;
            }
        }

        matrizAdj[idxOrigen][cantidadArcos[idxOrigen]] = new Arco(destino, tasa);
        cantidadArcos[idxOrigen]++;
    }

    
    public void eliminarOferta(String origen, String destino) {
        int idxOrigen = buscarIndice(origen);
        if (idxOrigen == -1) return;

        int posicionEncontrada = -1;
        for (int i = 0; i < cantidadArcos[idxOrigen]; i++) {
            if (matrizAdj[idxOrigen][i].getDestino().equalsIgnoreCase(destino)) {
                posicionEncontrada = i;
                break;
            }
        }

        if (posicionEncontrada != -1) {
            for (int i = posicionEncontrada; i < cantidadArcos[idxOrigen] - 1; i++) {
                matrizAdj[idxOrigen][i] = matrizAdj[idxOrigen][i + 1];
            }
            matrizAdj[idxOrigen][cantidadArcos[idxOrigen] - 1] = null;
            cantidadArcos[idxOrigen]--;
        }
    }

    
    public void eliminarVertice(String nombre) {
        int idxEliminar = buscarIndice(nombre);
        if (idxEliminar == -1) return;

        
        for (int j = 0; j < cantidadArcos[idxEliminar]; j++) {
            matrizAdj[idxEliminar][j] = null;
        }
        cantidadArcos[idxEliminar] = 0;

        //  Limpiar los arcos que entraban a ella desde otros nodos
        for (int i = 0; i < totalVertices; i++) {
            if (i == idxEliminar) continue;
            
            int posicionArco = -1;
            for (int j = 0; j < cantidadArcos[i]; j++) {
                if (matrizAdj[i][j].getDestino().equalsIgnoreCase(nombre)) {
                    posicionArco = j;
                    break;
                }
            }
            
            if (posicionArco != -1) {
                for (int j = posicionArco; j < cantidadArcos[i] - 1; j++) {
                    matrizAdj[i][j] = matrizAdj[i][j + 1];
                }
                matrizAdj[i][cantidadArcos[i] - 1] = null;
                cantidadArcos[i]--;
            }
        }

        
        for (int i = idxEliminar; i < totalVertices - 1; i++) {
            vertices[i] = vertices[i + 1];
            matrizAdj[i] = matrizAdj[i + 1];
            cantidadArcos[i] = cantidadArcos[i + 1];
        }

        vertices[totalVertices - 1] = null;
        matrizAdj[totalVertices - 1] = new Arco[MAX_VERTICES];
        cantidadArcos[totalVertices - 1] = 0;
        
        totalVertices--;
    }

    public int buscarIndice(String nombre) {
        for (int i = 0; i < totalVertices; i++) {
            if (vertices[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }

    public boolean contieneVertice(String nombre) {
        return buscarIndice(nombre) != -1;
    }

    public String[] getVertices() {
        String[] activos = new String[totalVertices];
        System.arraycopy(vertices, 0, activos, 0, totalVertices);
        return activos;
    }

    public Arco[] getArcosDe(String nodo) {
        int idx = buscarIndice(nodo);
        if (idx == -1) return new Arco[0];

        int cant = quantity(idx);
        Arco[] resultado = new Arco[cant];
        System.arraycopy(matrizAdj[idx], 0, resultado, 0, cant);
        return resultado;
    }
    
    private int quantity(int idx) {
        return cantidadArcos[idx];
    }

    public void setArcosDe(String nodo, Arco[] nuevosArcos) {
        int idx = buscarIndice(nodo);
        if (idx == -1) return;

        cantidadArcos[idx] = nuevosArcos.length;
        for (int i = 0; i < nuevosArcos.length; i++) {
            matrizAdj[idx][i] = nuevosArcos[i];
        }
    }

    public void limpiarGrafo() {
        for (int i = 0; i < totalVertices; i++) {
            for (int j = 0; j < cantidadArcos[i]; j++) {
                matrizAdj[i][j] = null;
            }
            cantidadArcos[i] = 0;
            vertices[i] = null;
        }
        totalVertices = 0;
    }
}