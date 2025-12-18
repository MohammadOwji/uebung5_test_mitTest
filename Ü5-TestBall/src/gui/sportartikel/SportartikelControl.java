package gui.sportartikel;

import business.baelle.BaelleModel;
import javafx.stage.Stage;
import ownUtil.Observer;

public class SportartikelControl implements Observer{
	
	private SportartikelView sportartikelView;
	
	private BaelleModel baelleModel;

	public SportartikelControl(Stage stage){
		//this.baelleModel = new BaelleModel();
		this.baelleModel = baelleModel.getInstance();
		
		this.sportartikelView = new SportartikelView(this, stage, 
			baelleModel);
		this.baelleModel.addObserver(this);
	}

	@Override
	public void update() {
		sportartikelView.zeigeBaelleAn();
	}

}
