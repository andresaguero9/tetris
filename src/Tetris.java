/**
 * Clase de manejo del juego
 * @author Andres, Bryan, Valeria
 * @version 2.0 */
public class Tetris {
    private String[][] mapaJuego;
    private boolean vivo;
    private boolean ganar;
    PantalladeJuego screen;
    ComboColores combos;
 

    public Tetris(){
        screen = new PantalladeJuego();
        combos = new ComboColores();
        mapaJuego = new String[20][10];
        llenarMapaJuego();
        vivo=true;
        ganar = false;

        while(vivo == true && ganar == false){ 
            Pieza piz = new Pieza(mapaJuego);
            mapaJuego = piz.getPiezainMapa();  //version mapa ya con pieza
            screen.imprimirMapaJuego(mapaJuego);
            Movimientos mov = new Movimientos(piz,mapaJuego, screen);
            mapaJuego = mov.getPostmapa();
            piz = null;
            mov = null;;
            ChequeoMatrizLineaLlena();
            Gravedad grav = new Gravedad(mapaJuego);
            mapaJuego = grav.getPostmapa();
            screen.imprimirMapaJuego(mapaJuego);
            vivo = !looseGame();
        }


        if (!vivo){
            System.out.print("Ha perdido.");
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







    /**
     * chequea si las piezas han tocado el limite superior
     * @param collusion dice si existe una colision entre el techo y la montana de piezas
     * @chequeo verifica si una columan en especifico esta llena
     * @return booleano de si toco techo de matriz
     */

    public boolean looseGame(){ 
        boolean collusion = false;
        for (int i = 0; i < 10 ; i++){
            boolean chequeo = chequeoColumnas(0,i);
            if (chequeo == true){
                collusion = true;
            }
        }
        return collusion;  
    }


    /**
     * Chequea si una columna en especifico esta llena
     * @return true si esta llena
     * @error columna y debe siempre comenzar con un 0 introducido.
     */
    public boolean chequeoColumnas(int y, int x){
        if (mapaJuego[y][x] !=  "-"){
                if (y == 19){
                     return true;
                } else if (mapaJuego[y+1][x] != "-" && y+1 < 20){
                return chequeoColumnas(y+1, x);
                 }else{
                     return false;
                 }
        }else{
            return false;
        }
        
    }
    



    public int[] ColoresColumna(int x){
        String colorRacha = "";
        int[] listaCombo = new int[4];
        int[] listaFinal = null;
        int contador = 0;
        for (int i = 19 ; i >= 0; i --){
            if( !mapaJuego[i][x].equals("-")){
                 String colorActual = colorPedazo(i,x);
                if (colorRacha.equals(colorActual)){
                    contador++;
                    listaCombo[contador] = i;
                    if (contador >= 3){
                        listaFinal = listaCombo;
                        break;
                    }
                }else{
                    colorRacha = colorActual;
                    listaCombo = null;
                    listaCombo = new int[4];
                    contador = 0;
                    listaCombo[contador] = i;
                }
            }
        
        }
        return listaFinal;
    }


    /**
     * Chequea una linea entera especifica iniciando en la izquierda
     * @return booleano que te dice si esta full llena la linea
     * @error no funciona bien si no comienza en la izquierda maxima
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
    


     public void ChequeoMatrizLineaLlena(){
        boolean huboCambio = false;
        for (int i = 19; i > 0; i--){ //cada fila
            if (chequeoLineaRomper(i,0)){ //suma puntos y rompe fila si es verdad
                int[] lineas = new int[1];
                lineas[0] = i;
                Puntos(lineas);
                huboCambio = true;
            }
        }
        boolean huboCambio2 = false;
        for (int i = 0; i < mapaJuego[0].length ; i++){
            int[] columnas = ColoresColumna(i);
            if (columnas != null){
                Puntos(columnas);
                huboCambio2 = true;
            }
        } 
        if (huboCambio == true || huboCambio2 == true){
            combos.ordenar(); 
        }
    }





  
/**
 * especificamente borra una linea completa
 * ex: [1,2] borra todos los espacios de las filas 1 y 2 de la matriz
 *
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
      @param color color de ese elemento de linea en especifico
      @error al iniciar, debe comenzar con el espacio 0 de la fila
      */
    public void agregarUsoColoresLinea(int y){
        for ( int i = 0; i < 10 ; i++){
            if (!mapaJuego[y][i].equals("-")){
                String color = colorPedazo (y, i);
                 combos.cambiarFrecuencia(color);
            }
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
        for (int i = 0; i < 10; i++){
            String color = colorPedazo(y,i);
            if ("Amarillo".equals(color)){
                amarillo++;
            }else if ("Azul".equals(color)){
                azul++;
            }else if ("Morado".equals(color)){
                morado++;
            }else if ("Rojo".equals(color)){
                rojo++;
            }else if ("Verde".equals(color)){
                verde++;
            }
        }
        int [] listaColores =  { amarillo, azul,  morado, rojo, verde};
        String[] listaColoresNombres = {"Amarillo", "Azul","Morado", "Rojo", "Verde"};
        int dominante = 0;
        for (int j = 1; j < listaColores.length; j++){
            if (listaColores[j] > listaColores[dominante]){
                dominante = j;
            }
        }
        return listaColoresNombres[dominante];
        
    }

        /**
         * Funcion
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
                        if (colorpedazo != null && !colorpedazo.equals("")){
                            int puntosColor = combos.getValorColor(colorpedazo);
                            puntos += puntosColor;
                        }
                }
                coloractual = hallarColorDominante(y);
                    if (racha.equals(coloractual)){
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


    
   