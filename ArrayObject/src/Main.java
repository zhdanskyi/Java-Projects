public class Main  {
    public static void main(String[] args) {

        Object[][] garaje = new Object[5][5];
        garaje[0] = new Object[]{"1234", "Ford", "Fiesta", 90,10.0, "motor"};
        garaje[1] = new Object[]{"1234A", "Seat","Ibiza",150, 50.0,"aceite"};
        garaje[2] = new Object[]{"1234B", "Seat","Leon",100, 50.0,"aceite"};
        garaje[3] = new Object[]{"1234C", "VW","Tiguan",150, 50.0,"motor"};
        garaje[4] = new Object[]{"1234D", "Opel;","Astra",100, 50.0,"motor"};


        /*for (Object[]coche:garaje){
            if (((String)(coche[5])).equals("aceite") && (Integer)(coche)[3])>100){


                for (Object dato:coche){
                    System.out.print(dato+ " ");
                }
                System.out.println();
            }

         */
        double averia = 0;
        for (int i = 0; i < garaje.length; i++) {
            if (garaje[i][5].equals("aceite")){
                if ((int)garaje[i][3]<100){
                    garaje[i][4] = (double)garaje[i][4]+ 100;
                }
            }else{
                garaje[i][4] = (double)garaje[i][4]+ 50;
            }
            System.out.println();
        }

        for (Object[]coche:garaje){
            for (Object item:coche){
                System.out.print(item + "");
            }
            System.out.println();
        }




        /*
        double acumulado = 0.0;
         for (Object[] coche:garaje) {
             if (coche[0]!=null) {
                 acumulado += acumulado + (double)coche[4];
                 for (Object dato : coche) {
                     System.out.print(dato + " ");

                 }
             }
             System.out.println();
         }
        System.out.println("LAs averias acum: "+acumulado);

         */








         }
    }
