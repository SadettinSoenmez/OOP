package main;

import gui.StadttourismusControl;
import guiStadtfuerung.StadtfuerungControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new StadtfuerungControl(primaryStage);
		
		Stage fensterStadtfuerung = new Stage();
		new StadttourismusControl(fensterStadtfuerung);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
