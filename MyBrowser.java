import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;



public class MyBrowser extends Application {
    public void start (Stage palco){

        TextField urlField = new TextField();
        WebView myBrowser = new WebView();
        WebEngine motor = myBrowser.getEngine();

        urlField.setOnAction(e -> motor.load(urlFormat(urlField.getText())));

        VBox vBox = new VBox();
        vBox.getChildren().addAll(urlField, myBrowser);
        Scene cena = new Scene(vBox);

        palco.setTitle("My Browser");
        palco.setScene(cena);
        palco.show();

    }

    public String urlFormat (String url){
        if (!url.startsWith("http://") && !url.startsWith("https://")){
            url = "http://" + url;
        }
        return url;
    }

    public static void main(String[] args) {
        launch(args);
    }
    
}
