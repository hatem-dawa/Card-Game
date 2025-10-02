package application;
	
import java.awt.Button;
import java.awt.Rectangle;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

//import javax.xml.datatype.Duration;

import game.engine.Battle;
import game.engine.BattlePhase;
import javafx.animation.Animation;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;


public class Main extends Application {
	private Battle b;
	
	

	
	
	
	@Override
	public void start(Stage primaryStage) throws IOException {
		
 
		
		
		
		
		


		
		
   
		
		
	try {

	
			
      
       Parent root1 =  FXMLLoader.load(getClass().getClassLoader().getResource("application/GameStart.fxml"));
		Scene scene1 = new Scene(root1);

         scene1.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent event) {
                if (event.getCode() == KeyCode.X) {
               
                    primaryStage.close();
                }
            }
        });

			
			
			
			
			
		primaryStage.setTitle("Attack on Titan");
			primaryStage.setScene(scene1);
		primaryStage.show();
	} catch(Exception e) {
		e.printStackTrace();
		}
		
		
		
	}
	
	 
	
	public static void main(String[] args)  {
	
		launch(args);
		
	}
}
