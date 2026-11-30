package gui;

import business.StadtfuerungModel;
import javafx.stage.Stage;

public class StadttourismusControl {	
	private StadttourismusView stadttourismusView;
	private StadtfuerungModel stadtfuehrungenModel;
	
	public StadttourismusControl(Stage primaryStage){
		this.stadtfuehrungenModel = StadtfuerungModel.getInstance(); 		
		this.stadttourismusView = new StadttourismusView(this, primaryStage, stadtfuehrungenModel);
	}
}
