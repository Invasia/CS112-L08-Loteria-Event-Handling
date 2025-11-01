package cs112.lab08;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application implements EventHandler<ActionEvent> {

    //CONSTANTS

    //array of LoteriaCards to use for game:
    private static final LoteriaCard[] LOTERIA_CARDS = {
            new LoteriaCard("Las matematicas", "1.png", 1),
            new LoteriaCard("Las ciencias", "2.png", 2),
            new LoteriaCard("La Tecnología", "8.png", 8),
            new LoteriaCard("La ingeniería", "9.png", 9),
    };


    @Override
    public void start(Stage stage) throws IOException {
        LoteriaCard cardLogo = new LoteriaCard();
        //removed FXML code, fill this in with components, scene, stage, etc.
        //SETUP COMPONENTS
        Label titleLabel = new Label("Welcome to EChALE STEM Loteria!");
        ImageView cardImageView = new ImageView( cardLogo.getImage() );
        Label messageLabel = new Label("Click the button below to randomly draw a card.");
        Button drawCardButton = new Button("Draw Random Card");

        //CUSTOMIZE COMPONENTS
        cardImageView.setFitHeight(300);
        cardImageView.setPreserveRatio(true);
        titleLabel.setFont(new Font(20.0));


        //ADD COMPONENTS
        VBox vbox = new VBox(); //simple layout, components are stacked on top of each other in added order
        vbox.getChildren().addAll(titleLabel, cardImageView, messageLabel, drawCardButton); //either addAll or add(titleLabel)...add(cardImageView)...)
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(10); //takes care of spacing between label and the image

        //SETUP SCENE AND SHOW
        Scene scene = new Scene(vbox, 350, 500); //layout, dimensions of window
        stage.setScene(scene);
        stage.setTitle("EChALE STEM Loteria"); //setting title of main window
        stage.show();
    }

    //HANDLE METHOD
    @Override
    public void handle(ActionEvent actionEvent) { //generic method used to handle when events occur (like handle button click)

    }

    public static void main(String[] args) {
        launch();
    }
}

//PC version