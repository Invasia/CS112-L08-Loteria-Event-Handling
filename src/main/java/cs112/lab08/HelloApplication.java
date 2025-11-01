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

public class HelloApplication extends Application {

    //CONSTANTS

    //array of LoteriaCards to use for game:
    private static final LoteriaCard[] LOTERIA_CARDS = {
            new LoteriaCard("Las matematicas", "1.png", 1),
            new LoteriaCard("Las ciencias", "2.png", 2),
            new LoteriaCard("La Tecnología", "8.png", 8),
            new LoteriaCard("La ingeniería", "9.png", 9),
    };

    //COMPONENT INSTANCES
    ImageView cardImageView;

    Label messageLabel;

    @Override
    public void start(Stage stage) throws IOException {
        LoteriaCard cardLogo = new LoteriaCard();
        //removed FXML code, fill this in with components, scene, stage, etc.
        //SETUP COMPONENTS
        Label titleLabel = new Label("Welcome to EChALE STEM Loteria!");
        cardImageView = new ImageView( cardLogo.getImage() );
        messageLabel = new Label("Click the button below to randomly draw a card.");
        Button drawCardButton = new Button("Draw Random Card");

        //CUSTOMIZE COMPONENTS
        cardImageView.setFitHeight(300);
        cardImageView.setPreserveRatio(true);
        titleLabel.setFont(new Font(20.0));
        drawCardButton.setOnAction(
                new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent actionEvent) {
                        System.out.println("Button was clicked!");

                        //get random card
                        int randomInt = (int) (Math.random() * LOTERIA_CARDS.length); //generate number 0-3
                        LoteriaCard randomCard = LOTERIA_CARDS[randomInt];

                        //image changes to card image
                        cardImageView.setImage( randomCard.getImage() );

                        //message label changes to card name
                        messageLabel.setText( randomCard.getCardName() );

                    }
                }
        ); //who's handling button click? `this` class because we implemented above and that should override the handle() method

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

    public static void main(String[] args) {
        launch();
    }
}

//PC version