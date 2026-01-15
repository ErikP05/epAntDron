package BusinessLogic;

import DataAccess.DAOs.UsuarioDAO;
import DataAccess.DTOs.UsuarioDTO;
import Infrastructure.AppException;
import java.util.List;

public class peAuthService {

    private final UsuarioDAO peUsuarioDAO;

    public peAuthService() throws AppException {
        this.peUsuarioDAO = new UsuarioDAO();
    }

    public UsuarioDTO peLogin(String peUsername, String pePassword) throws AppException {

        List<UsuarioDTO> peLst = peUsuarioDAO.readAll();

        for (UsuarioDTO peU : peLst) {

            if (peU.getUsername().equals(peUsername)) {

                if (peU.getIntentos() >= 3) return null;

                if (peU.getPassword().equals(pePassword)) {
                    peU.setIntentos(0);
                    peUsuarioDAO.update(peU);
                    return peU;
                } else {
                    peU.setIntentos(peU.getIntentos() + 1);
                    peUsuarioDAO.update(peU);
                    return null;
                }
            }
        }
        return null;
    }
}
