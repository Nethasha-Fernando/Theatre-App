import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class TheatreFX extends Application {

    private Theatre theatre = new Theatre(10,10);
    private GridPane grid = new GridPane();
    private Label bookedLabel = new Label();
    private Label availableLabel = new Label();

    @Override
    public void start(Stage stage) {

        VBox root = new VBox(15);
        root.setPadding(new Insets(15));
        root.setStyle("-fx-background-color: #eaf6ff;");

        // -------- TITLE --------
        Label title = new Label("🎭 Theatre Booking System 🎭");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setAlignment(Pos.CENTER);
        title.setMaxWidth(Double.MAX_VALUE);
        title.setStyle("-fx-background-color:#FF7F50;-fx-padding:12;");


        // -------- GRID --------
        grid.setHgap(5);
        grid.setVgap(5);
        buildGrid();

        // Make grid responsive
        ScrollPane scroll = new ScrollPane(grid);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);

        VBox.setVgrow(scroll, Priority.ALWAYS);

        // -------- SUMMARY --------
        updateSummary();
        VBox summary = new VBox(5, bookedLabel, availableLabel);
        summary.setAlignment(Pos.CENTER_LEFT);

        root.getChildren().addAll(title, scroll, summary);

        stage.setScene(new Scene(root,720,560));
        stage.setTitle("Theatre Booking");
        stage.show();
    }

    private void buildGrid(){
        grid.getChildren().clear();

        for(int i=0;i<10;i++){
            for(int j=0;j<10;j++){

                Seat seat = theatre.getSeatByIndex(i,j);
                Button btn = new Button(seat.getLabel());

                // Responsive sizing
                btn.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
                GridPane.setHgrow(btn, Priority.ALWAYS);
                GridPane.setVgrow(btn, Priority.ALWAYS);

                updateColor(btn, seat);

                btn.setOnAction(e -> {
                    if(!seat.isBooked())
                        theatre.bookSeat(seat.getLabel());
                    else
                        theatre.cancelBooking(seat.getLabel());

                    updateColor(btn, seat);
                    updateSummary();
                });

                grid.add(btn,j,i);
            }
        }
    }

    private void updateSummary(){
        bookedLabel.setText("Seats Booked: " + theatre.getBookedCount());
        availableLabel.setText("Seats Available: " + theatre.getAvailableCount());
    }

    private void updateColor(Button b, Seat s){
        if(s.isBooked())
            b.setStyle("-fx-background-color:red;-fx-text-fill:white;");
        else
            b.setStyle("-fx-background-color:#87CEFA;-fx-text-fill:black;");
    }

    public static void main(String[] args){
        launch(args);
    }
}



