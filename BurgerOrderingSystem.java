import javafx.scene.*;import javafx.application.Application;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import javafx.geometry.*;
import java.util.ArrayList;

public class BurgerOrderingSystem extends Application {

    private ComboBox<String> burgerChoice;
    private ComboBox<Ingredient> ingredientChoice;
    private ListView<String> ingredientList;
    private TextField quantityField;
    private TextArea summaryArea;
    private Label feedbackLabel;
    private Burger currentBurger;

    private ArrayList<Ingredient> availableIngredients;

    @Override
    public void start(Stage stage) {

        availableIngredients = createAvailableIngredients();

        Label title = new Label("BURGER ORDERING SYSTEM");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        burgerChoice = new ComboBox<>();
        burgerChoice.getItems().addAll(
                "Beef Burger",
                "Chicken Burger",
                "Fish Burger"
        );
        burgerChoice.setPromptText("Select Burger");

        burgerChoice.setOnAction(e -> {
            currentBurger = createBurger(burgerChoice.getValue());
            updateIngredientList();
            summaryArea.clear();
            feedbackLabel.setText("Burger selected successfully.");
        });

        ingredientList = new ListView<>();
        ingredientList.setPrefHeight(160);
        
        ingredientChoice = new ComboBox<>();
        ingredientChoice.setPromptText("Select Ingredient");

        Button addButton = new Button("Add Ingredient");
        Button removeButton = new Button("Remove Ingredient");

        addButton.setOnAction(e -> addIngredient());
        removeButton.setOnAction(e -> removeIngredient());

        quantityField = new TextField();
        quantityField.setPromptText("Enter quantity (1-5)");

        Button calculateButton = new Button("Calculate Order");
        Button clearButton = new Button("Clear Order");

        calculateButton.setOnAction(e -> calculateOrder());
        clearButton.setOnAction(e -> clearOrder());

        summaryArea = new TextArea();
        summaryArea.setEditable(false);
        summaryArea.setPrefRowCount(10);

        feedbackLabel = new Label("Please select a burger.");
        feedbackLabel.setStyle("-fx-text-fill: white;");

        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: black;");
        
        Label label1 = new Label("Select Burger:");
label1.setStyle("-fx-text-fill: white;");

Label label2 = new Label("Current Ingredients:");
label2.setStyle("-fx-text-fill: white;");

Label label3 = new Label("Quantity:");
label3.setStyle("-fx-text-fill: white;");

Label label4 = new Label("Order Summary:");
label4.setStyle("-fx-text-fill: white;");

       root.getChildren().addAll(
        title,
        label1,
        burgerChoice,
        label2,
        ingredientList,
        ingredientChoice,
        new HBox(10, addButton, removeButton),
        label3,
        quantityField,
        new HBox(10, calculateButton, clearButton),
        label4,
        summaryArea,
        feedbackLabel
);

        Scene scene = new Scene(root, 450, 700);

        stage.setTitle("Burger Ordering System");
        stage.setScene(scene);
        stage.show();
    }

    private ArrayList<Ingredient> createAvailableIngredients() {

        ArrayList<Ingredient> list = new ArrayList<>();

        list.add(new Ingredient("Lettuce", 0.50, 5, "Vegetable", false));
        list.add(new Ingredient("Tomato", 0.50, 10, "Vegetable", false));
        list.add(new Ingredient("Cheese", 1.00, 80, "Dairy", false));
        list.add(new Ingredient("Onion", 0.50, 15, "Vegetable", false));
        list.add(new Ingredient("Egg", 1.50, 90, "Extra", false));
        list.add(new Ingredient("Bacon", 2.00, 120, "Extra", false));
        list.add(new Ingredient("Mayonnaise", 0.50, 100, "Sauce", false));
        list.add(new Ingredient("BBQ Sauce", 0.50, 40, "Sauce", false));

        return list;
    }

