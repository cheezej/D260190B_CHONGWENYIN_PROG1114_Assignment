import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.Scene;
import javafx.geometry.Insets;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

class Ingredient{
	private final String ingName;
	private final double price;
	private final int calories;
	private final String category;
	
	Ingredient(String ingName,double price,int calories,String category){
		this.ingName=ingName;
		this.price=price;
		this.calories=calories;
		this.category=category;
	}
	
	public String getIngName(){
		return ingName;
	}
	public double getIngPrice(){
		return price;
	}
	public int getIngCalories(){
		return calories;
	}
	public String getIngCategory(){
		return category;
	}
}

class Burger{
	private final String burgerName;
	private Ingredient[] ingredients;
	private int ingredientCount = 0;
	double totalPrice;
	int totalCalories;
	
	Burger(String burgerName){
		this.burgerName = burgerName;
		this.ingredients = new Ingredient[10];
	}
	public String getBurgerName(){
		return burgerName;
	}

	public void displayBurger(int quantity){
		System.out.println(burgerName);
		System.out.println("Ingredients: ");
		
		for(int i=0;i<ingredients.length;i++){
			if(ingredients[i] !=null){
				System.out.print(ingredients[i].getIngName()+", ");
				
				totalPrice += (ingredients[i].getIngPrice())*quantity;
				totalCalories += ingredients[i].getIngCalories();
			}
		}
		System.out.println("");
		System.out.println("Total price: RM"+totalPrice);
		System.out.println("Total calories for one burger: "+totalCalories +"cal");
	}

	public void addIngredient(Ingredient ingredient) {
    	if (ingredient != null && ingredientCount < ingredients.length) {
        	ingredients[ingredientCount] = ingredient;
        	ingredientCount++;
    	}
	}
	
	public void removeIngredient(Ingredient ingredient) {
        for (int i = 0; i < ingredientCount; i++) {
            if (ingredients[i] == ingredient) {
                for (int j = i; j < ingredientCount - 1; j++) {
                    ingredients[j] = ingredients[j + 1];
                }

                ingredientCount--;
                ingredients[ingredientCount] = null;
                return;
            }
        }
    }
    public void clearBurger(){
    	this.totalPrice=0;
		this.totalCalories=0;
    }
    
}

