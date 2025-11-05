import java.util.ArrayList;
public class ComboColores {
    private class Color{
        public int combo;
        public String nombre;
        public Color left;
        public Color right;

        public Color(){
            combo = 1;
            nombre = "No Color";
            left = null;
            right = null;
        }
        public Color(String nombre){
            this.nombre = nombre;
            combo = 1;
            left = null;
            right = null;
        }
    }

    Color raiz;
    ArrayList <Color> listaOrdenacion = new ArrayList<>();

    public ComboColores(){
        raiz = new Color("Rojo");
        raiz.left = new Color("Verde");
        raiz.left.left = new Color ("Azul");
        raiz.left.left.left = new Color ("Amarillo");
        raiz.left.left.left.left = new Color ("Morado");
         raiz.left.left.left.left = new Color ("Blanco");
    }



    /**
     * Busca en el arbol un color especifico
     * @param  temp Nodo en el arbol actual
     * @param found Nodo que se busca
     * @error debe ingresarse la raiz al inicializar la funcion
     * @return Nodo que se busca
     */
    public Color buscarColor(Color color, String nombre){ //sin probar
        Color temp = color;
        Color found = null;
        if (temp.nombre == nombre){
            found = temp;
        }else{
            if (temp.left != null){
                found = buscarColor (temp.left, nombre);
            }else if (temp.right != null){
                found = buscarColor (temp.right, nombre);
            }
        }
        return found;
    }




/**
 * agrega uso al combo de un color especifio y manda al arbol a reorganizarse
 * @param sumado color al que se le sumara el uso
 * @param nombre color usado durante el combo
 * @raiz nodo central del arbol de Colores 
 */
    public void agregarCombo(String nombre){
        Color sumado = buscarColor(raiz, nombre);
        sumado.combo ++;
        ordenarLista();
    }

/**  Funcion que paso a paso reacomoda el arbol. Primero crea un Arraylist para sumarle todos los nodos, lo convierte en una lista normal mas sencilla de bubble sortear y manda a rehacer el arbol
 * @param listaOrdenacion Array al que se le van a sumar todos los nodos 
 * @param lista lista normal donde se agregaran los elementos del Array
 * @param contador sirve para llevar control de las posiciones en la lista
 * @param mitad posicion del valor mas aproximado a la mitad de la lista 
 */
      public void ordenarLista(){
        listaOrdenacion = null;
        ArrayList <Color> listaOrdenacion = new ArrayList<>(); //limpieza lista
        copiarenArray(raiz);
        int tamano = listaOrdenacion.size();
        Color[] lista = new Color[tamano];
        int contador = 0;
        for (Color c : listaOrdenacion){ //copia del arraylista a una lista normal + manipulable 
            lista[contador] = c;
            contador++;
        }

        //bubble sort
        for (int i = 0; i < tamano - 1; i++){
            for (int j = 0; j < tamano-i-1; j++){
                if (lista[j].combo > lista[j+1].combo){
                    Color temp = lista[j];
                    lista[j] =  lista[j+1];
                    lista[j+1] = temp;   
                }     
            }
        }
        int mitad = (int) lista.length/2;
        rehacerArbol(true, mitad, lista); //rehace arbol a partir de la lista 
    }



    /**
     *  rehace el arbol a partir de un dato ingresado como centro
     * @param raiz cabeza/inicio del arbol. Valor del medio
     * @param lista lista ya ordenada de los colores segun su nivel de uso
     * @param place posicion en la lista de colores
     * @error si corre, pero da malos resultados si no se mete el valor del medio.
     */
    public void rehacerArbol(boolean start, int place , Color[]lista){
        if (start){
            raiz = lista[place];
        }
        if (lista[place-1] != null){
            lista[place].left = lista[place-1];
            rehacerArbol(false, place-1, lista);

        }
        if (lista[place+1] != null){
            lista[place].right = lista[place+1];
            rehacerArbol(false, place+1, lista);
        }
        
    }



    /**
     * Crea Arraylist de los nodos del arbol Colores. Pre Order
     * @param listaOrdenacion lista donde se copiaran los elementos
     */
    public void copiarenArray(Color color){ 
        listaOrdenacion.add(color);
        if (color.left != null){
            copiarenArray(color.left);
        }
        if (color.right != null){
            copiarenArray(color.right);
        }
    }
    //FIN FUNCIONES PARA ARBOL
   // CALCULO PARA PUNTAJE



   public int calcularPuntos(String nombre){
    int puntos = 100; //puntos base 
    Color color = buscarColor(raiz, nombre);
    puntos *= color.combo;
    return puntos;

}









   
}
