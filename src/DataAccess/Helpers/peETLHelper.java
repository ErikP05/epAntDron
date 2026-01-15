package DataAccess.Helpers;

import DataAccess.DTOs.HLarvaDTO;
import java.nio.file.*;
import java.util.*;
import Infrastructure.AppException;

public class peETLHelper {

    public static List<HLarvaDTO> peExtractHLarvas(String pePath) throws AppException {
        try {
            List<HLarvaDTO> peLst = new ArrayList<>();
            List<String> peLines = Files.readAllLines(Paths.get(pePath));
            for (String peL : peLines){
                String[] p = peL.split(",");
                peLst.add(new HLarvaDTO(p[0],p[1],p[2]));
            }
            return peLst;
        } catch(Exception e){
            throw new AppException("ETL Extract Error", e, peETLHelper.class, "peExtractHLarvas");
        }
    }
}
