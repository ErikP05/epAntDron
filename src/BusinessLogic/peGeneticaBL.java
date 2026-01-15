package BusinessLogic;

import DataAccess.DTOs.HLarvaDTO;
import DataAccess.DTOs.HormigaDTO;

public class peGeneticaBL {

    public static HormigaDTO peTransformar(HLarvaDTO peL){

        HormigaDTO peH = new HormigaDTO();

        peH.setNombre(peL.peNombre);
        peH.setDescripcion("HLarva");

        switch(peL.peTipo){
            case "REINA"   -> peH.setIdHormigaTipo(1);
            case "OBRERA"  -> peH.setIdHormigaTipo(2);
            case "SOLDADO" -> peH.setIdHormigaTipo(3);
            default        -> peH.setIdHormigaTipo(2);
        }

        switch(peL.peGenoma){
            case "X"  -> peH.setIdSexo(1);
            case "XX" -> peH.setIdSexo(2);
            case "XY" -> peH.setIdSexo(3);
            default   -> peH.setIdSexo(1);
        }

        peH.setIdEstado(1);

        return peH;
    }
}
