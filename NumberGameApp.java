package ca.bcit.comp2522.termproject.NumberGame;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Optional;

public class NumberGameApp extends Application {

    // ---------------- NUMERIC CONSTANTS ----------------
    private static final int GRID_ROWS = 4;
    private static final int GRID_COLS = 5;

    private static final int WINDOW_WIDTH = 520;
    private static final int WINDOW_HEIGHT = 340;

    private static final int GRID_PADDING = 10;
    private static final int GRID_HGAP = 5;
    private static final int GRID_VGAP = 5;

    private static final int BUTTON_WIDTH = 90;
    private static final int BUTTON_HEIGHT = 50;

    private static final int TOP_PADDING = 5;
    private static final int TOP_SPACING = 5;

    private static final int BOTTOM_PADDING = 5;
    private static final int BOTTOM_SPACING = 5;
    private static final int BOTTOM_BUTTON_SPACING = 10;

    private static final double ZERO_AVERAGE = 0.0;

    // ---------------- INSTANCE VARIABLES ----------------
    private Stage stage;
    private NumberGame model;
    private Button[][] gridButtons;

    private Label currentNumberLabel;
    private Label statusLabel;
    private Label statsLabel;

    private int gamesPlayed;
    private int gamesWon;
    private int gamesLost;
    private int totalPlacements;
    private int placementsThisGame;
    private boolean gameOver;

    @Override
    public void start(Stage primaryStage) {

        statsLabel = new Label("Stats will appear here.");

        model = new NumberGame();
        gridButtons = new Button[GRID_ROWS][GRID_COLS];

        BorderPane root = new BorderPane();

        root.setCenter(createGridPane());
        root.setTop(createTopBox());
        root.setBottom(createBottomBox(primaryStage));

        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        primaryStage.setTitle("20-Number Challenge");
        primaryStage.setScene(scene);
        primaryStage.show();
        this.stage = primaryStage;

        startNewGame();
    }

    private GridPane createGridPane() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(GRID_PADDING));
        grid.setHgap(GRID_HGAP);
        grid.setVgap(GRID_VGAP);
        grid.setAlignment(Pos.CENTER);

        for (int row = 0; row < GRID_ROWS; row++) {
            for (int col = 0; col < GRID_COLS; col++) {
                Button btn = new Button("[]");
                btn.setStyle(
                        "-fx-background-color: linear-gradient(#fdfdff, #dde8ff);" +
                                "-fx-border-color: #a0a0a0;" +
                                "-fx-border-radius: 3;" +
                                "-fx-background-radius: 3;"
                );

                btn.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
                final int r = row;
                final int c = col;

                btn.setOnAction(e -> handleCellClick(r, c));

                grid.add(btn, col, row);
                gridButtons[row][col] = btn;
            }
        }

        return grid;
    }

    private VBox createTopBox() {
        VBox v = new VBox(TOP_SPACING);
        v.setPadding(new Insets(TOP_PADDING));
        v.setAlignment(Pos.CENTER);

        currentNumberLabel = new Label("Next number: - Select a slot");
        statusLabel = new Label();

        v.getChildren().addAll(currentNumberLabel, statusLabel);
        return v;
    }

    private VBox createBottomBox(Stage stage) {
        VBox v = new VBox(BOTTOM_SPACING);
        v.setPadding(new Insets(BOTTOM_PADDING));

        return v;
    }

    private void startNewGame() {
        model.resetGrid();
        placementsThisGame = 0;
        gameOver = false;

        for (int r = 0; r < GRID_ROWS; r++) {
            for (int c = 0; c < GRID_COLS; c++) {
                gridButtons[r][c].setText("[]");
            }
        }

        statusLabel.setText("New game started. Place the numbers in ascending order.");
        generateNextNumber();
        updateStatsLabel();
    }

    private void generateNextNumber() {
        model.getNextRandom();
        currentNumberLabel.setText("Next number: " +
                model.getCurrentNumber() +
                " - Select a slot.");

        if (!model.canPlaceAnywhere()) {
            handleLoss("No valid moves for number " + model.getCurrentNumber() + ". You lost!");
        }
    }

    private void handleCellClick(int row, int col) {
        if (gameOver) {
            return;
        }

        if (!gridButtons[row][col].getText().isEmpty() &&
                !gridButtons[row][col].getText().equalsIgnoreCase("[]")){
            statusLabel.setText("That square is already used. Choose another one.");
            return;
        }

        if (!model.canPlace(row, col)) {
            handleLoss("Invalid placement, the number must be in ascending order!");
            return;
        }

        model.place(row, col);
        placementsThisGame++;
        totalPlacements++;

        gridButtons[row][col].setText(String.valueOf(model.getValueAt(row, col)));

        if (model.isBoardFull()) {
            handleWin("You filled the board in perfect ascending order! You won!");
            return;
        }

        statusLabel.setText("Good move! Now place the next number.");
        generateNextNumber();
        updateStatsLabel();
    }

    private void handleWin(String message) {
        gameOver = true;
        gamesPlayed++;
        gamesWon++;
        updateStatsLabel();
        showEndOfGameDialog("You Win!", message + "\n\n" + buildStatsMessage());
    }

    private void handleLoss(String message) {
        gameOver = true;
        gamesPlayed++;
        gamesLost++;
        updateStatsLabel();
        showEndOfGameDialog("Game Over!", message + "\n\n" + buildStatsMessage());
    }

    private void updateStatsLabel() {
        double avg = (gamesPlayed == 0)
                ? ZERO_AVERAGE
                : (double) totalPlacements / gamesPlayed;

        statsLabel.setText(
                "Games played: " + gamesPlayed +
                        "   Wins: " + gamesWon +
                        "   Losses: " + gamesLost +
                        "   Total placements: " + totalPlacements +
                        "   Avg placements/game: " + String.format("%.2f", avg)
        );
    }

    private String buildStatsMessage() {
        double avg = (gamesPlayed == 0)
                ? ZERO_AVERAGE
                : (double) totalPlacements / gamesPlayed;

        return "You have played " + gamesPlayed + " game(s).\n" +
                "Wins: " + gamesWon + "\n" +
                "Losses: " + gamesLost + "\n" +
                "Total successful placements: " + totalPlacements + "\n" +
                "Average placements per game: " + String.format("%.2f", avg);
    }

    private void showInfo(String title, String msg) {
        Alert a = new Alert(AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }

    private void showEndOfGameDialog(String title, String message) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        ButtonType tryAgainType = new ButtonType("Try Again");
        ButtonType quitType = new ButtonType("Quit");

        alert.getButtonTypes().setAll(tryAgainType, quitType);

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == tryAgainType) {
            startNewGame();
        } else {
            stage.close(); // closes app properly
        }
    }


    public static void main(String[] args) {
        launch(args);
    }
}

