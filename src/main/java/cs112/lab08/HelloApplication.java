package cs112.lab08;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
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
    private int count = 0;
    private static LoteriaCard[] shuffledCards = shuffleLoteriaDeck();

    //will return a new (deep copy) of all loteria cards, shuffled
    private static LoteriaCard[] shuffleLoteriaDeck() {
        //deep copying the array itself
        LoteriaCard[] cards = new LoteriaCard[LOTERIA_CARDS.length];

        //deep copying EACH card object
        for(int i = 0; i < cards.length; i++) { //helps prevent null in line 39
            cards[i] = new LoteriaCard(LOTERIA_CARDS[i]);
        }

        //shuffle
        for(int i = 0; i < 10 * cards.length; i++) {
            int randomInt1 = (int) (Math.random() * cards.length); //we're no longer using our constants but our local arrays!
            int randomInt2 = (int) (Math.random() * cards.length);

            //code to swap two objects in array
            LoteriaCard temp = cards[randomInt1];
            cards[randomInt1] = cards[randomInt2];
            cards[randomInt2] = temp;

        }

        return cards;
    }

    @Override
    public void start(Stage stage) throws IOException {
        LoteriaCard cardLogo = new LoteriaCard();
        //removed FXML code, fill this in with components, scene, stage, etc.
        //SETUP COMPONENTS
        Label titleLabel = new Label("Welcome to EChALE STEM Loteria!");
        ImageView cardImageView = new ImageView( cardLogo.getImage() );
        Label messageLabel = new Label("Click the button below to randomly draw a card.");
        Button drawCardButton = new Button("Draw Random Card");
        ProgressBar gameProgressBar = new ProgressBar(0.0);

        //CUSTOMIZE COMPONENTS
        messageLabel.setWrapText(true);
        messageLabel.setTextAlignment(TextAlignment.CENTER);
        cardImageView.setFitHeight(300);
        cardImageView.setPreserveRatio(true);
        titleLabel.setFont(new Font(15.0));
        drawCardButton.setOnAction(
                new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent actionEvent) {
                        if(count == shuffledCards.length) {
                            //end the game, bc of these we can actually get rid of the respective constant variables (optional)
                            messageLabel.setText("GAME OVER. No more cards! Exit and run program again to reset ^_^");
                            cardImageView.setImage( cardLogo.getImage() );
                            drawCardButton.setDisable(true);
                            gameProgressBar.setStyle("-fx-accent: red");
                        } else {
                            //get random card
                            LoteriaCard randomCard = shuffledCards[count];

                            //image changes to card image
                            cardImageView.setImage( randomCard.getImage() );

                            //message label changes to card name
                            messageLabel.setText( randomCard.getCardName() );

                            count++;

                            //update progress bar
                            double fillRatio = ((double)count) / shuffledCards.length; //basically 1 divided by 4
                            gameProgressBar.setProgress(fillRatio);
                        }
                    }
                }
        ); //who's handling button click? `this` class because we implemented above and that should override the handle() method

        //ADD COMPONENTS
        VBox vbox = new VBox(); //simple layout, components are stacked on top of each other in added order
        vbox.getChildren().addAll(titleLabel, cardImageView, messageLabel, drawCardButton, gameProgressBar); //either addAll or add(titleLabel)...add(cardImageView)...)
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