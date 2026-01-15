package BusinessLogic;

import java.nio.file.*;
import DataAccess.DAOs.HormigaDAO;
import DataAccess.DTOs.HormigaDTO;

public class peMotorGeneticoBL {

    public static void peProcesarHLarvas() throws Exception {

        var dao = new HormigaDAO();
        var lineas = Files.readAllLines(Paths.get("storage/DataFiles/AntNest.txt"));

        for (String linea : lineas) {

            for (String tipo : linea.split(",")) {

                tipo = tipo.trim();
                if (!tipo.equals("HLarva")) continue;

                HormigaDTO h = new HormigaDTO();
                h.setIdHormigaTipo(1);  // HLarva
                h.setIdSexo(1);         // X
                h.setIdEstado(1);
                h.setNombre("HLarva");
                h.setDescripcion("Larva base");

                dao.peCreateGenetico(h);
            }
        }
    }
}
