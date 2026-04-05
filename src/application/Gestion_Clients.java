package application;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Gestion_Clients {
	Stage stage = new Stage();
	Label lblTitre = new Label("Gestion des clients");
	Label lblRaiSos = new Label("Raison sociale :");
	Label lblType = new Label("Type :");
	Label lblDate = new Label("Date de création :");
	Label lblAdr = new Label("Adresse :");
	Label lblVil = new Label("Ville :");
	
	TextField txtRaiSos = new TextField();
	RadioButton rbSos = new RadioButton("Société");
	RadioButton rbPer = new RadioButton("Personne physique");
	ToggleGroup tgType = new ToggleGroup();
	DatePicker txtDate = new DatePicker();
	TextArea txtAdr = new TextArea();
	ComboBox<String> txtVil = new ComboBox<>();
	CheckBox cbTva = new CheckBox("Assujettie à la TVA");
	
	Button btAjouter = new Button("Ajouter");
	Button btModifier = new Button("Modifier");
	Button btSupprimer = new Button("Supprimer");
	Button btQuitter = new Button("Quitter");
	
	public void show() {
		stage.setTitle("Gestion des clients");
		
		rbSos.setToggleGroup(tgType);	
		rbPer.setToggleGroup(tgType);
		
		GridPane buttons = new GridPane();
		buttons.add(btAjouter, 0, 0);
		buttons.add(btModifier, 1, 0);
		buttons.add(btSupprimer, 2, 0);
		buttons.add(btQuitter, 3, 0);
		
		txtVil.getItems().addAll("Ariana","Béja","Ben Arous","Bizerte","Gabès","Gafsa","Jendouba","Kairouan","Kasserine","Kébili","Le Kef",
			    "Mahdia","La Manouba","Médenine","Monastir","Nabeul","Sfax","Sidi Bouzid","Siliana","Sousse","Tataouine","Tozeur","Tunis","Zaghouan");
		GridPane form = new GridPane();
		form.add(lblRaiSos, 0, 0);
		form.add(txtRaiSos, 1, 0);
		form.add(lblType,0, 1);
		form.add(rbSos,1, 1);
		form.add(rbPer,2, 1);
		form.add(lblDate,0, 2);
		form.add(txtDate,1, 2);
		form.add(lblAdr,0, 3);
		form.add(txtAdr,1, 3);
		form.add(lblVil,0, 4);
		form.add(txtVil,1, 4);
		form.add(cbTva,1, 5);
		form.add(buttons, 1, 6);
		
		BorderPane FORM = new BorderPane();
		FORM.setTop(lblTitre);
		FORM.setCenter(form);
		
		Scene scene = new Scene(FORM, 940, 610);
		stage.setScene(scene);
		stage.show();
		
	}
	

}
