# Simulador de Arbitraje de Puntos

Universidad Nacional Experimental de Guayana (UNEG)
Cátedra:Ingeniería en Informática

## Descripción del Proyecto

Este sistema es un simulador interactivo de gestión financiera enfocado en la detección de oportunidades de arbitraje en programas de fidelidad o canje de puntos comerciales. Estructuralmente, modela el mercado financiero mediante un Grafo Dirigido, donde las monedas o puntos representan los vértices y las ofertas de conversión con sus tasas multiplicadoras actúan como las aristas.

El motor de análisis emplea adaptaciones lógicas basadas en el principio del algoritmo de Bellman-Ford para identificar ciclos multiplicativos con un rendimiento final superior a 1.0 (ciclos de beneficio infinito).

---

## Requisitos del Sistema

Para instalar, compilar y ejecutar este software, asegúrese de contar con las siguientes herramientas en su entorno de desarrollo:

* Java Development Kit (JDK): Versión 8 o superior (Recomendado JDK 11 o JDK 17).
* Entorno de Desarrollo (IDE): Apache NetBeans 12 o superior (o cualquier IDE compatible con proyectos Java Ant/Maven).
* Sistema Operativo: Windows, macOS o Linux.

---

## Instalación y Configuración

Siga estos pasos detallados para poner en marcha la aplicación en su máquina local:

### 1. Clonar el repositorio u Obtener el Código

Copie la URL del repositorio y ejecute el siguiente comando en su terminal para clonar el proyecto de forma local:

```bash
git clone https://github.com/Victor272002/Proyecto-Canje-Puntos.git

```

*(Nota: Si descargó el archivo en formato .zip, simplemente descomprímalo en una carpeta accesible de su computador).*

### 2. Importar el Proyecto en Apache NetBeans

1. Abra su IDE Apache NetBeans.
2. En la barra de menú superior, diríjase a File -> Open Project...
3. Busque y seleccione la carpeta descomprimida del proyecto (identificable por el ícono de taza de café de NetBeans).
4. Haga clic en Open Project. El IDE resolverá las dependencias nativas del paquete de clases automáticamente.

### 3. Compilación y Ejecución

1. En el panel izquierdo de navegación de proyectos (Projects), haga clic derecho sobre el nombre del proyecto: proyectocanjepuntoscompleto.
2. Seleccione la opción Clean and Build para compilar los binarios de Java de manera limpia.
3. Una vez finalizada la construcción, haga clic derecho nuevamente y elija Run.
4. La interfaz gráfica principal de usuario (GUI) diseñada en Java Swing se desplegará de inmediato.

---

## Guía de Uso del Simulador

### Flujo de Verificación Cortada del Mercado:

1. Paso 1: Pulse el botón Modo Arbitraje en el panel inferior. Esto cargará un circuito circular cerrado dinámico en el panel de datos derecho.
2. Paso 2: Seleccione una tasa de cambio en la Tarjeta 2 y presione Eliminar. Verá reflejado el texto "Ninguna (Producto Final)" en el visor, aislando el nodo.
3. Paso 3: Intente simular un análisis con cualquier moneda base. El sistema alertará que no existen oportunidades, validando que el motor de grafos detecta de forma correcta los caminos cortados o sumideros.

### Flujo de Mercado Eficiente (Modo Stable):

1. Pulse el botón Modo Stable. El sistema actualizará las aristas del grafo con proporciones exactas equivalentes a pérdidas o equilibrio financiero (1.0 x 0.9 x 1.0 = 0.9).
2. Ejecute el análisis. El software reconocerá que no existen ventajas asimétricas de rentabilidad y emitirá de forma óptima el aviso de restricción regulatoria de arbitraje.