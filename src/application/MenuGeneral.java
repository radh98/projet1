package application;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MenuGeneral {
	
	Stage stage;
	
	MenuBar M = new MenuBar();
	
	Menu M1 = new Menu("Administration de l'application");
	Menu M2 = new Menu("Gestion des factures");
	MenuItem m1 = new MenuItem("Gestion des utilisateurs");
	MenuItem m2 = new MenuItem("Gestion des clients");
	MenuItem m3 = new MenuItem("Gestion des fournisseurs");
	MenuItem m4 = new MenuItem("Gestion des produits");
	
	public MenuGeneral(Stage stage) {
		this.stage = stage;
	}
	
	public void show() {
		
		
		stage.setTitle("Menu Général");
		
		
		M1.getItems().addAll(m1, m2, m3, m4);
		
		m2.setOnAction(e->ouvrirClients());
		
		M.getMenus().addAll(M1, M2);
		
		BorderPane b1 = new BorderPane();
		
		b1.setTop(M);
		
		
		Scene scene = new Scene(b1, 940, 610);
		stage.setScene(scene);
		stage.centerOnScreen();
		stage.show();
		
	}
	
	public void ouvrirClients() {
		Gestion_Clients c = new Gestion_Clients();
		c.show();
	}

}
