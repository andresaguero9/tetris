/**
 * Clase de manejo del juego
 * @author Andres, Bryan, Valeria
 * @version 2.0 */
import java.util.Scanner;
public class Tetris {
    private Scanner input;
    private String[][] mapaJuego;
    private boolean vivo;
    

PantalladeJuego screen = new PantalladeJuego();
ComboColores combos = new ComboColores();

    public Tetris(){
        mapaJuego = new String[20][10];
        llenarMapaJuego();
        vivo=true;
        while(vivo){ 
            System.out.print("ciclo nuevo");//// quitar luego
            Pieza piz = new Pieza(mapaJuego);
            mapaJuego = piz.getPiezainMapa();  //version mapa ya con pieza
            screen.imprimirMapaJuego(mapaJuego);
            Movimientos mov = new Movimientos(piz,mapaJuego, screen);
            mapaJuego = mov.getPostmapa();
            screen.imprimirMapaJuego(mapaJuego);
            System.out.print("salio de movimientos");//// quitar luego
            //vivo = looseGame();
            piz = null;
            mov = null;

        }


        if (!vivo){
            System.out.print("LOSS");
        }

      
    }


   
   /**
    *  Limpia completamente el tablero de piezas
    */
    private void llenarMapaJuego(){
        for(int i=0; i<20; i++){
            for(int j=0; j<10; j++){
                mapaJuego[i][j]="-";
            }
        }
    }



























   


    //FALTA PROBAR
    /**
     * chequea si las piezas han tocado el limite superior
     * @return booleano de si toco techo de matrizF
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
     * @error no funciona bien si no comienza en la izquierda maxima
     */
    public boolean chequeoLineaRomper(int y, int x){
        if ( mapaJuego[y+1][x] == null){
            return true;
           
        }else if ( mapaJuego [y+1][x] != null && mapaJuego [y+1][x] != "-"){
            return chequeoLineaRomper(y+1, x);
        }
        return false;
     }
    



  
/**
 * especificamente borra una linea completa
 * ex: [1,2] borra todos los espacios de las filas 1 y 2 de la matriz
 *
 */ 
    public void limpiarLinea(int y){ 
            for (int i = 0; i <10; i++){
                mapaJuego[y][i] = "-";
            }
    }
    


     /**
      * Va elemento por elemento en una fila llena agregando el uso del color al arbol
      @param color color de ese elemento de linea en especifico
      */
    public void agregarUsoColoresLinea(int y, int x){
            String color = colorPedazo (y, x);
            combos.cambiarFrecuencia(color);
            
       if ( mapaJuego [y+1][x] != null && mapaJuego [y+1][x] != "-"){
             agregarUsoColoresLinea(y+1, x);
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
    public String hallarColorDominante(int y, int x){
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





    //funcion para bajar lineas superirores restantes despues de borrar 


  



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

         public void Puntos(int[] lineas, int x){
            int puntajeTotal = 0;
            int combo = 1;
            String racha = hallarColorDominante(lineas[0],x); //lista debe estar ordenada de abajo para arriba
            String coloractual;
            for (int y : lineas){
                int puntos = 0;
                agregarUsoColoresLinea(y, x); //agrega al arbol los usos de linea entera
                for (int j = 0; j < 10; j++){ // suma los puntajes por cada color en la linea
                    String colorpedazo = colorPedazo(y,x);
                    int puntosColor = combos.getValorColor(colorpedazo);
                    puntos += puntosColor;
                }
                coloractual = hallarColorDominante(y,x);
                if (racha == coloractual){
                    combo++;
                }else{
                    racha = coloractual;
                    combo = 1;
                }
                puntajeTotal += puntos;
            }
                screen.setPuntaje(puntajeTotal*combo);
                




                //limpiarLinea(y);//linea en epecifico
                //screen.setPuntaje(puntos);
            }



        







}


    
   