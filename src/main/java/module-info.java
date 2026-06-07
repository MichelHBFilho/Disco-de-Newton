module com.michelfilho.discodenewton {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires jdk.xml.dom;


    opens com.michelfilho.discodenewton to javafx.fxml;
    exports com.michelfilho.discodenewton;
}