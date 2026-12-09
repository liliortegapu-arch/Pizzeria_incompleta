module com.example.pizzerialili {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;
    requires java.sql;
    requires java.desktop;


    opens com.example.pizzerialili to javafx.fxml;
    opens com.example.pizzerialili.entity to javafx.base;
    exports com.example.pizzerialili;

}