/**
 * Clase de manejo del juego
 * @author Andres, Bryan, Valeria
 * @version 2.0 */
import java.util.Scanner;
public class Tetris {
    private Scanner input;
    private String[][] mapaJuego;
    private boolean vivo;

Pantalla screen = new Pantalla();

    public Tetris(){
        mapaJuego = new String[20][10];
        llenarMapaJuego();
        vivo=true;
        while(vivo){ // no existe posibilidad de false aun ni combos ni limpieza de lineas
            Pieza piz = new Pieza(mapaJuego);
            mapaJuego = piz.getPiezainMapa();  //version mapa ya con pieza
            screen.imprimirMapaJuego(mapaJuego);
            Movimientos mov = new Movimientos(piz,mapaJuego);
            mapaJuego = mov.getPostmapa();
            System.out.print("cambio pieza");
            

        }


        if (!vivo){
            System.out.print("LOSS");
        }

        input.close();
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


    //chequeo calculo de puntos dependiendo del color
    //chequeo de 4 colores provoca combo y se borran las 4 filas 
    //chequeo de si puede seguir jugando aka no toque limite superior
    //chequeo linea llena borrar
     





}    
    
    
   