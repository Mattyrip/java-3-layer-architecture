import Connectors.IDataConnector;
import Connectors.SqlConnector;

public class GlobalConfig {
    public static IDataConnector connector = new SqlConnector();
    public static String connectionString(){
        return "jdbc:mysql://localhost:3306/";
    }


}