public class BurgerOrder extends Application{
	private Burger selectedBurger;
	@Override
	public void start(Stage stage){
		
		Ingredient bun = new Ingredient("Bun",2.00,120,"Bun");
		Ingredient beefPatty = new Ingredient ("Beef Patty",3.00,250,"Patty");
		Ingredient chickenPatty = new Ingredient ("Chicken Patty",3.00,190,"Patty");
		Ingredient fishPatty = new Ingredient ("Fish Patty",3.00,300,"Patty");
		Ingredient tomato = new Ingredient("Tomato",0.50,16,"Vege");
		Ingredient lettuce = new Ingredient("Lettuce",0.50,15,"Vege");
		Ingredient cheese = new Ingredient("Cheese",1.50,90,"Cheese");
		Ingredient mayonnaise = new Ingredient("Mayonnaise",0.50,94,"Sauce");
		
		Burger beefBurger = new Burger("Beef Burger");
		Button bt1 = new Button("Beef Burger\nRM5 Calories:370cal");
		beefBurger.addIngredient(bun);
		beefBurger.addIngredient(beefPatty);
		bt1.setLayoutX(10);
		bt1.setLayoutY(100);
		bt1.setOnAction(e -> {
			selectedBurger = beefBurger;
		});
		
		Burger chickenBurger = new Burger("Chicken Burger");
		Button bt2 = new Button("Chicken Burger\nRM5 Calories:310cal");
		chickenBurger.addIngredient(bun);
		chickenBurger.addIngredient(chickenPatty);
		bt2.setLayoutX(230);
		bt2.setLayoutY(100);
		bt2.setOnAction(e ->{
			selectedBurger = chickenBurger;
		});
		
		Burger fishBurger = new Burger("Fish Burger");
		Button bt3 = new Button("Fish Burger\nRM5 Calories:420cal");
		fishBurger.addIngredient(bun);
		fishBurger.addIngredient(fishPatty);
		bt3.setLayoutX(450);
		bt3.setLayoutY(100);
		bt3.setOnAction(e -> {
			selectedBurger = fishBurger;
		});
		
		CheckBox chkBun = new CheckBox("Bun");
	 	chkBun.setLayoutX(10);
	 	chkBun.setLayoutY(200);
	 	chkBun.setSelected(true);
	 	chkBun.setDisable(true);
	 	
	 	CheckBox chkPatty = new CheckBox("Patty");
	 	chkPatty.setLayoutX(10);
	 	chkPatty.setLayoutY(250);
	 	chkPatty.setSelected(true);
	 	chkPatty.setDisable(true);
		
	 	CheckBox chkLettuce = new CheckBox("Lettuce");
	 	chkLettuce.setLayoutX(10);
	 	chkLettuce.setLayoutY(300);
	 	chkLettuce.setOnAction(e ->{
	 		if (chkLettuce.isSelected()) {
	 			selectedBurger.addIngredient(lettuce);
   			 } else {
   			 	selectedBurger.removeIngredient(lettuce);
    		}
	 	});
		
		CheckBox chkTomato = new CheckBox("Tomato");
	 	chkTomato.setLayoutX(10);
	 	chkTomato.setLayoutY(350);
	 	chkTomato.setOnAction(e ->{
			if (chkTomato.isSelected()) {
	 			selectedBurger.addIngredient(tomato);
   			 } else {
   			 	selectedBurger.removeIngredient(tomato);
    		}
		});
		
		CheckBox chkCheese = new CheckBox("Cheese");
	 	chkCheese.setLayoutX(10);
	 	chkCheese.setLayoutY(400);
	 	chkCheese.setOnAction(e ->{
	 		if (chkCheese.isSelected()) {
	 			selectedBurger.addIngredient(cheese);
   			 } else {
   			 	selectedBurger.removeIngredient(cheese);
    		}
		});
		
		CheckBox chkMayo = new CheckBox("Mayonnaise");
	 	chkMayo.setLayoutX(10);
	 	chkMayo.setLayoutY(450);
	 	chkMayo.setOnAction(e ->{
	 		if (chkMayo.isSelected()) {
	 			selectedBurger.addIngredient(mayonnaise);
   			 } else {
   			 	selectedBurger.removeIngredient(mayonnaise);
    		}
		});
		
		TextField quantityInput = new TextField();
		quantityInput.setPromptText("Enter burger quantity(1-5)");
		quantityInput.setLayoutX(10);
		quantityInput.setLayoutY(500);
		
		Button btSubmit = new Button("Submit");
		btSubmit.setLayoutX(250);
		btSubmit.setLayoutY(550);
		btSubmit.setOnAction(e ->{
			if (selectedBurger == null) {
        		System.out.println("Please select a burger first.");
        		return;
    		} 
			int quantity = Integer.parseInt(quantityInput.getText());
			if (quantity< 1 || quantity > 5) {
        		System.out.println("Please enter a quantity from 1-5.");
        		return;
    		}
			System.out.print("You ordered "+quantity+" ");
			selectedBurger.displayBurger(quantity);
				});
	
		Button btClear = new Button("Clear");
		btClear.setLayoutX(350);
		btClear.setLayoutY(550);
		btClear.setOnAction(e -> {
			selectedBurger=null;
			quantityInput.clear();
			chkLettuce.setSelected(false);
			chkTomato.setSelected(false);
			chkCheese.setSelected(false);
			chkMayo.setSelected(false);
			if(selectedBurger!=null){
				selectedBurger.clearBurger();
			}
			
			System.out.println("Burger Cleared.");
			});

		Label title = new Label("Welcome to Burger Order Station");
		title.setLayoutX(270);
		title.setLayoutY(10);
		Label label2 = new Label("Select your burger");
		label2.setLayoutX(10);
		label2.setLayoutY(70);
		Label label3 = new Label("Customize your burger");
		label3.setLayoutX(10);
		label3.setLayoutY(170);
		
		Pane pane = new Pane();
		pane.setPadding(new Insets(15));
		pane.getChildren().addAll(title,label2,label3,bt1,bt2,bt3,chkBun,chkPatty,chkLettuce,chkTomato,chkCheese,chkMayo,btSubmit,btClear,quantityInput);
		
		TextArea feedback = new TextArea();
		feedback.setPrefRowCount(4);
		Label feedbackLabel = new Label("Write your feedback or suggestions:");
		VBox feedbackBox = new VBox(5); 
		feedbackBox.getChildren().addAll(feedbackLabel, feedback);
		pane.getChildren().add(feedbackBox);
		feedbackBox.setLayoutX(10);
		feedbackBox.setLayoutY(600);
	
		Scene scene = new Scene(pane, 800,900);
		stage.setTitle("Burger Store");
		stage.setScene(scene);
		stage.show();
	}
	public static void main(String[] args){
		launch(args);
	}
}