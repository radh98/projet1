package application;

import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class Authentification {
	Stage stage;
	Label lblLogin = new Label("  Login");
	TextField txtLogin = new TextField();

	Label lblPwd = new Label("  Password");
	PasswordField txtPwd = new PasswordField();
	
	Button btnConnecter = new Button("Connecter");
	Button btnQuitter = new Button("Quitter");

	public Authentification(Stage stage) {
		this.stage = stage;
	}
	
	public void connecter() {
		if (txtLogin.getText().equals("admin") && txtPwd.getText().equals("admin")) {
			MenuGeneral mg = new MenuGeneral(stage);
			mg.show();
		}
	}
	public void show() {
		stage.setTitle("Authentification");
		
		HBox h1 = new HBox(10);
		h1.getChildren().addAll(lblLogin, txtLogin);
		
		
		HBox h2 = new HBox(10);
		h2.getChildren().addAll(lblPwd, txtPwd);
		
		txtPwd.setOnAction(e -> connecter());
		txtLogin.setOnAction(e -> txtPwd.requestFocus());
		
		HBox h3 = new HBox(10);
		h3.getChildren().addAll(btnConnecter, btnQuitter);
		
		btnQuitter.setOnAction(e->stage.close());
		
		btnConnecter.setOnAction(e->connecter());
		
		VBox v1 = new VBox(10); 
		v1.getChildren().addAll(h1, h2, h3);
		
		Scene scene = new Scene(v1,400,120);
		
		stage.setScene(scene);
		
		stage.centerOnScreen();
		
		stage.show();
	}

}
