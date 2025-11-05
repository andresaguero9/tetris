import java.util.ArrayList;
public class ComboColores {
    private class Color{
        public int combo;
        public String nombre;
        public Color left;
        public Color right;

        public Color(){
            combo = 1;
            nombre = "Root";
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



    /*
     * Busca en el arbol un color especifico
     * @param temp Nodo en el arbol actual
     * @param found Nodo que se busca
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


    //INCOMPLETO
      public void ordenarLista(){
        listaOrdenacion = null;
        ArrayList <Color> listaOrdenacion = new ArrayList<>(); //limpieza lista
        copiarenLista(raiz);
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
        // rehacer arbol con lista Recursivo??

    }
   ////INCOMPLETO
    public void rehacerArbol(){
    }



    /**
     * Crea Arraylist de los nodos del arbol Colores.
     * @param listaOrdenacion lista donde se copiaran los elementos
     */
    public void copiarenLista(Color color){ 
        listaOrdenacion.add(color);
        if (color.left != null){
            copiarenLista(color.left);
        }
        if (color.right != null){
            copiarenLista(color.right);
        }
    }

   
   
}
