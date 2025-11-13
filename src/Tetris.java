/**
 * Clase de manejo del juego
 * @author Andres, Bryan, Valeria
 * @version 2.0 
 */
import java.util.Scanner;
public class Tetris {
    private Scanner input;
    private String[][] mapaJuego;
    private boolean vivo;
    private PantalladeJuego screen;
    private ComboColores combos;
 

    public Tetris(){
        screen = new PantalladeJuego();
        combos = new ComboColores();
        mapaJuego = new String[20][10];
        llenarMapaJuego();
        vivo=true;
        while(vivo){ 
            Pieza piz = new Pieza(mapaJuego);
            mapaJuego = piz.getPiezainMapa();  //version mapa ya con pieza
            screen.imprimirMapaJuego(mapaJuego);
            Movimientos mov = new Movimientos(piz,mapaJuego, screen);
            mapaJuego = mov.getPostmapa();
            piz = null;
            mov = null;
            ChequeoMatrizLineaLlena();
            Gravedad grav = new Gravedad(mapaJuego);
            mapaJuego = grav.getPostmapa();
            screen.imprimirMapaJuego(mapaJuego);
        }


        if (!vivo){
            System.out.print("LOSS");
        }

      
    }


   
   /**
    *  Limpia completamente el tablero de piezas, lo llena de "-" que son espacios vacios
    */
    private void llenarMapaJuego(){
        for(int i=0; i<20; i++){
            for(int j=0; j<10; j++){
                mapaJuego[i][j]="-";
            }
        }
    }



























   


    
    /**
     * revisa si la fila de arriba esta vacia o no
     * @return booleano que indica si hay algo en la fila de arriba
     */

    public boolean looseGame(){ /// que no pare al generar nueva pieza 
        boolean collusion = false;
        for (int i = 0; i < 10 ; i++){
            if (mapaJuego[0][i] != "-"){
                collusion = false;
            }
        }
        return collusion;  
    }

    




    /**
     * Chequea una linea entera especifica iniciando en la izquierda
     * @return booleano que te dice si esta full llena la linea
     * @throws <Error> no funciona como se espera si no se empieza desde la posicion mas a la izquierda de la fila
     */
    public boolean chequeoLineaRomper(int y, int x){
        if ( x+1  >= 10){
            return true;
           
        }else if ( x+1 < 10 && mapaJuego [y][x+1] != "-"){
            return chequeoLineaRomper(y, x+1);
        }else{
            return false;
        }
    }
    

    /**
     * Asigna los puntos correspondientes por cada linea que se rompio (las lineas que se rompieron de forma tradicionas, es decir al llenar la fila)
     * Ademas, revisa todas las lineas del tablero
     */
    public void ChequeoMatrizLineaLlena(){
        for (int i = 19; i > 0; i--){ //cada fila
            if (chequeoLineaRomper(i,0)){//suma puntos y rompe fila si es verdad
                int[] lineas = new int[1];
                lineas[0] = i;
                Puntos(lineas);
            }
        }
    }




  
    /**
     * borra una linea completa especifica, o varias
     * @param lineas lista que contiene las referencias(los numeros que represesentan) de todas las lineas que deben ser borradas
     */ 
     public void limpiarLineas(int[] lineas){ 
        for ( int x : lineas ){
            for (int i = 0; i < mapaJuego[x].length; i++){
                mapaJuego[x][i] = "-";
            }
        }
    }
    
    


    /**
     * Va elemento por elemento en una fila llena agregando el uso del color al arbol
     * @param color color de ese elemento de linea en especifico
     * @error al iniciar, debe comenzar con el espacio 0 de la fila
     */
    public void agregarUsoColoresLinea(int y){
        for ( int i = 0; i < 10 ; i++){
            String color = colorPedazo (y, i);
            combos.cambiarFrecuencia(color);
    }

     }

