module com.gaizkaFrost {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;
    requires org.slf4j;

    opens com.gaizkaFrost to javafx.fxml;
    exports com.gaizkaFrost;
}