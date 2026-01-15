import BusinessLogic.peAuthService;
import BusinessLogic.peMotorGeneticoBL;
import Infrastructure.AppMSG;

import javax.swing.*;

public class App {

    public static void main(String[] args) {

        try {

            int intentos = 0;
            peAuthService auth = new peAuthService();

            while (intentos < 3) {

                String user = JOptionPane.showInputDialog("Usuario:");
                String pass = JOptionPane.showInputDialog("Contraseña:");

                var u = auth.peLogin(user, pass);

                if (u != null) {

                    AppMSG.show("Bienvenido\n\n" +
                            "Nombre: Erik Alexander Pilatuña Ramires\n" +
                            "Cédula: 1752290591");

                    System.out.println("Sistema listo para ETL");

                    peMotorGeneticoBL.peProcesarHLarvas();

                    AppMSG.show("ETL ejecutado correctamente");
                    return;
                }

                intentos++;
                AppMSG.showError("Credenciales incorrectas\nIntento " + intentos + " de 3");
            }

            AppMSG.showError("Acceso bloqueado por seguridad");

        } catch (Exception e) {
            AppMSG.showError("ERROR");
            e.printStackTrace();
        }
    }
}
