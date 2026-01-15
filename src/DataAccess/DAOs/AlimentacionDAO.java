package DataAccess.DAOs;

import DataAccess.DTOs.AlimentacionDTO;
import DataAccess.Helpers.DataHelperSQLiteDAO;
import Infrastructure.AppException;

public class AlimentacionDAO extends DataHelperSQLiteDAO<AlimentacionDTO> {

    public AlimentacionDAO() throws AppException {
        super(AlimentacionDTO.class, "Alimentacion", "peIdAlimentacion");
    }
}
