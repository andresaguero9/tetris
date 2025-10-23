import java.util.Scanner;
public class Tetris {
    private Scanner input;
    private String[][] mapaJuego;
    private String pedazo1;
    private String pedazo2;
    private String pedazo3;
    private String pedazo4;
    private int x1; private int y1;
    private int x2; private int y2;
    private int x3; private int y3;
    private int x4; private int y4;
    private boolean vivo;
    public Tetris(){
        mapaJuego = new String[20][10];
        llenarMapaJuego();
        vivo=true;
        while(vivo){
            int piezaElegida=(int)(Math.random()*7);
            agregarPieza(piezaElegida);
            imprimirMapaJuego();
            moverPieza();
        }
    }
    private void agregarPieza(int piezaElegida){
        if(piezaElegida==0){
            y1=0; x1=3; y2=0; x2=4; y3=0; x3=5; y4=1; x4=4;
            pedazo1="T"; pedazo2="T"; pedazo3="T"; pedazo4="T";
            mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
        }else if(piezaElegida==1){
            y1=0; x1=4; y2=0; x2=5; y3=1; x3=4; y4=1; x4=5;
            pedazo1="O"; pedazo2="O"; pedazo3="O"; pedazo4="O";
            mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
        }else if(piezaElegida==2){
            y1=0; x1=4; y2=1; x2=4; y3=2; x3=4; y4=3; x4=4;
            pedazo1="I"; pedazo2="I"; pedazo3="I"; pedazo4="I";
            mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
        }else if(piezaElegida==3){
            y1=0; x1=5; y2=1; x2=5; y3=2; x3=5; y4=2; x4=4;
            pedazo1="J"; pedazo2="J"; pedazo3="J"; pedazo4="J";
            mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
        }else if(piezaElegida==4){
            y1=0; x1=4; y2=1; x2=4; y3=2; x3=4; y4=2; x4=5;
            pedazo1="L"; pedazo2="L"; pedazo3="L"; pedazo4="L";
            mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
        }else if(piezaElegida==5){
            y1=0; x1=4; y2=1; x2=4; y3=1; x3=5; y4=2; x4=5;
            pedazo1="S"; pedazo2="S"; pedazo3="S"; pedazo4="S";
            mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
        }else if(piezaElegida==6){
            y1=0; x1=5; y2=1; x2=5; y3=1; x3=4; y4=2; x4=4;
            pedazo1="Z"; pedazo2="Z"; pedazo3="Z"; pedazo4="Z";
            mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
        }
    }
    private void imprimirMapaJuego(){
        for(int i=0; i<20; i++){
            for(int j=0; j<10; j++){
                System.out.print(" "+mapaJuego[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("      ");
    }
    private void llenarMapaJuego(){
        for(int i=0; i<20; i++){
            for(int j=0; j<10; j++){
                mapaJuego[i][j]="-";
            }
        }
    }
    private void moverPieza(){
        String inputU = "O";
        input = new Scanner(System.in);
        boolean todaviaSePuedeMover = true;
        while(todaviaSePuedeMover){
            if(y1==19 || y2==19 || y3==19 || y4==19){
                todaviaSePuedeMover=false;
            }else{
                mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
                if(!(mapaJuego[y1+1][x1].equals("-") && mapaJuego[y2+1][x2].equals("-") && mapaJuego[y3+1][x3].equals("-") && mapaJuego[y4+1][x4].equals("-"))){
                    todaviaSePuedeMover=false;
                }
            }
            mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
            inputU=input.nextLine();
            if(inputU.equals("a")){
                moverIzquierda();
            }else if(inputU.equals("s")){
                moverAbajo();
            }else if(inputU.equals("d")){
                moverDerecha();
            }
            if(y1<19 && y2<19 && y3<19 && y4<19){
                mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
                if(mapaJuego[y1+1][x1].equals("-") && mapaJuego[y2+1][x2].equals("-") && mapaJuego[y3+1][x3].equals("-") && mapaJuego[y4+1][x4].equals("-")){
                    todaviaSePuedeMover = true; 
                }  
                mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
            }
            imprimirMapaJuego();
        }
    }
    private void moverAbajo(){
        if(y1<19 && y2<19 && y3<19 && y4<19){
            mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
            if(mapaJuego[y1+1][x1].equals("-") && mapaJuego[y2+1][x2].equals("-") && mapaJuego[y3+1][x3].equals("-") && mapaJuego[y4+1][x4].equals("-")){
                y1+=1; y2+=1; y3+=1; y4+=1; 
                mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
            }else{
                mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
            }
        }
    }
    private void moverDerecha(){
        if(x1<9 && x2<9 && x3<9 && x4<9){
            mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
            if(mapaJuego[y1][x1+1].equals("-") && mapaJuego[y2][x2+1].equals("-") && mapaJuego[y3][x3+1].equals("-") && mapaJuego[y4][x4+1].equals("-")){
                x1+=1; x2+=1; x3+=1; x4+=1; 
                mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
            }else{
                mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
            }
        }
    }
    private void moverIzquierda(){
        if(x1>0 && x2>0 && x3>0 && x4>0){
            mapaJuego[y1][x1]="-"; mapaJuego[y2][x2]="-"; mapaJuego[y3][x3]="-"; mapaJuego[y4][x4]="-";
            if(mapaJuego[y1][x1-1].equals("-") && mapaJuego[y2][x2-1].equals("-") && mapaJuego[y3][x3-1].equals("-") && mapaJuego[y4][x4-1].equals("-")){
                x1-=1; x2-=1; x3-=1; x4-=1; 
                mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
            }else{
                mapaJuego[y1][x1]=pedazo1; mapaJuego[y2][x2]=pedazo2; mapaJuego[y3][x3]=pedazo3; mapaJuego[y4][x4]=pedazo4;
            }
        }
    }
}
