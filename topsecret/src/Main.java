import java.security.MessageDigest;
import java.util.Scanner;

public class Main    {
    // ESTO NO ES LA CONTRASEÑA, ES SU HUELLA DIGITAL (SHA-256 DE "Java1234")
    // Si alguien decompila este .class, solo verá esto, no la clave real.
    private static final String HASH_CORRECTO = "9d4e1e23bd5b727046a9e3b4b7db57bd8d6ee68479e2796e0dd073c1d436531f";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- SISTEMA SEGURO ---");
        System.out.print("Ingrese su contraseña: ");
        String entrada = scanner.nextLine();

        if (verificarHash(entrada)) {
            System.out.println(">> ACCESO CONCEDIDO");
        } else {
            System.out.println(">> ACCESO DENEGADO");
        }

        // Pausa para que no se cierre la ventana inmediatamente
        System.out.println("Presione Enter para salir...");
        scanner.nextLine();
        scanner.close();
    }

    // Esta función convierte lo que escribes en Hash y lo compara
    private static boolean verificarHash(String textoPlano) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodedhash = digest.digest(textoPlano.getBytes("UTF-8"));

            StringBuilder hexString = new StringBuilder();
            for (byte b : encodedhash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString().equals(HASH_CORRECTO);
        } catch (Exception e) {
            return false;
        }
    }
}