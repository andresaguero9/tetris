import java.util.ArrayList;
public class ComboColores {
    private class Color{
        public int combo;
        public String nombre;
        public Color left;
        public Color right;

        public Color(){
            combo = 1;
            nombre = "vacio";
            left = null;
            right = null;
        }
        public Color(String name){
            nombre = name;
            combo = 1;
            left = null;
            right = null;
        }
    }

    Color raiz;
    ArrayList <Color> listaOrdenacion;
    public ComboColores(){
        raiz = new Color("Rojo");
        raiz.left = new Color("Verde");
        raiz.right = new Color ("Azul");
        raiz.left.left = new Color ("Amarillo");
        raiz.left.right = new Color ("Morado");
    }

    /**
     * Busca en el arbol un color especifico
     * @param  temp Nodo en el arbol actual
     * @param found Nodo que se busca
     * @error debe ingresarse la raiz al inicializar la funcion
     * @return Nodo que se busca
     */
    public Color buscarColor(Color color, String name){ 
         Imprimir(raiz); ///prueba
           if ( color != null){
                if (color.nombre.equals(name)){
                    return color;
                }else{
                    Color hallado = buscarColor(color.left, name);
                    if ( hallado == null){
                        hallado = buscarColor(color.right,name);
                    }
                    return hallado;
                }
            } else{
                return null;
            }
    }




    /**  Funcion que paso a paso reacomoda el arbol. Primero crea un Arraylist para sumarle todos los nodos, lo convierte en una lista normal mas sencilla de bubble sortear y manda a rehacer el arbol
     * @param listaOrdenacion Array al que se le van a sumar todos los nodos 
     * @param lista lista normal donde se agregaran los elementos del Array
     * @param contador sirve para llevar control de las posiciones en la lista
     * @param mitad posicion del valor mas aproximado a la mitad de la lista 
     */
    public void ordenarLista(){
        listaOrdenacion = new ArrayList<Color>(); //limpieza lista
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
        rehacerArbol(true, mitad, lista, "n"); //rehace arbol a partir de la lista 
    }
    /**
     * imprime el arbol de colores en preorden
     * @param color
     */
    public void Imprimir(Color color){
        System.out.print(color.nombre);
        if (color.left != null){
            Imprimir(color.left);
        }
        if (color.right != null){
            Imprimir(color.right);
        } 
    }

    /**
     * rehace el arbol a partir de un dato ingresado como centro
     * @param raiz cabeza/inicio del arbol. Valor del medio
     * @param lista lista ya ordenada de los colores segun su nivel de uso
     * @param place posicion en la lista de colores
     * @error si corre, pero da malos resultados si no se mete el valor del medio.
     */
    public void rehacerArbol(boolean start, int place , Color[]lista, String direccion){
        if (start){
            raiz = lista[place];
        }else{
            if (place-1 >= 0 && direccion != "r"){
                lista[place].left = lista[place-1];
                rehacerArbol(false, place-1, lista, "l");
            }
            if (place+1 <= 5 && direccion != "l"){
                lista[place].right = lista[place+1];
                rehacerArbol(false, place+1, lista, "r");
            }
        }
        System.out.println("post cambio arbol");/// quitar 
        Imprimir(raiz); ///prueba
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

    /**
     * //cada vez que se rompe un cuadrito de suma a ese color 
     * @param sumado color al que se le sumara el uso
     * @param nombre color usado durante el combo
     * @raiz nodo central del arbol de Colores 
     */
    public void cambiarFrecuencia(String nombre){
        Color color = buscarColor(raiz, nombre);
        System.out.print(color.nombre);///
        color.combo ++;
        ordenarLista();
    }

    public int  getValorColor(String nombre){
        Color color = buscarColor(raiz, nombre);
        return color.combo;
    }
}



















