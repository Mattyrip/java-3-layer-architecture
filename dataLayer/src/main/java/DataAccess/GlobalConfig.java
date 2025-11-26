package DataAccess;

import DataAccess.Connectors.IDataConnector;
import DataAccess.Connectors.SqlConnector;

public class GlobalConfig {
    public static IDataConnector connector = new SqlConnector();
    public static String connectionString(){
        return "jdbc:oracle:thin:@localhost:1521/FREEPDB1";

    }


}
