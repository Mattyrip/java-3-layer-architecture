module dataLayer {
    requires java.sql;
    requires static lombok;

    exports DataAccess;
    exports DataAccess.Models;
    exports DataAccess.DAO.Interface;
    exports DataAccess.DAO.Text;
    exports DataAccess.DAO.Sql;
    exports DataAccess.Connectors;
    exports DataAccess.Mappers.Data;
    exports DataAccess.Mappers.Text;
}