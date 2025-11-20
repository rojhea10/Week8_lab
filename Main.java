package application;
	
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		
		//create label for First Name and last name
		Text text1 = new Text("First Name *");
		Text text2 = new Text("Last Name *");

		//creating label email
		Text text3 = new Text("Email *");

		//create label for portfolio website
		Text text4 = new Text("Portfolio website");

		//creating label for position
		Text text5 = new Text("Position you are applying for *");

		//create label for salary requirement
		Text text6 = new Text("Salary Requirements");

		//create label for start date
		Text text7 = new Text("When can you start");

		//create label for phone number
		Text text8 = new Text("Phone *");

		//create label for Fax number
		Text text9 = new Text("Fax");

		//create label for choice
		Text text10 = new Text("Are you willing to relocate?");

		//create label for last company worked at
		Text text11 = new Text("Last Company you worked at");

		//create comment section
		Text text12 = new Text("References/ Comments /Questions");

		//Creating Text Field for all labels
		TextField textField1 = new TextField();
		TextField textField2 = new TextField();//last name
		TextField textField3 = new TextField();
		TextField textField4 = new TextField();
		TextField textField5 = new TextField();
		TextField textField6 = new TextField();
		TextField textField7 = new TextField();
		TextField textField8 = new TextField();
		TextField textField9 = new TextField();
		TextField textField10 = new TextField();
		TextField textField11 = new TextField();

		//change comment box size
		 textField11.setMinSize(300, 50);
		 
		//Create radio buttons for choice
		RadioButton rb1 = new RadioButton("Yes");
		RadioButton rb2 = new RadioButton("No");
		RadioButton rb3 = new RadioButton("Not sure");
		
		//Set toggle group for radio buttons
		ToggleGroup group = new ToggleGroup();
		rb1.setToggleGroup(group);
		rb2.setToggleGroup(group);
		rb3.setToggleGroup(group);
				

		//Creating Button
		Button button1 = new Button("Send Application");

		//action event
		Submit submitHandler = new Submit(); //create handler object
	    button1.setOnAction(submitHandler); //register the handler object

		//Creating a grid pane
		GridPane gridPane = new GridPane();

		//setting size for the pane
		gridPane.setMinSize(400, 200);

		//setting the padding
		gridPane.setPadding(new Insets(10, 10, 10, 10)); 

		//setting the vertical and horizontal gaps between the columns
		gridPane.setVgap(5);
		gridPane.setHgap(5);

		//setting the Grid alignment
		gridPane.setAlignment(Pos.CENTER);

		//Arranging all the nodes in the grid
		gridPane.add(text1, 0, 0);
		gridPane.add(text2, 2, 0);
		gridPane.add(textField1, 0, 1);
		gridPane.add(textField2, 2, 1);
		gridPane.add(text3, 0, 2);
		gridPane.add(textField3, 0, 3);
		gridPane.add(text4, 0, 4);
		gridPane.add(textField4, 0, 5);
		gridPane.add(text5, 0, 6);
		gridPane.add(textField5, 0, 7);
		gridPane.add(text6, 0, 8);
		gridPane.add(textField6, 0, 9);
		gridPane.add(text7, 2, 8);
		gridPane.add(textField7, 2, 9);
		gridPane.add(text8, 0, 10);
		gridPane.add(textField8, 0, 11);
		gridPane.add(text9, 2, 10);
		gridPane.add(textField9, 2, 11);
		gridPane.add(text10, 0, 12);
		gridPane.add(text11, 0, 15);
		gridPane.add(textField10, 0, 16);
		gridPane.add(text12, 0, 17);
		gridPane.add(textField11, 0, 18);
		gridPane.add(button1, 0, 19);
		
		//HBox for grouping radio buttons
		HBox hbox = new HBox(50); //spacing between buttons
	    hbox.getChildren().addAll(rb1, rb2, rb3);
	    gridPane.add(hbox, 0, 13);

		//HBox for displaying top image
		HBox hboxImage = new HBox();
		Image img = new Image("file:src/application/base.png");
		ImageView imageView = new ImageView(img);
		imageView.setFitHeight(70);
		hboxImage.getChildren().add(imageView);

		//Hbox for bottom
		HBox hboxBot= new HBox();
		hboxBot.setPadding(new Insets(15,12,15,12)); 
	    java.time.LocalDate date = java.time.LocalDate.now();
		String D = date.toString();
		hboxBot.getChildren().add(new Text(D));

		
		// Border box
		//* 
		BorderPane pane = new BorderPane();
		//place nodes in the pane 
		pane.setTop(new CustomPane(hboxImage));
		pane.setBottom(new CustomPane(hboxBot));
		pane.setCenter(new CustomPane(gridPane));
		
		//Creating a scene object
		Scene scene = new Scene(pane, 400, 200);


		//Setting the title of the stage
		primaryStage.setTitle("Grid pane example in javafx");

		//Adding the scene to the stage
		primaryStage.setScene(scene);

		//Displaying the stage
		primaryStage.show();
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
