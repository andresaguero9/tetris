public class Puntaje {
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

    public Puntaje(){
        raiz = new Color("Rojo");
        raiz.left = new Color("Verde");
        raiz.left.left = new Color ("Azul");
        raiz.left.left.left = new Color ("Amarillo");
        raiz.left.left.left.left = new Color ("Morado");
         raiz.left.left.left.left = new Color ("Blanco");
    }

    public buscarColor(){
    }
    public agregarCombo(){
    }
    public copiarenLista(){
    }

    public ordenarLista(){
    }
   
}
