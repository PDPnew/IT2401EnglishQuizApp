module com.pdp.quizappv1 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.pdp.quizappv1 to javafx.fxml;
    exports com.pdp.quizappv1;
}
