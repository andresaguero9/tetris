import java.util.Scanner;

public class Piezas {


    private String pedazo1;
    private String pedazo2;
    private String pedazo3;
    private String pedazo4;
    private int x1; private int y1;
    private int x2; private int y2;
    private int x3; private int y3;
    private int x4; private int y4;
    private int piezaElegida;
    String[][] mapaJuego;


    public Piezas(String[][] mapa){
        mapaJuego = mapa;
        
    }

  public String[][]  generarPieza(String[][] mapa){
    mapaJuego = mapa;
    piezaElegida=(int)(Math.random()*3);
    //piezaElegida=2;
    agregarPieza(piezaElegida);
    return mapaJuego;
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
     * @param pedazo1
     * @param pedazo2
     * @param pedazo3
     * @param pedazo4
     * @param mapaJuego matriz que cumple el rol del tablero en la terminal 
     * 
     * 
     * 
     * 
     */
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
            pedazo1=Extras.Azul+"I"+Extras.Reset; pedazo2="I"; pedazo3="I"; pedazo4="I";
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
    



    

}
