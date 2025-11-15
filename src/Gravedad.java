public class Gravedad {
    private String[][] mapaJuego;
    private int lineaVaciaEncontrada;
    public Gravedad(String[][] mapaRecivido){
        mapaJuego=mapaRecivido;
        lineaVaciaEncontrada=encontrarLineaVacia(19);
        if(lineaVaciaEncontrada>0){
            while(todasLasLineasDeArribaVacias(lineaVaciaEncontrada)==false){
                while(lineaVacia(lineaVaciaEncontrada,0)==true){
                    bajarLineas(lineaVaciaEncontrada);
                }
                lineaVaciaEncontrada=encontrarLineaVacia(19);
            }
        }
    }
    public String[][] getPostmapa(){
        return mapaJuego;
    }
    private int encontrarLineaVacia(int linea){
        if(linea==0){
            return 0;
        }else{
            if(lineaVacia(linea, 0)==true){
                return linea;
            }else{
                return encontrarLineaVacia(linea-1);
            }
        }
    }
    private boolean lineaVacia(int linea, int parteDeLaLinea){
        if(parteDeLaLinea==9){
            if(mapaJuego[linea][parteDeLaLinea].equals("-")){
                return true;
            }else{
                return false;
            }
        }else{
            if(mapaJuego[linea][parteDeLaLinea].equals("-")){
                return lineaVacia(linea, parteDeLaLinea+1);
            }else{
                return false;
            }
        }
    }
    private void bajarLineas(int lineaDondeSeEmpieza){
        if(lineaDondeSeEmpieza==0){
            //Se acabo la busqueda pq ya no tiene linea superior
        }else{
            if(lineaVacia(lineaDondeSeEmpieza-1,0)==false){
                for(int i = lineaDondeSeEmpieza; i > 0; i--){
                    for(int j = 0; j < mapaJuego[i].length; j++){
                        mapaJuego[i][j] = mapaJuego[i-1][j];
                    }
                }
                
                for(int j = 0; j < mapaJuego[0].length; j++){
                    mapaJuego[0][j] = "-";
                }
            }else{
                bajarLineas(lineaDondeSeEmpieza-1);
            }
        }
    }
    private boolean todasLasLineasDeArribaVacias(int linea){
        if(linea==0){
            if(lineaVacia(linea,0)==true){
                return true;
            }else{
                return false;
            }
        }else{
            if(lineaVacia(linea,0)==true){
                return todasLasLineasDeArribaVacias(linea-1);
            }else{
                return false;
            }
        }
    }

}

