package edu.masanz.da.ut4.utilidades;

import edu.masanz.da.ut4.conf.Const;
import edu.masanz.da.ut4.modelo.Nivel;

public class Util {

    public static Nivel generarNivel(int n) {
        Nivel nivel = null;
        int idxDesde = 0;
        int idxHasta = Const.NIVELES.length();
        String txtBloque = "";
        if (n == 1) {
            idxHasta = Const.NIVELES.indexOf("---");
            txtBloque = Const.NIVELES.substring(idxDesde, idxHasta);
            System.out.println(txtBloque);
            String titulo = txtBloque.substring(txtBloque.indexOf("\n"));
            String txtNivel = txtBloque.substring(txtBloque.indexOf("\n")+1, txtBloque.length());
            nivel = new Nivel(titulo, txtNivel, n);
        } else {
            idxDesde = Const.NIVELES.indexOf("---");
            idxHasta = Const.NIVELES.indexOf("---", idxDesde + 3);
        }
        return nivel;
        //
//        String texto = Const.NIVELES;
//        String separador = "......\n";
//
//        int inicio = 0;
//        int fin = texto.indexOf(separador);
//
//        for (int i = 0; i < n; i++) {
//            inicio = fin + separador.length();
//        }
//
//        String bloque;
//
//        if (fin == -1) {
//            bloque = texto.substring(inicio);
//        } else {
//            bloque = texto.substring(inicio, fin);
//        }
//
//        int salto = bloque.indexOf("\n");
//        String titulo = bloque.substring(0, salto);
//        String tablero = bloque.substring(salto + 1);
//
//
//        return new Nivel(titulo, tablero, n);
    }

    public static int getTotalNiveles() {
        int numNiveles = 0;
        if (Const.NIVELES.isBlank()) {return 0;}
        int idxSeparador = Const.NIVELES.indexOf("---");
        if (idxSeparador == -1) {return 1;}
        numNiveles = 1;
        while (idxSeparador != -1) {
            idxSeparador = Const.NIVELES.indexOf("---", idxSeparador + 3);
            numNiveles++;
        }
        return numNiveles;
    }

    public static void main(String[] args) {
        int n = getTotalNiveles();
        System.out.println(n);
    }
}
