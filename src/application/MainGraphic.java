package application;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class MainGraphic extends Application {

    private static final double RADIUS = 20; // Raio do objeto

    // Gráficos
    private XYChart.Series<Number, Number> heightSeries;
    private XYChart.Series<Number, Number> velocitySeries;

    // Variáveis de simulação
    private double g = 9.81; // Gravidade padrão
    private double airDensity = 1.225; // Densidade padrão (Terra)
    private double Cd = 0.47; // Cd padrão (esfera)
    private double area = Math.PI * RADIUS * RADIUS / 10000.0; // Área inicial (m²)
    private double mass = 1.0;
    private double initialHeight = 300.0;
    private String objectName = "Esfera";
    private boolean withAirResistance = false;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Simulação de Queda Livre");

        // Campo para nome
        TextField nameField = new TextField();
        nameField.setPromptText("Nome");
        nameField.setPrefWidth(80);

        // Campo para massa
        TextField massField = new TextField();
        massField.setPromptText("Massa (kg)");
        massField.setPrefWidth(80);

        // Campo para altura
        TextField heightField = new TextField();
        heightField.setPromptText("Altura (m)");
        heightField.setPrefWidth(80);

        // Campo para área
        TextField areaField = new TextField();
        areaField.setPromptText("Área (m²)");
        areaField.setPrefWidth(80);

        // Checkbox resistência do ar
        CheckBox airResistanceCheck = new CheckBox("Resistência do ar");

        // Botões planetas
        ToggleGroup planetGroup = new ToggleGroup();
        RadioButton earthBtn = new RadioButton("Terra");
        RadioButton marsBtn = new RadioButton("Marte");
        RadioButton venusBtn = new RadioButton("Vênus");
        RadioButton moonBtn = new RadioButton("Lua");
        earthBtn.setToggleGroup(planetGroup);
        marsBtn.setToggleGroup(planetGroup);
        venusBtn.setToggleGroup(planetGroup);
        moonBtn.setToggleGroup(planetGroup);
        earthBtn.setSelected(true);

        // Botões para escolher Cd
        ToggleGroup shapeGroup = new ToggleGroup();
        RadioButton sphereBtn = new RadioButton("Esfera (0.47)");
        RadioButton cubeBtn = new RadioButton("Cubo (1.05)");
        RadioButton coneBtn = new RadioButton("Cone (0.50)");
        RadioButton parachuteBtn = new RadioButton("Paraquedas (1.75)");
        sphereBtn.setToggleGroup(shapeGroup);
        cubeBtn.setToggleGroup(shapeGroup);
        coneBtn.setToggleGroup(shapeGroup);
        parachuteBtn.setToggleGroup(shapeGroup);
        sphereBtn.setSelected(true);

        // Botão de iniciar/reiniciar
        Button startButton = new Button("Iniciar / Reiniciar");

        VBox controls = new VBox(10,
                new Label("Configurações:"),
                nameField, massField, heightField, areaField,
                airResistanceCheck,
                new Label("Planeta:"), earthBtn, marsBtn, venusBtn, moonBtn,
                new Label("Forma do objeto:"), sphereBtn, cubeBtn, coneBtn, parachuteBtn,
                startButton
        );
        controls.setPadding(new Insets(10));

        // Gráfico altura x tempo
        NumberAxis timeAxis1 = new NumberAxis();
        NumberAxis heightAxis = new NumberAxis();
        timeAxis1.setLabel("Tempo (s)");
        heightAxis.setLabel("Altura (m)");
        LineChart<Number, Number> heightChart = new LineChart<>(timeAxis1, heightAxis);
        heightChart.setTitle("Altura x Tempo");
        heightSeries = new XYChart.Series<>();
        heightSeries.setName("Altura");
        heightChart.getData().add(heightSeries);

        // Gráfico velocidade x tempo
        NumberAxis timeAxis2 = new NumberAxis();
        NumberAxis velocityAxis = new NumberAxis();
        timeAxis2.setLabel("Tempo (s)");
        velocityAxis.setLabel("Velocidade (m/s)");
        LineChart<Number, Number> velocityChart = new LineChart<>(timeAxis2, velocityAxis);
        velocityChart.setTitle("Velocidade x Tempo");
        velocitySeries = new XYChart.Series<>();
        velocitySeries.setName("Velocidade");
        velocityChart.getData().add(velocitySeries);

        VBox charts = new VBox(10, heightChart, velocityChart);

        Pane simulationPane = new Pane();
        simulationPane.setPrefSize(600, 400);
        simulationPane.setStyle("-fx-background-color: lightblue;");

        Circle ball = new Circle(RADIUS, Color.RED);
        Line ground = new Line(0, 380, 600, 380);
        ground.setStroke(Color.BLACK);
        ground.setStrokeWidth(5);

        simulationPane.getChildren().addAll(ground, ball);

        HBox root = new HBox(10, controls, simulationPane, charts);
        Scene scene = new Scene(root, 1200, 600);

        primaryStage.setScene(scene);
        primaryStage.show();

        // Ação do botão iniciar
        startButton.setOnAction(e -> {
            // Reseta séries
            heightSeries.getData().clear();
            velocitySeries.getData().clear();

            // Pega valores do usuário
            objectName = nameField.getText().isEmpty() ? "Esfera" : nameField.getText();
            try {
                mass = Double.parseDouble(massField.getText());
            } catch (Exception ex) {
                mass = 1.0;
            }
            try {
                initialHeight = Double.parseDouble(heightField.getText());
            } catch (Exception ex) {
                initialHeight = 300.0;
            }
            try {
                area = Double.parseDouble(areaField.getText());
            } catch (Exception ex) {
                area = Math.PI * RADIUS * RADIUS / 10000.0;
            }
            withAirResistance = airResistanceCheck.isSelected();

            // Planeta
            if (earthBtn.isSelected()) {
                g = 9.81; airDensity = 1.225;
            } else if (marsBtn.isSelected()) {
                g = 3.71; airDensity = 0.020;
            } else if (venusBtn.isSelected()) {
                g = 8.87; airDensity = 65.0;
            } else if (moonBtn.isSelected()) {
                g = 1.62; airDensity = 0.0;
            }

            // Forma
            if (sphereBtn.isSelected()) Cd = 0.47;
            else if (cubeBtn.isSelected()) Cd = 1.05;
            else if (coneBtn.isSelected()) Cd = 0.50;
            else if (parachuteBtn.isSelected()) Cd = 1.75;

            // Posição inicial
            double groundY = 380;
            double startY = groundY - initialHeight - RADIUS;
            ball.setCenterX(300);
            ball.setCenterY(startY);

            // Simulação
            new AnimationTimer() {
                double time = 0;
                double y = initialHeight;
                double v = 0;
                long lastUpdate = -1;

                @Override
                public void handle(long now) {
                    if (lastUpdate > 0) {
                        double dt = (now - lastUpdate) / 1e9;

                        // Forças
                        double weight = mass * g;
                        double drag = 0;
                        if (withAirResistance) {
                            drag = 0.5 * Cd * airDensity * area * v * v;
                            drag *= Math.signum(v);
                        }

                        double Fnet = weight - drag;
                        double a = Fnet / mass;

                        v += a * dt;
                        y -= v * dt; // altura

                        time += dt;

                        // Atualiza gráficos
                        heightSeries.getData().add(new XYChart.Data<>(time, Math.max(0, y)));
                        velocitySeries.getData().add(new XYChart.Data<>(time, v));

                        // Atualiza posição na tela
                        ball.setCenterY(groundY - y - RADIUS);

                        if (y <= 0) {
                            stop();
                        }
                    }
                    lastUpdate = now;
                }
            }.start();
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}