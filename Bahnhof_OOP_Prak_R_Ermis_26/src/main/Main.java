package main;

import gui.Mobilitaetsangeborte.MobilitaetsangeboteControl;
import gui.bahnhof.BahnhoefeControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new BahnhoefeControl(primaryStage);
		Stage fensterMobilitaetsangeborte = new Stage();
		new MobilitaetsangeboteControl(fensterMobilitaetsangeborte);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
