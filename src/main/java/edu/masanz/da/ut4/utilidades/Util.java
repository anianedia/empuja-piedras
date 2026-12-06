package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

public class Util {

    public static Nivel generarNivel(int n) {
        String texto = Const.NIVELES;
        String separador = "......\n";
        
        int inicio = 0;
        int fin = texto.indexOf(separador);

        for (int i = 0; i < n; i++) {
            inicio = fin + separador.length(); 
        }

        String bloque;

        if (fin == -1) {
            bloque = texto.substring(inicio);
        } else {
            bloque = texto.substring(inicio, fin);
        }

        int salto = bloque.indexOf("\n");
        String titulo = bloque.substring(0, salto);
        String tablero = bloque.substring(salto + 1);


        return new Nivel(titulo, tablero, n);
    }

    public static int getTotalNiveles() {
        return 0;
    }
}
