package DataAccess.DAOs;

import DataAccess.DTOs.AlimentoDTO;
import DataAccess.Helpers.DataHelperSQLiteDAO;
import Infrastructure.AppException;

public class AlimentoDAO extends DataHelperSQLiteDAO<AlimentoDTO> {

    public AlimentoDAO() throws AppException {
        super(AlimentoDTO.class, "Alimento", "peIdAlimento");
    }
}
