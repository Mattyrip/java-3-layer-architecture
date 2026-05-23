package DataAccess;

import DataAccess.Connectors.IDataConnector;
import DataAccess.Connectors.SqlConnector;
import DataAccess.Connectors.TextConnector;

import java.io.File;

public class GlobalConfig {
    public static IDataConnector connector = new TextConnector();
    public static String connectionString(){
        return "jdbc:oracle:thin:@localhost:1521/FREEPDB1";

    }

    public static String getFilePath() {
        String dirName = "./data";
        File dir = new File(dirName);

        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            if (!created) {
                System.err.println("Warning: Could not create data directory: " + dir.getAbsolutePath());
            }
        }

        System.out.println(dir.getAbsolutePath());
        return dir.getAbsolutePath() + File.separator;
    }



}
