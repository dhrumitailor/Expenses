//to run this code first make sure 
//1.expense_manager folder is created in your C drive desktop
//2.C:\Users\dhrum\Desktop\JavaFX_Project_VSCode
//3.C:\Users\dhrum\Desktop\openjfx-26.0.1_windows-x64_bin-sdk 
//this 3 must be at desktop and then run the code

import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;

public class Main extends Application {

    Wallet wallet = new Wallet();

    ArrayList<Expense> expenses = new ArrayList<>();
    HashMap<String, Double> categoryTotals = new HashMap<>();

    double monthlyExpense = 0;
    double totalBorrow = 0;
    double totalOwe = 0;
    double savingGoal = 5000;

    Label lblGoal = new Label("Saved: ₹0 / ₹5000");

    @Override
    public void start(Stage stage) {

        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        Label title = new Label("Expense Dashboard");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label balanceCard = new Label("Balance: ₹0");
        Label monthlyCard = new Label("Monthly: ₹0");
        Label borrowCard = new Label("Borrow: ₹0");
        Label oweCard = new Label("Owe: ₹0");

        String cardStyle = "-fx-background-color: white; -fx-padding: 12; -fx-background-radius: 12;";
        balanceCard.setStyle(cardStyle);
        monthlyCard.setStyle(cardStyle);
        borrowCard.setStyle(cardStyle);
        oweCard.setStyle(cardStyle);

        HBox cards = new HBox(10, balanceCard, monthlyCard, borrowCard, oweCard);

        // -------- CHARTS --------
        PieChart categoryChart = new PieChart();
        PieChart borrowOweChart = new PieChart();

        categoryChart.setTitle("Expense Categories");
        borrowOweChart.setTitle("Borrow vs Owe");

        categoryChart.setPrefSize(280, 220);
        borrowOweChart.setPrefSize(280, 220);

        // -------- MAIN TABLE --------
        TableView<String[]> table = new TableView<>();
        table.setPlaceholder(new Label("No transactions yet"));

        TableColumn<String[], String> colType = new TableColumn<>("Type");
        TableColumn<String[], String> colDetails = new TableColumn<>("Details");
        TableColumn<String[], String> colAmount = new TableColumn<>("Amount");
        TableColumn<String[], String> colDate = new TableColumn<>("Date & Time");

        colType.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[0]));
        colDetails.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[1]));
        colAmount.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[2]));
        colDate.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[3]));

        table.getColumns().addAll(colType, colDetails, colAmount, colDate);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefWidth(420);

        String btnStyle = "-fx-background-color: #C8E6C9; -fx-text-fill: #2E7D32; -fx-background-radius: 10;";

        // -------- ADD MONEY --------
        TextField txtAmount = new TextField();
        txtAmount.setPromptText("Add money");

        Button btnAddMoney = new Button("Add");
        btnAddMoney.setStyle(btnStyle);

        btnAddMoney.setOnAction(e -> {
            try {
                double amt = Double.parseDouble(txtAmount.getText());
                wallet.addMoney(amt);
                balanceCard.setText("Balance: ₹" + wallet.getCurrentBalance());
                updateGoal();
                txtAmount.clear();
            } catch (Exception ex) {
                showError("Invalid amount");
            }
        });

        // -------- EXPENSE --------
        DatePicker datePicker = new DatePicker(LocalDate.now());

        ComboBox<String> category = new ComboBox<>();
        category.getItems().addAll("Food", "Travel", "Recharge", "Shopping", "Other");
        category.setValue("Food");

        ComboBox<String> paymentMode = new ComboBox<>();
        paymentMode.getItems().addAll("Cash", "UPI", "Card");
        paymentMode.setValue("Cash");

        TextField txtExpense = new TextField();
        txtExpense.setPromptText("Expense");

        Button btnExpense = new Button("Add Expense");
        btnExpense.setStyle(btnStyle);

        btnExpense.setOnAction(e -> {
            try {
                double amt = Double.parseDouble(txtExpense.getText());

                if (amt > wallet.getCurrentBalance()) {
                    throw new Exception();
                }

                wallet.deductMoney(amt);
                monthlyExpense += amt;

                categoryTotals.put(category.getValue(),
                        categoryTotals.getOrDefault(category.getValue(), 0.0) + amt);

                balanceCard.setText("Balance: ₹" + wallet.getCurrentBalance());
                monthlyCard.setText("Monthly: ₹" + monthlyExpense);

                updateGoal();

                String dateTime = datePicker.getValue() + " " +
                        LocalDateTime.now().format(timeFormatter);

                Expense exp = new Expense(
                        amt,
                        dateTime,
                        category.getValue(),
                        paymentMode.getValue(),
                        ""
                );

                expenses.add(exp);

                SaveManager.saveExpenses(expenses);

                table.getItems().add(new String[]{
                        "Expense",
                        category.getValue() + " (" + paymentMode.getValue() + ")",
                        "₹" + amt,
                        dateTime
                });

                updateCharts(categoryChart, borrowOweChart);

                txtExpense.clear();

            } catch (Exception ex) {
                showError("Invalid expense");
            }
        });

        // -------- BORROW TABLE --------
        TableView<String[]> borrowTable = new TableView<>();
        TableColumn<String[], String> bName = new TableColumn<>("Name");
        TableColumn<String[], String> bAmt = new TableColumn<>("Amount");
        TableColumn<String[], String> bStatus = new TableColumn<>("Status");

        bName.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[0]));
        bAmt.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[1]));
        bStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[2]));

        borrowTable.getColumns().addAll(bName, bAmt, bStatus);
        borrowTable.setPrefHeight(160);
        borrowTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // -------- OWE TABLE --------
        TableView<String[]> oweTable = new TableView<>();
        TableColumn<String[], String> oName = new TableColumn<>("Name");
        TableColumn<String[], String> oAmt = new TableColumn<>("Amount");
        TableColumn<String[], String> oStatus = new TableColumn<>("Status");

        oName.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[0]));
        oAmt.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[1]));
        oStatus.setCellValueFactory(d -> new SimpleStringProperty(d.getValue()[2]));

        oweTable.getColumns().addAll(oName, oAmt, oStatus);
        oweTable.setPrefHeight(160);
        oweTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        VBox.setVgrow(borrowTable, Priority.ALWAYS);
        VBox.setVgrow(oweTable, Priority.ALWAYS);

        // -------- BORROW INPUT --------
        TextField txtBName = new TextField();
        txtBName.setPromptText("Add name");

        TextField txtBAmt = new TextField();
        txtBAmt.setPromptText("Add money");

        Button btnBorrow = new Button("Add Borrow");
        btnBorrow.setStyle(btnStyle);

        btnBorrow.setOnAction(e -> {
            try {
                double amt = Double.parseDouble(txtBAmt.getText());
                totalBorrow += amt;

                borrowCard.setText("Borrow: ₹" + totalBorrow);

                borrowTable.getItems().add(new String[]{
                        txtBName.getText(),
                        "₹" + amt,
                        "Pending"
                });

                updateCharts(categoryChart, borrowOweChart);

            } catch (Exception ex) {
                showError("Invalid borrow");
            }
        });

        // -------- OWE INPUT --------
        TextField txtOName = new TextField();
        txtOName.setPromptText("Add name");

        TextField txtOAmt = new TextField();
        txtOAmt.setPromptText("Add money");

        Button btnOwe = new Button("Add Owe");
        btnOwe.setStyle(btnStyle);

        btnOwe.setOnAction(e -> {
            try {
                double amt = Double.parseDouble(txtOAmt.getText());

                totalOwe += amt;
                wallet.deductMoney(amt);

                oweCard.setText("Owe: ₹" + totalOwe);

                oweTable.getItems().add(new String[]{
                        txtOName.getText(),
                        "₹" + amt,
                        "Pending"
                });

                updateCharts(categoryChart, borrowOweChart);

            } catch (Exception ex) {
                showError("Invalid owe");
            }
        });

        // -------- STATUS BUTTONS --------
        Button btnBorrowDone = new Button("Mark Paid");
        btnBorrowDone.setOnAction(e -> {
            int i = borrowTable.getSelectionModel().getSelectedIndex();
            if (i >= 0) {
                borrowTable.getItems().get(i)[2] = "Paid";
                borrowTable.refresh();
            }
        });

        Button btnOweDone = new Button("Mark Received");
        btnOweDone.setOnAction(e -> {
            int i = oweTable.getSelectionModel().getSelectedIndex();
            if (i >= 0) {
                oweTable.getItems().get(i)[2] = "Received";
                oweTable.refresh();
            }
        });

        VBox borrowBox = new VBox(5, new Label("Borrow List"), borrowTable, btnBorrowDone);
        VBox oweBox = new VBox(5, new Label("Owe List"), oweTable, btnOweDone);

        borrowBox.setStyle("-fx-background-color: white; -fx-padding: 10; -fx-background-radius: 10;");
        oweBox.setStyle("-fx-background-color: white; -fx-padding: 10; -fx-background-radius: 10;");

        VBox checklistBox = new VBox(15, borrowBox, oweBox);

        // -------- GOAL --------
        TextField txtGoal = new TextField();
        Button btnGoal = new Button("Set Goal");
        btnGoal.setStyle(btnStyle);

        btnGoal.setOnAction(e -> {
            try {
                savingGoal = Double.parseDouble(txtGoal.getText());
                updateGoal();
            } catch (Exception ex) {
                showError("Invalid goal");
            }
        });

        VBox statsBox = new VBox(10, lblGoal, txtGoal, btnGoal);
        statsBox.setStyle("-fx-background-color: white; -fx-padding: 10; -fx-background-radius: 10;");

        VBox inputBox = new VBox(10,
                new Label("Add Money"), txtAmount, btnAddMoney,
                new Label("Expense"), category, paymentMode, datePicker, txtExpense, btnExpense,
                new Label("Borrow"), txtBName, txtBAmt, btnBorrow,
                new Label("Owe"), txtOName, txtOAmt, btnOwe
        );

        inputBox.setPadding(new Insets(15));
        inputBox.setStyle("-fx-background-color: white; -fx-background-radius: 12;");

        VBox chartsBox = new VBox(20, categoryChart, borrowOweChart, statsBox, checklistBox);

        ScrollPane scroll = new ScrollPane(chartsBox);
        scroll.setFitToWidth(true);
        scroll.setPrefWidth(350);

        HBox rightPanel = new HBox(15, table, scroll);

        VBox root = new VBox(15, title, cards, new HBox(20, inputBox, rightPanel));
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #F5F7FA;");

        Scene scene = new Scene(root, 1100, 650);

        stage.setScene(scene);
        stage.setTitle("Expense Dashboard");
        stage.show();

        Thread t = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(10000);
                    if (AlertManager.checkSmallTransactionAlert(expenses)) {
                        Platform.runLater(() -> showError("Too many small expenses"));
                    }
                } catch (Exception ignored) {}
            }
        });

        t.setDaemon(true);
        t.start();
    }

    private void updateGoal() {
        lblGoal.setText("Saved: ₹" + wallet.getCurrentBalance() + " / ₹" + savingGoal);
    }

    private void updateCharts(PieChart categoryChart, PieChart borrowOweChart) {

        categoryChart.getData().clear();
        for (String key : categoryTotals.keySet()) {
            categoryChart.getData().add(new PieChart.Data(key, categoryTotals.get(key)));
        }

        borrowOweChart.getData().clear();

        if (totalBorrow == 0 && totalOwe == 0) {
            borrowOweChart.getData().add(new PieChart.Data("No Data", 1));
        } else {
            borrowOweChart.getData().add(new PieChart.Data("Borrow", totalBorrow));
            borrowOweChart.getData().add(new PieChart.Data("Owe", totalOwe));
        }

        applyPastelColors(categoryChart);
        applyPastelColors(borrowOweChart);
    }

    private void applyPastelColors(PieChart chart) {

        String[] pastelColors = {
                "#FFCDD2",
                "#BBDEFB",
                "#C8E6C9",
                "#FFF9C4",
                "#E1BEE7"
        };

        int i = 0;

        for (PieChart.Data data : chart.getData()) {
            final String color = pastelColors[i % pastelColors.length];

            data.nodeProperty().addListener((obs, oldNode, newNode) -> {
                if (newNode != null) {
                    newNode.setStyle("-fx-pie-color: " + color + ";");
                }
            });

            i++;
        }
    }

    private void showError(String msg) {
        new Alert(Alert.AlertType.WARNING, msg).showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}