module Presentation {
    requires domainLayer;
    requires javafx.controls;
    requires javafx.fxml;
    exports Presentation;
    opens Presentation.Controllers to javafx.fxml;
    opens Presentation to javafx.fxml;

}
