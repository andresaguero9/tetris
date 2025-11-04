/**
 * Clase de manejo del juego
 * @author Andres, Bryan, Valeria
 * @version 2.0 */
import java.util.Scanner;
public class Tetris {
    private Scanner input;
    private String[][] mapaJuego;
    private String[] pedazos;
    private int x1; private int y1;
    private int x2; private int y2;
    private int x3; private int y3;
    private int x4; private int y4;
    private boolean vivo;
    private int piezaElegida;




    public Tetris(){
        mapaJuego = new String[20][10];
        pedazos = new String[4];
        llenarMapaJuego();
        vivo=true;
        while(vivo){ // no existe posibilidad de false aun 
            piezaElegida=(int)(Math.random()*7);
            agregarPieza(piezaElegida);
            imprimirMapaJuego();
            moverPieza();

        }
    }

    public void Limpieza (){


        moverPieza();
    }





    /**
     * Funcion para generar  una pieza aleatoria en el tablero desde 7 tipos de piezas distintas de 4 pedazos cada uno.
     * @param piezaElegida  valor random que se recibe del constructor 
     * @param y1 posicion en columan 1 del pedazo.
     * @param y2 posicion en columan 2 del pedazo.
     * @param y3 posicion en columan 3 del pedazo.
     * @param y4 posicion en columan 4 del pedazo.
     * @param x1 posicion en fila 1 del pedazo.
     * @param x2 posicion en fila 2 del pedazo.
     * @param x3 posicion en fila 3 del pedazo.
     * @param x4 posicion en fila 4 del pedazo.
     * @param mapaJuego matriz que cumple el rol del tablero en la terminal 
     */
    private void agregarPieza(int piezaElegida){
        for(int i=0; i<4; i++){
            int colorPieza=(int)(Math.random()*5);
            switch (colorPieza){
                case 0:
                    pedazos[i]=Extras.Amarillo+"■"+Extras.Reset;
                    break;
                case 1:
                    pedazos[i]=Extras.Azul+"■"+Extras.Reset;
                    break;
                case 2:
                    pedazos[i]=Extras.Morado+"■"+Extras.Reset;
                    break;
                case 3:
                    pedazos[i]=Extras.Rojo+"■"+Extras.Reset;
                    break;
                case 4:
                    pedazos[i]=Extras.Verde+"■"+Extras.Reset;
                    break;
            }
        }

        if(piezaElegida==0){
            y1=0; x1=3; y2=0; x2=4; y3=0; x3=5; y4=1; x4=4;
            mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
        }else if(piezaElegida==1){
            y1=0; x1=4; y2=0; x2=5; y3=1; x3=4; y4=1; x4=5;
            mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
        }else if(piezaElegida==2){
            y1=0; x1=4; y2=1; x2=4; y3=2; x3=4; y4=3; x4=4;
            mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
        }else if(piezaElegida==3){
            y1=0; x1=5; y2=1; x2=5; y3=2; x3=5; y4=2; x4=4;
            mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
        }else if(piezaElegida==4){
            y1=0; x1=4; y2=1; x2=4; y3=2; x3=4; y4=2; x4=5;
            mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
        }else if(piezaElegida==5){
            y1=0; x1=4; y2=1; x2=4; y3=1; x3=5; y4=2; x4=5;
            mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
        }else if(piezaElegida==6){
            y1=0; x1=5; y2=1; x2=5; y3=1; x3=4; y4=2; x4=4;
            mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
        }
    }
    
    
    /**
     *  Actualiza el tablero en la terminal
     * 
     */
    private void imprimirMapaJuego(){
        for(int i=0; i<20; i++){
            for(int j=0; j<10; j++){
                System.out.print(" "+mapaJuego[i][j]+" ");
            }
            System.out.println();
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
     * Permite mover de distintas formas la pieza conforme cae en el tablero con WASD y ENTER hasta llegar a una restriccion
     * @param inputU input de teclas 
     * @param todaviaSePuedeMover  booleano que limita hasta donde esta permitido seguir moviendose
     */
    
    private void moverPieza(){
        String inputU = "O";
        input = new Scanner(System.in);
        boolean todaviaSePuedeMover = true;
        while(todaviaSePuedeMover){
            if(y1==19 || y2==19 || y3==19 || y4==19){//Revisa si llega abajo
                todaviaSePuedeMover=false;
            }else{
                mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";//Limpia los espacios para no revisarse a si mismo
                if(!(mapaJuego[y1+1][x1].equals("-") && mapaJuego[y2+1][x2].equals("-") && mapaJuego[y3+1][x3].equals("-") && mapaJuego[y4+1][x4].equals("-"))){//Revisa si hay una pieza abajo
                    todaviaSePuedeMover=false;
                }
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];//Lo pone como estaba
            }
            
            inputU=input.nextLine();
            if(inputU.toLowerCase().equals("a")){
                moverIzquierda();
            }else if(inputU.toLowerCase().equals("s")){
                moverAbajo();
            }else if(inputU.toLowerCase().equals("d")){
                moverDerecha();
            }else if(inputU.toLowerCase().equals("e")){  
                rotarDerecha();
            }else if(inputU.toLowerCase().equals("q")){
                rotarIzquierda();
            }
            else if(inputU.toLowerCase().equals("w")){
                moverArriba();
            }
            
            if(y1<19 && y2<19 && y3<19 && y4<19){
                mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
                if(mapaJuego[y1+1][x1].equals("-") && mapaJuego[y2+1][x2].equals("-") && mapaJuego[y3+1][x3].equals("-") && mapaJuego[y4+1][x4].equals("-")){
                    todaviaSePuedeMover = true; 
                }  
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
            } 
            imprimirMapaJuego();
        } 
    }
    
    
    
    /**
     * permite desplazarse hacia abajo con la pieza a menos que algun espacio abajo no este libre
     * 
     */
    private void moverAbajo(){
        if(y1<19 && y2<19 && y3<19 && y4<19){
            mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
            if(mapaJuego[y1+1][x1].equals("-") && mapaJuego[y2+1][x2].equals("-") && mapaJuego[y3+1][x3].equals("-") && mapaJuego[y4+1][x4].equals("-")){
                y1+=1; y2+=1; y3+=1; y4+=1; 
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
            }
        }
    }
    
    
    
    
    /**
     * permite desplazarse hacia la derecha con la pieza a menos que algun espacio de los 4 no este disponible
     * 
     */
    private void moverDerecha(){
        if(x1<9 && x2<9 && x3<9 && x4<9){
            mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
            if(mapaJuego[y1][x1+1].equals("-") && mapaJuego[y2][x2+1].equals("-") && mapaJuego[y3][x3+1].equals("-") && mapaJuego[y4][x4+1].equals("-")){
                x1+=1; x2+=1; x3+=1; x4+=1; 
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
            }
        }
    }




      /**
     * permite desplazarse hacia la izquierda  con la pieza a menos que algun espacio de los no este libre
     * 
     */
    private void moverIzquierda(){
        if(x1>0 && x2>0 && x3>0 && x4>0){
            mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
            if(mapaJuego[y1][x1-1].equals("-") && mapaJuego[y2][x2-1].equals("-") && mapaJuego[y3][x3-1].equals("-") && mapaJuego[y4][x4-1].equals("-")){
                x1-=1; x2-=1; x3-=1; x4-=1; 
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
            }
        }
    }
    
    
    
    // tetris en teoria no permite mover hacia arriba. De todas formas como esta sumandole a la y no va hacia abajo?
    private void moverArriba(){
        if(y1>0 && y2>0 && y3>0 && y4>0){
            mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
            if(mapaJuego[y1-1][x1].equals("-") && mapaJuego[y2-1][x2].equals("-") && mapaJuego[y3-1][x3].equals("-") && mapaJuego[y4-1][x4].equals("-")){
                y1-=1; y2-=1; y3-=1; y4-=1; 
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
            }
        }
    }
    
    private void rotarDerecha(){
        if(piezaElegida!=2){
            if(y2>0 && y2<19 && x2>0 && x2<9){
                if(sePuedeRotarR(x1,y1)&&sePuedeRotarR(x3,y3)&&sePuedeRotarR(x4,y4)){
                    rotarOrillasR();
                    rotarEsquinasR();
                }
            }
        //rotar la pieza I    
        }else{
            if (sePuedeRotarIR(x1, y1, x4, y4)){

                mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";

                if(x4==x2 && y4==y2+2){ //vertical hacia abajo
                    y1+=1; x1+=1;
                    y3-=1; x3-=1;
                    y4-=2; x4-=2;
                }else if(x4==x2-2 && y4==y2){ //horizontal hacia la izquierda
                    y1+=1; x1-=1;
                    y3-=1; x3+=1;
                    y4-=2; x4+=2;
                }else if(x4==x2 && y4==y2-2){ //vertical hacia arriba
                    y1-=1; x1-=1;
                    y3+=1; x3+=1;
                    y4+=2; x4+=2;
                }else if(x4==x2+2 && y4==y2){ //horizontal hacia la derecha
                    y1-=1; x1+=1;
                    y3+=1; x3-=1;
                    y4+=2; x4-=2;
                }
            }

        mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
        }
        
    }

    private void rotarIzquierda(){
        if(piezaElegida!=2){
            if(y2>0 && y2<19 && x2>0 && x2<9){
                if(sePuedeRotarL(x1,y1)&&sePuedeRotarL(x3,y3)&&sePuedeRotarL(x4,y4)){
                    rotarOrillasL();
                    rotarEsquinasL();
                }
            }
        //rotar la pieza I    
        }else{
            if (sePuedeRotarIL(x1, y1, x4, y4)){

                mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";

                if(x4==x2 && y4==y2+2){ //vertical hacia abajo
                    y1+=1; x1-=1;
                    y3-=1; x3+=1;
                    y4-=2; x4+=2;
                }else if(x4==x2-2 && y4==y2){ //horizontal hacia la izquierda
                    y1-=1; x1-=1;
                    y3+=1; x3+=1;
                    y4+=2; x4+=2;
                }else if(x4==x2 && y4==y2-2){ //vertical hacia arriba
                    y1-=1; x1+=1;
                    y3+=1; x3-=1;
                    y4+=2; x4-=2;
                }else if(x4==x2+2 && y4==y2){ //horizontal hacia la derecha
                    y1+=1; x1+=1;
                    y3-=1; x3-=1;
                    y4-=2; x4-=2;
                }
            }

        mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
        }
        
    }

    private void rotarOrillasR(){
        mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
        if(x1==x2 && y1==y2-1){//esta arriba del centro
            y1+=1; x1+=1;
        }else if(x1==x2+1 && y1==y2){//esta a la derecha del centro
            y1+=1; x1-=1;
        }else if(x1==x2 && y1==y2+1){//esta abajo del centro
            y1-=1; x1-=1;
        }else if(x1==x2-1 && y1==y2){//esta a la izquierda del centro
            y1-=1; x1+=1;
        }
        if(x3==x2 && y3==y2-1){//esta arriba del centro
            y3+=1; x3+=1;
        }else if(x3==x2+1 && y3==y2){//esta a la derecha del centro
            y3+=1; x3-=1;
        }else if(x3==x2 && y3==y2+1){//esta abajo del centro
            y3-=1; x3-=1;
        }else if(x3==x2-1 && y3==y2){//esta a la izquierda del centro
            y3-=1; x3+=1;
        }
        if(x4==x2 && y4==y2-1){//esta arriba del centro
            y4+=1; x4+=1;
        }else if(x4==x2+1 && y4==y2){//esta a la derecha del centro
            y4+=1; x4-=1;
        }else if(x4==x2 && y4==y2+1){//esta abajo del centro
            y4-=1; x4-=1;
        }else if(x4==x2-1 && y4==y2){//esta a la izquierda del centro
            y4-=1; x4+=1;
        }
        mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
    }

    private void rotarOrillasL(){
        mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
        if(x1==x2 && y1==y2-1){//esta arriba del centro
            y1+=1; x1-=1;
        }else if(x1==x2+1 && y1==y2){//esta a la derecha del centro
            y1-=1; x1-=1;
        }else if(x1==x2 && y1==y2+1){//esta abajo del centro
            y1-=1; x1+=1;
        }else if(x1==x2-1 && y1==y2){//esta a la izquierda del centro
            y1+=1; x1+=1;
        }
        if(x3==x2 && y3==y2-1){//esta arriba del centro
            y3+=1; x3-=1;
        }else if(x3==x2+1 && y3==y2){//esta a la derecha del centro
            y3-=1; x3-=1;
        }else if(x3==x2 && y3==y2+1){//esta abajo del centro
            y3-=1; x3+=1;
        }else if(x3==x2-1 && y3==y2){//esta a la izquierda del centro
            y3+=1; x3+=1;
        }
        if(x4==x2 && y4==y2-1){//esta arriba del centro
            y4+=1; x4-=1;
        }else if(x4==x2+1 && y4==y2){//esta a la derecha del centro
            y4-=1; x4-=1;
        }else if(x4==x2 && y4==y2+1){//esta abajo del centro
            y4-=1; x4+=1;
        }else if(x4==x2-1 && y4==y2){//esta a la izquierda del centro
            y4+=1; x4+=1;
        }
        mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
    }

    private void rotarEsquinasR(){
        mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
        if(x1==x2-1 && y1==y2-1){//esta arriba y a la izquierda del centro
            x1+=2;
        }else if(x1==x2+1 && y1==y2-1){//esta arriba y a la derecha del centro
            y1+=2;
        }else if(x1==x2+1 && y1==y2+1){//esta abajo y a la derecha del centro
            x1-=2;
        }else if(x1==x2-1 && y1==y2+1){//esta abajo y a la izquierda del centro
            y1-=2;
        }
        if(x3==x2-1 && y3==y2-1){//esta arriba y a la izquierda del centro
            x3+=2;
        }else if(x3==x2+1 && y3==y2-1){//esta arriba y a la derecha del centro
            y3+=2;
        }else if(x3==x2+1 && y3==y2+1){//esta abajo y a la derecha del centro
            x3-=2;
        }else if(x3==x2-1 && y3==y2+1){//esta abajo y a la izquierda del centro
            y3-=2;
        }
        if(x4==x2-1 && y4==y2-1){//esta arriba y a la izquierda del centro
            x4+=2;
        }else if(x4==x2+1 && y4==y2-1){//esta arriba y a la derecha del centro
            y4+=2;
        }else if(x4==x2+1 && y4==y2+1){//esta abajo y a la derecha del centro
            x4-=2;
        }else if(x4==x2-1 && y4==y2+1){//esta abajo y a la izquierda del centro
            y4-=2;
        }
        mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
    }
    private void rotarEsquinasL(){
        mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
        if(x1==x2-1 && y1==y2-1){//esta arriba y a la izquierda del centro
            y1+=2;
        }else if(x1==x2+1 && y1==y2-1){//esta arriba y a la derecha del centro
            x1-=2;
        }else if(x1==x2+1 && y1==y2+1){//esta abajo y a la derecha del centro
            y1-=2;
        }else if(x1==x2-1 && y1==y2+1){//esta abajo y a la izquierda del centro
            x1+=2;
        }
        if(x3==x2-1 && y3==y2-1){//esta arriba y a la izquierda del centro
            y3+=2;
        }else if(x3==x2+1 && y3==y2-1){//esta arriba y a la derecha del centro
            x3-=2;
        }else if(x3==x2+1 && y3==y2+1){//esta abajo y a la derecha del centro
            y3-=2;
        }else if(x3==x2-1 && y3==y2+1){//esta abajo y a la izquierda del centro
            x3+=2;
        }
        if(x4==x2-1 && y4==y2-1){//esta arriba y a la izquierda del centro
            y4+=2;
        }else if(x4==x2+1 && y4==y2-1){//esta arriba y a la derecha del centro
            x4-=2;
        }else if(x4==x2+1 && y4==y2+1){//esta abajo y a la derecha del centro
            y4-=2;
        }else if(x4==x2-1 && y4==y2+1){//esta abajo y a la izquierda del centro
            x4+=2;
        }
        mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
    }
    private boolean sePuedeRotarR(int x, int y){
        mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
        if(x==x2 && y==y2-1){//esta arriba del centro
            if(mapaJuego[y+1][x+1].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2+1 && y==y2){//esta a la derecha del centro
            if(mapaJuego[y+1][x-1].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2 && y==y2+1){//esta abajo del centro
            if(mapaJuego[y-1][x-1].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2-1 && y==y2){//esta a la izquierda del centro
            if(mapaJuego[y-1][x+1].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2-1 && y==y2-1){//esta arriba y a la izquierda del centro
            if(mapaJuego[y][x+2].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2+1 && y==y2-1){//esta arriba y a la derecha del centro
            if(mapaJuego[y+2][x].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2+1 && y==y2+1){//esta abajo y a la derecha del centro
            if(mapaJuego[y][x-2].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2-1 && y==y2+1){//esta abajo y a la izquierda del centro
            if(mapaJuego[y-2][x].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else{
            mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
            return false;
        }
    }
    private boolean sePuedeRotarL(int x, int y){
        mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
        if(x==x2 && y==y2-1){//esta arriba del centro
            if(mapaJuego[y+1][x-1].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2+1 && y==y2){//esta a la derecha del centro
            if(mapaJuego[y-1][x-1].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2 && y==y2+1){//esta abajo del centro
            if(mapaJuego[y-1][x+1].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2-1 && y==y2){//esta a la izquierda del centro
            if(mapaJuego[y+1][x+1].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2-1 && y==y2-1){//esta arriba y a la izquierda del centro
            if(mapaJuego[y+2][x].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2+1 && y==y2-1){//esta arriba y a la derecha del centro
            if(mapaJuego[y][x-2].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2+1 && y==y2+1){//esta abajo y a la derecha del centro
            if(mapaJuego[y-2][x].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else if(x==x2-1 && y==y2+1){//esta abajo y a la izquierda del centro
            if(mapaJuego[y][x+2].equals("-")){
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return true;
            }else{
                mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
                return false;
            }
        }else{
            mapaJuego[y1][x1]=pedazos[0]; mapaJuego[y2][x2]=pedazos[1]; mapaJuego[y3][x3]=pedazos[2]; mapaJuego[y4][x4]=pedazos[3];
            return false;
        }
    }

    public boolean sePuedeRotarIR(int x1, int y1, int x4, int y4){
        mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
        //Vertical hacia abajo
        if(x4==x2 && y4==y2+2 && 
        //limites
         x2 > 1 && x2 < 9 && 
         //obstruccion
         mapaJuego[y1+1][x1+1].equals("-") && mapaJuego[y3-1][x3-1].equals("-") &&
         mapaJuego[y4-2][x4-2].equals("-")){ return true; } 

        //Horizontal hacia la izquierda
        else if(x4==x2-2 && y4==y2 && 
        //limites
        y2 > 1 && y2 < 19 &&
        //obstruccion
        mapaJuego[y1+1][x1-1].equals("-") && mapaJuego[y3-1][x3+1].equals("-") && 
        mapaJuego[y4-2][x4+2].equals("-")){ return true; } 
           
        //Vertical hacia arriba
        else if(x4==x2 && y4==y2-2 &&
        //limites
        x2 < 8 && x2 > 0 && 
        //obstruccion
        mapaJuego[y1-1][x1-1].equals("-") && mapaJuego[y3+1][x3+1].equals("-")
        && mapaJuego[y4+2][x4+2].equals("-")){ return true; } 
        //Horizontal hacia la derecha
        else if(x4==x2+2 && y4==y2 && 
        //limites
        y2 < 18 && y2 > 0 
        //obstruccion
        && mapaJuego[y1-1][x1+1].equals("-") && mapaJuego[y3+1][x3-1].equals("-")
        && mapaJuego[y4+2][x4-2].equals("-")){ return true; } 
        else {
            return false;
        }

       
    }

    public boolean sePuedeRotarIL(int x1, int y1, int x4, int y4){
        mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
        //Vertical hacia abajo
        if(x4==x2 && y4==y2+2 && 
        //limites
         x2 > 0 && x2 < 8 && 
         //obstruccion
         mapaJuego[y1+1][x1-1].equals("-") && mapaJuego[y3-1][x3+1].equals("-") && 
         mapaJuego[y4-2][x4+2].equals("-")){ return true; } 

        //Horizontal hacia la izquierda
        else if(x4==x2-2 && y4==y2 && 
        //limites
        y2 > 0 && y2 < 18 &&
        //obstruccion
        mapaJuego[y1-1][x1-1].equals("-") && mapaJuego[y3+1][x3+1].equals("-") && 
        mapaJuego[y4+2][x4+2].equals("-")){ return true; } 
           
        //Vertical hacia arriba
        else if(x4==x2 && y4==y2-2 &&
        //limites
        x2 < 9 && x2 > 1 && 
        //obstruccion
        mapaJuego[y1-1][x1+1].equals("-") && mapaJuego[y3+1][x3-1].equals("-") && 
        mapaJuego[y4+2][x4-2].equals("-")){ return true; } 
           
        //Horizontal hacia la derecha
        else if(x4==x2+2 && y4==y2 && 
        //limites
        y2 < 19 && y2 > 1 && 
        //obstruccion
        mapaJuego[y1+1][x1+1].equals("-") && mapaJuego[y3-1][x3-1].equals("-") && 
        mapaJuego[y4-2][x4-2].equals("-")){ return true; } 
        else {
            return false;
        }
        
    }

}