    /**
     * chequea color del pedazo y lo devuleve
     * @return color del pedazo en formato String
     */
    public String colorPedazo(int y, int x){
          String color = "";
        if (mapaJuego[y][x].contains(Extras.Amarillo)){
            color = "Amarillo";
        }else if  (mapaJuego[y][x].contains(Extras.Azul)){
            color = "Azul";
        }else if  (mapaJuego[y][x].contains(Extras.Morado)){
            color = "Morado";
        }else if  (mapaJuego[y][x].contains(Extras.Rojo)){
            color = "Rojo";
        }else if  (mapaJuego[y][x].contains(Extras.Verde)){
            color = "Verde";
        }
        return color;
    }

    /**
     * cuenta cantidad de cada color en una linea y dice cual es el mayor;
     * @param listaColores guarda la info numerica de cada uso de color
     * @param listaColoresNombres guarda los nombres de cada color y tiene relacion == posicion con listaColores
     * @return string con color dominante de esa linea
     */
    public String hallarColorDominante(int y){
        int rojo = 0; int azul = 0; int amarillo = 0; int morado = 0; int verde = 0;
        int [] listaColores =  { amarillo, azul,  morado, rojo, verde};
        String[] listaColoresNombres = {"Amarillo", "Azul","Morado", "Rojo", "Verde"};
        int dominante = -1;
        for (int i = 0; i < 10; i++){ 
            String color = colorPedazo(y,i);
            if ( color == "Amarillo"){
                amarillo++;
            }else if (color == "Azul"){
                azul++;
            }else if ( color == "Morado"){
                morado++;
            }else if (color == "Rojo"){
                rojo++;
            }else if (color == "Verde"){
                verde++;
            }
        }
        for (int j = 0; j < 5; j++){
            if (listaColores[j] >= dominante ){
                dominante = j;
            }
        }
       return listaColoresNombres[dominante];
        
    }





    


  



    //resumen:
    //chequeoLineaRomper == true si linea esta llena
    //limpiarLineas == limpia todas las linea en una lista  de x recibida 
    //agregarUsoColoresLinea == va elemento por elemento en una linea sumando uso a cada color
    //colorPedazo == devuleve String color de linea
    //hallarColorDominante == da ese dato de una linea en especifico



    //public int calcularPuntos(String nombre){
    //inicio
    //combo = 1
    //rompe linea
    //agregar frecuencia a cada color
    //suma las frecuancias de los colores existemtes en esa fila   
    //chequea color dominante de cada linea abajo hacia arriba
    //get puntaje  (suma x combo)  //screen.actualizarPuntaje();
    //posterior
     //rompe linea
    //agregar frecuencia a cada color
    //suma las frecuancias de los colores existemtes en esa fila 
    //chequea color dominante de cada linea abajo hacia arriba
    //calcula dano:
    // si color dominante es igual al anteriro, combo ++1 
    // sino combo regresa = 1
    // suma x combo
    
    // suma total de todas las sumas y lo mete al puntaje 

    /**
     * Recive las lineas que se rompieron y asigna los puntos correspondientes y asigna los valores correspoondientes de combo
     * @param lineas
     */
    public void Puntos(int[] lineas){
        int puntajeTotal = 0;
        int combo = 1;
        String racha = "";
        String coloractual;
        for (int y : lineas){
            int puntos = 0;
            agregarUsoColoresLinea(y); //agrega al arbol los usos de linea entera
            for (int j = 0; j < 10; j++){ // suma los puntajes por cada color en la linea
                String colorpedazo = colorPedazo(y,j);
                int puntosColor = combos.getValorColor(colorpedazo);
                puntos += puntosColor;
            }
            coloractual = hallarColorDominante(y);
            if (racha == coloractual){
                combo++;
            }else{
                racha = coloractual;
                combo = 1;
            }
            puntajeTotal += puntos;
        }
        screen.setPuntaje(puntajeTotal*combo);
        limpiarLineas(lineas);
    }



        







}


    
   