    private Burger createBurger(String name) {

        Burger burger = new Burger(name);

        if (name.equals("Beef Burger")) {

            burger.addIngredient(new Ingredient(
                    "Burger Bun", 1.00, 150, "Bun", true));

            burger.addIngredient(new Ingredient(
                    "Beef Patty", 4.00, 250, "Patty", true));

            burger.addIngredient(new Ingredient(
                    "Lettuce", 0.50, 5, "Vegetable", false));

            burger.addIngredient(new Ingredient(
                    "Tomato", 0.50, 10, "Vegetable", false));

        } else if (name.equals("Chicken Burger")) {

            burger.addIngredient(new Ingredient(
                    "Burger Bun", 1.00, 150, "Bun", true));

            burger.addIngredient(new Ingredient(
                    "Chicken Patty", 3.50, 220, "Patty", true));

            burger.addIngredient(new Ingredient(
                    "Lettuce", 0.50, 5, "Vegetable", false));

            burger.addIngredient(new Ingredient(
                    "Mayonnaise", 0.50, 100, "Sauce", false));

        } else if (name.equals("Fish Burger")) {

            burger.addIngredient(new Ingredient(
                    "Burger Bun", 1.00, 150, "Bun", true));

            burger.addIngredient(new Ingredient(
                    "Fish Patty", 3.80, 200, "Patty", true));

            burger.addIngredient(new Ingredient(
                    "Lettuce", 0.50, 5, "Vegetable", false));

            burger.addIngredient(new Ingredient(
                    "Mayonnaise", 0.50, 100, "Sauce", false));
        }

        return burger;
    }

    private void updateIngredientList() {

        ingredientList.getItems().clear();
        ingredientChoice.getItems().clear();

        if (currentBurger == null) {
            return;
        }

        for (Ingredient ingredient : currentBurger.getIngredients()) {
            ingredientList.getItems().add(
                    ingredient.getName()
            );
        }

        for (Ingredient ingredient : availableIngredients) {
            if (!currentBurger.containsIngredient(ingredient.getName())) {
                ingredientChoice.getItems().add(ingredient);
            }
        }
    }

    private void addIngredient() {

        if (currentBurger == null) {
            feedbackLabel.setText("Please select a burger first.");
            return;
        }

        Ingredient selected = ingredientChoice.getValue();

        if (selected == null) {
            feedbackLabel.setText("Please select an ingredient.");
            return;
        }

        if (currentBurger.containsIngredient(selected.getName())) {
            feedbackLabel.setText("Ingredient already exists.");
            return;
        }

        currentBurger.addIngredient(selected);

        updateIngredientList();

        feedbackLabel.setText(
                selected.getName() + " added successfully."
        );
    }

    private void removeIngredient() {

        if (currentBurger == null) {
            feedbackLabel.setText("Please select a burger first.");
            return;
        }

        String selectedName = ingredientList.getSelectionModel()
                .getSelectedItem();

        if (selectedName == null) {
            feedbackLabel.setText("Please select an ingredient to remove.");
            return;
        }

        Ingredient selected = null;

        for (Ingredient ingredient : currentBurger.getIngredients()) {
            if (ingredient.getName().equals(selectedName)) {
                selected = ingredient;
            }
        }

        if (selected != null) {

            if (selected.isRequired()) {
                feedbackLabel.setText("Required ingredients cannot be removed.");
                return;
            }

            currentBurger.removeIngredient(selected);
            updateIngredientList();
            feedbackLabel.setText(selectedName + " removed successfully.");
        }
    }

    private void calculateOrder() {

        if (currentBurger == null) {
            feedbackLabel.setText("Please select a burger first.");
            return;
        }

        try {

            int quantity = Integer.parseInt(quantityField.getText().trim());

            if (quantity < 1 || quantity > 5) {
                feedbackLabel.setText("Quantity must be between 1 and 5.");
                return;
            }

            double unitPrice = currentBurger.calculatePrice();
            int unitCalories = currentBurger.calculateCalories();

            double totalPrice = unitPrice * quantity;
            int totalCalories = unitCalories * quantity;

            summaryArea.setText("BURGER ORDER SUMMARY\n" + "Burger: " + currentBurger.getBurgerName() + "\n\n" +"Ingredients:\n" +currentBurger.getBurgerInfo() + "\n" +"Quantity: " + quantity + "\n" +String.format("Unit Price: RM %.2f\n", unitPrice) +String.format("Total Price: RM %.2f\n", totalPrice) +"Total Calories: " + totalCalories + " kcal"
            );

            feedbackLabel.setText("Order calculated successfully!");

        } catch (NumberFormatException ex) {

            feedbackLabel.setText(
                    "Invalid quantity. Please enter a number."
            );
        }
    }

    private void clearOrder() {

        burgerChoice.setValue(null);
        ingredientChoice.getItems().clear();
        ingredientList.getItems().clear();

        quantityField.clear();
        summaryArea.clear();

        currentBurger = null;

        feedbackLabel.setText("Order cleared successfully.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
