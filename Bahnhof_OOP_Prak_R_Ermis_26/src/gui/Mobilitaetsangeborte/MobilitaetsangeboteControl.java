package gui.Mobilitaetsangeborte;




import business.BahnhofModel;
import javafx.stage.Stage;
public class MobilitaetsangeboteControl {	
	private MobilitaetsangeboteView
 		mobilitaetsangeboteView;
	private BahnhofModel bahnhoefeModel;
	public MobilitaetsangeboteControl(Stage primaryStage){
 		this.bahnhoefeModel =  BahnhofModel.getInstance(); 		
		this.mobilitaetsangeboteView = new MobilitaetsangeboteView(this, primaryStage,bahnhoefeModel);
	}
}
