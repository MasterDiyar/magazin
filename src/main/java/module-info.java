module com.decofacade.magazin {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.decofacade.magazin to javafx.fxml;
    exports com.decofacade.magazin;
    exports com.decofacade.magazin.ui;
    opens com.decofacade.magazin.ui to javafx.fxml;

}