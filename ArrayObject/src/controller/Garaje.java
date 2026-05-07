package controller;

public class Garaje {
    //propiedades de metodos que no tienen realidad
    private Object[][] listaCoches;//null
    private double acumulado;//0.0


    //Constructor:

    public Garaje() {
        listaCoches = new Object[5][6];

    }

    private Object[] estaCoche(String matricula) {

        for (Object[] coche : listaCoches) {
            if (coche[0] != null && coche[0].equals(matricula)) {
                return coche;
            }


        }

        return null;
    }

    public void admitirCoche(String matricula, String marca, String modelo, int cv, String averia) {
        listaCoches[0] = new Object[]{matricula, marca, modelo, cv, 0.0, averia};

        // no se pueden admitir coches que esten en el garaje
        // NO SE PUEDE ADMITIR UN COCHE CON UAN MATRICULA DUPLICADA


        int huecosLlenos = 0;
        Object[] cocheBusacado = estaCoche(matricula);

        for (int i = 0; i < listaCoches.length; i++) {
            if (listaCoches[i][0] == null && estaCoche(matricula) == null) {
                listaCoches[0] = new Object[]{matricula, marca, modelo, cv, 0.0, averia};
                System.out.println("No se pueden repetir coches");
            } else {
                huecosLlenos++;
            }

        }
        if (huecosLlenos == listaCoches.length) {
            System.out.println("El garaje esta lleno no podemos admitir el coche");
        }
        //cuando se admite un coche , no se guarda siempre en la posicion 0
        //un coche se guarda en la primera posicion disponible

        //en caso de no tener hueco = salta un aviso NO HAY SITIO
        //si el coche en caso de si tener hueco = saltar un hueco, GURADADO CORRECTAMNETE
    }

    public void listaCoches() {
        for (Object[] coche : listaCoches) {
            for (Object dato : coche) {
                System.out.print(dato + " ");

            }
            System.out.println();
        }
    }

    public void arreglarCoche(String matricula) {
        Object[] coche = estaCoche(matricula);
        if (coche != null) {
            System.out.println("Procedemos al arreglo");
            if ((int) coche[3] <= 100 && coche[5].equals("aceite")) {
                coche[4] = (double) coche[4] + 100;
                acumulado += 100;


            } else if ((int) coche[3] > 100 && coche[5].equals("aceite")) {
                coche[4] = (double) coche[4] + 200;
                acumulado += 200;
            } else if ((int) coche[3] < 100 && coche[5].equals("motor")) {
                coche[4] = (double) coche[4] + 400;
                acumulado = +400;
            } else if ((int) coche[3] >= 100 && coche[5].equals("motor")) {
                coche[4] = (double) coche[4] + 600;
                acumulado += 600;
            } else {
                coche[4] = (double) coche[4] + 50;
            }
            System.out.println("Coche esta");
        } else {
            System.out.println("No se ha encontrado el coche indicado");
        }
        coche = null;

    }

    private void eliminarCoche(String matricula) {

        for (int i = 0; i < listaCoches.length; i++) {
            if (listaCoches[0].toString().equals(matricula)) {
                listaCoches[0] = new Object[listaCoches[i].length];
                break;
            }
        }

    }


}
