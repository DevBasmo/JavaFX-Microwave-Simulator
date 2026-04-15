
import javafx.animation.KeyFrame;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.util.Duration;


public class microWave extends Application {
    private boolean isOn = false;
    private int timeRemaining = 0;
    private Timeline timer;
    
    
    private Label timerLabel = new  Label("No time set");
    private Button toggleButton = new Button("Start Microwave");
    private Button set60SecButton = new Button("Set Timer to 60s");
    
    private Pane microWaveBody = new Pane();
    
    private Button cakeButton = new Button("Cake");
    private Button defrostButton = new Button("Defrost ");
    private Button cookButton = new Button("Cook");
    private Button popcornButton = new Button("Popcorn");
    private Button pizzaButton = new Button("Pizza");
    private Button beverageButton = new Button("Beverage");
    private Button reheatButton =new Button ("reheat");
    private Button vegButton = new Button("Vegitable");
    
    
    
    

    //main class
    public static void main(String[] args) {
        launch(args);
        
    }

    @Override
    
    //ui class
    public void start(Stage stage)
    {
        stage.setTitle("Microave Oven Simulator");
        
        
        microWaveBody.setPrefSize(500, 300);
        microWaveBody.setStyle("-fx-background-color: gray; -fx-border-color: black; -fx-border-width: 1px;");
        
        timerLabel.setFont(Font.font("Digital-7 Mono", 36));
        timerLabel.setPrefSize(300, 50);
        timerLabel.setTextFill(Color.LIMEGREEN);
        timerLabel.setStyle("""
                            -fx-background-color: black;
                            -fx-text-fill: #39FF14; /* neon green */
                            -fx-font-family: 'Consolas';
                            -fx-font-size: 24px;
                            -fx-border-color: #333;
                            -fx-border-width:2px;
                            -fx-effect: dropshadow(gaussian, #39FF14, 8, 0.5, 0, 0);
                            """);
        timerLabel.setAlignment(Pos.CENTER);
        
        
        GridPane foodButtonGrid = new GridPane();
        foodButtonGrid.setHgap(10);
        foodButtonGrid.setVgap(10);
        foodButtonGrid.setAlignment(Pos.CENTER);
        
        String buttonStyle = """
                             -fx-background-color: linear-gradient(to bottom, #e6e6e6, #cccccc);
                             -fx-background-radius: 8;
                             -fx-border-radius: 8;
                             -fx-border-color: #999;
                             -fx-border-width: 1;
                             -fx-font-size: 14px;
                             -fx-padding: 5 10;
                             """;
        
        cakeButton.setStyle(buttonStyle);
        defrostButton.setStyle(buttonStyle);
        cookButton.setStyle(buttonStyle);
        popcornButton.setStyle(buttonStyle);
        pizzaButton.setStyle(buttonStyle);
        beverageButton.setStyle(buttonStyle);
        reheatButton.setStyle(buttonStyle);
        vegButton.setStyle(buttonStyle);
        set60SecButton.setStyle(buttonStyle);
        
        foodButtonGrid.add(cakeButton, 0, 0);
        foodButtonGrid.add(defrostButton, 1, 0);
        foodButtonGrid.add(cookButton, 2, 0);
        foodButtonGrid.add(popcornButton, 3, 0);
        
        foodButtonGrid.add(pizzaButton, 0, 1);
        foodButtonGrid.add(beverageButton, 1, 1);
        foodButtonGrid.add(reheatButton, 2, 1);
        foodButtonGrid.add(vegButton, 3, 1);
        
        toggleButton.setDisable(true);
        toggleButton.setStyle("""
                              -fx-background-color: #28a745;
                              -fx-text-fill: white;
                              -fx-font-weight: bold;
                              -fx-background-radius: 10;
                              -fx-font-size: 16px;
                              """);
        
       // HBox menusBar1 = new HBox(10, cakeButton, defrostButton, cookButton, popcornButton);
        //HBox menusBar2 = new HBox (10, pizzaButton, beverageButton, reheatButton, vegButton);
        
      //  menusBar1.setAlignment(Pos.CENTER);
      //  menusBar2.setAlignment(Pos.CENTER);
       //// menusBar1.setPadding(new Insets(1));
       // menusBar2.setPadding(new Insets(1));
        
        VBox centerBox = new VBox(10, timerLabel, foodButtonGrid);
        centerBox.setAlignment(Pos.CENTER);
        
        VBox layoutBox = new VBox (10, centerBox, toggleButton, set60SecButton);
        layoutBox.setAlignment(Pos.CENTER);
        
        StackPane stackPane = new StackPane(microWaveBody, layoutBox);
        stackPane.setPrefSize(300, 300);
        
        
        Scene scene = new Scene(stackPane, 400, 280);
        stage.setScene(scene);
        stage.show();
        stackPane.requestFocus();
        
        set60SecButton.setOnAction(e -> setTime(60, "Manual"));
        cakeButton.setOnAction(e -> setTime(45, "Cake"));
        defrostButton.setOnAction(e -> setTime(30, "Defrost"));
        cookButton.setOnAction(e -> setTime(210, "Cook"));
        popcornButton.setOnAction(e -> setTime(20, "Popcorn"));
        pizzaButton.setOnAction(e -> setTime(40, "Pizza"));
        beverageButton.setOnAction(e -> setTime(25, "Beverage"));
        reheatButton.setOnAction(e -> setTime(25, "Reheat"));
        vegButton.setOnAction(e -> setTime(30, "Vegetables"));
        
       //button Action 
       toggleButton.setOnAction(e ->
       {
           if(!isOn)
           {
               startMicroWave();
           }
           else
           {
               stopMicrowave();
           }
       }
       );
        
        
    }
    
    //class for set time
    private void setTime(int seconds, String label)
    {
        timeRemaining = seconds;
        timerLabel.setText(label + ": "+ seconds + "s");
        toggleButton.setDisable(false);
    }
    
    //class to start microwave
    private void startMicroWave()
    {
        isOn = true;
        microWaveBody.setStyle("-fx-background-color: lightyellow; -fx-border-color: black; fx-border-width: 7px;");
        toggleButton.setText("Stop Microwave");
        toggleButton.setStyle("""
                              -fx-background-color: #dc3545;;
                              -fx-text-fill: white;
                              -fx-font-weight: bold;
                              -fx-background-radius: 10;
                              -fx-font-size: 16px;
                              """);
        
        
        if(timer != null)
            timer.stop();
        timer = new Timeline(new KeyFrame(Duration.seconds(1), e->
        {
           
            timeRemaining--;
            timerLabel.setText("Time: " + timeRemaining + "s");
            if ( timeRemaining <= 0)
            {
                stopMicrowave();
                timerLabel.setText("Done");
            }
        }
        ));
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();
        
        
        
    }
    
    
    //Class to stop microwave
    private void stopMicrowave()
    {
        isOn = false;
        
        if ( timer != null) timer.stop();
        timeRemaining = 0;
        timerLabel.setText("No time set");
        toggleButton.setText("Start Microwave");
        toggleButton.setStyle("""
                              -fx-background-color: #28a745;
                              -fx-text-fill: white;
                              -fx-font-weight: bold;
                              -fx-background-radius: 10;
                              -fx-font-size: 16px;
                              """);
        
        toggleButton.setDisable(true);
        microWaveBody.setStyle("-fx-background-color: gray; -fx-border-color: black; -fx-border-width: 1px;");
        
    }
    
}
