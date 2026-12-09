module com.example.pizzerialili {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;
    requires java.sql;


    opens com.example.pizzerialili to javafx.fxml;
    exports com.example.pizzerialili;
}