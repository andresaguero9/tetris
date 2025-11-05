public class Pantalla {
    int puntaje;


    public Pantalla(){
        int puntaje = 0;
    }
    

    
    /**
     *  Actualiza el tablero en la terminal
     * 
     */
    public void imprimirMapaJuego(String[][] mapaJuego){
        System.out.println();
        for(int i=0; i<20; i++){
            for(int j=0; j<10; j++){
                System.out.print(" "+mapaJuego[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("PUNTAJE: " + puntaje);
    }


    public void actualizarPuntaje( int newPoints){
        puntaje += newPoints;
    }
   



}
