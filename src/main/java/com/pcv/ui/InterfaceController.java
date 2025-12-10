package com.pcv.ui;

import com.pcv.algoritmos.Algoritmo;
import com.pcv.algoritmos.AlgoritmoGenetico;
import com.pcv.algoritmos.AlgoritmoGenetico.TipoMutacao;
import com.pcv.algoritmos.ForcaBruta;
import com.pcv.model.Grafo;
import com.pcv.model.Individuo;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import java.io.File;
import java.io.IOException;

public class InterfaceController {

    @FXML private Button btnCarregar;
    @FXML private Button btnCarregarTexto;
    @FXML private TextArea txtEntrada;
    @FXML private Label lblArquivo;
    @FXML private ComboBox<TipoMutacao> comboMutacao;

    // Botões
    @FXML private Button btnForcaBruta;
    @FXML private Button btnGenetico;
    @FXML private Button btnLimpar;

    @FXML private TableView<ResultadoRow> tabelaResultados;
    @FXML private TableColumn<ResultadoRow, String> colAlgoritmo;
    @FXML private TableColumn<ResultadoRow, String> colCusto;
    @FXML private TableColumn<ResultadoRow, String> colTempo;
    @FXML private TableColumn<ResultadoRow, String> colCaminho;

    @FXML private Pane paneGrafo;

    private Grafo grafoAtual;
    private ObservableList<ResultadoRow> listaResultados = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        comboMutacao.getItems().setAll(TipoMutacao.values());
        comboMutacao.getSelectionModel().selectFirst();

        btnCarregar.setOnAction(e -> carregarArquivo());
        btnCarregarTexto.setOnAction(e -> carregarTexto());

        btnForcaBruta.setOnAction(e -> executarForcaBruta());
        btnGenetico.setOnAction(e -> executarGenetico());
        btnLimpar.setOnAction(e -> listaResultados.clear());

        configurarTabela();
    }

    private void configurarTabela() {
        colAlgoritmo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().algoritmo));
        colCusto.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().custo));
        colTempo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().tempo));

        // Configuração especial para a coluna Caminho (Tooltip)
        colCaminho.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().caminho));
        colCaminho.setCellFactory(column -> new TableCell<ResultadoRow, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty) {
                    setText(null);
                    setTooltip(null);
                } else {
                    setText(item);
                    // Cria um balãozinho que mostra o texto todo ao passar o mouse
                    Tooltip tooltip = new Tooltip(item);
                    tooltip.setPrefWidth(400);
                    tooltip.setWrapText(true);
                    setTooltip(tooltip);
                }
            }
        });

        tabelaResultados.setItems(listaResultados);

        // Evento de Clique Simples (Desenha) e Duplo (Abre Detalhes)
        tabelaResultados.setRowFactory(tv -> {
            TableRow<ResultadoRow> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty()) {
                    ResultadoRow rowData = row.getItem();
                    // Clique simples: Desenha o grafo
                    desenharGrafo(rowData.individuo);

                    // Duplo clique: Abre popup com texto completo
                    if (event.getClickCount() == 2) {
                        mostrarDetalhesCaminho(rowData);
                    }
                }
            });
            return row;
        });
    }

    private void mostrarDetalhesCaminho(ResultadoRow row) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Detalhes da Execução");

        // ATUALIZADO: Agora mostra o Tempo no cabeçalho também
        alert.setHeaderText("Algoritmo: " + row.algoritmo +
                "\nCusto Total: " + row.custo +
                "\nTempo: " + row.tempo + " ms");

        // Cria uma area de texto copiável
        TextArea textArea = new TextArea(row.caminho);
        textArea.setEditable(false);
        textArea.setWrapText(true);
        textArea.setMaxWidth(Double.MAX_VALUE);
        textArea.setMaxHeight(Double.MAX_VALUE);

        GridPane.setVgrow(textArea, Priority.ALWAYS);
        GridPane.setHgrow(textArea, Priority.ALWAYS);

        GridPane expContent = new GridPane();
        expContent.setMaxWidth(Double.MAX_VALUE);
        expContent.add(new Label("Caminho completo (Sequência de Cidades):"), 0, 0);
        expContent.add(textArea, 0, 1);

        alert.getDialogPane().setContent(expContent);
        alert.showAndWait();
    }

    private void carregarArquivo() {
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Texto", "*.txt"));
        File f = fc.showOpenDialog(btnCarregar.getScene().getWindow());
        if (f != null) {
            try {
                grafoAtual = new Grafo();
                grafoAtual.carregarDeArquivo(f);
                atualizarTela("Arquivo: " + f.getName());
            } catch (IOException ex) { mostrarErro(ex.getMessage()); }
        }
    }

    private void carregarTexto() {
        String txt = txtEntrada.getText();
        if (txt == null || txt.trim().isEmpty()) { mostrarErro("Texto vazio."); return; }
        try {
            grafoAtual = new Grafo();
            grafoAtual.carregarDeTexto(txt);
            atualizarTela("Texto Manual");
        } catch (Exception ex) { mostrarErro("Formato inválido."); }
    }

    private void atualizarTela(String origem) {
        lblArquivo.setText(origem + " (" + grafoAtual.getNumeroVertices() + " nós)");
        btnForcaBruta.setDisable(false);
        btnGenetico.setDisable(false);

        if (grafoAtual.getNumeroVertices() > 13) {
            btnForcaBruta.setStyle("-fx-background-color: #cccccc; -fx-text-fill: #666666;");
            btnForcaBruta.setTooltip(new Tooltip("Cuidado: Muito lento para > 13 cidades"));
        } else {
            btnForcaBruta.setStyle("");
            btnForcaBruta.getStyleClass().setAll("btn", "btn-danger");
        }

        listaResultados.clear();
        paneGrafo.getChildren().clear();
    }

    private void executarForcaBruta() {
        if (grafoAtual == null) return;
        if (grafoAtual.getNumeroVertices() > 14) {
            mostrarErro("Muitas cidades (" + grafoAtual.getNumeroVertices() + "). Força bruta pode travar ou demorar muito.");
        }
        rodar(new ForcaBruta(), "Força Bruta");
    }

    private void executarGenetico() {
        if (grafoAtual == null) return;
        TipoMutacao tm = comboMutacao.getValue();
        rodar(new AlgoritmoGenetico(tm), "AG (" + tm + ")");
    }

    private void rodar(Algoritmo algo, String nome) {
        long ini = System.nanoTime();

        Individuo res = algo.executar(grafoAtual);

        long fim = System.nanoTime();
        double ms = (fim - ini) / 1_000_000.0;

        if (res != null) {
            ResultadoRow row = new ResultadoRow(nome, String.format("%.2f", res.getCustoTotal()), String.format("%.4f", ms), res.toString(), res);
            listaResultados.add(row);
            tabelaResultados.getSelectionModel().select(row);
            tabelaResultados.scrollTo(row);
            desenharGrafo(res);
        }
    }

    private void desenharGrafo(Individuo ind) {
        paneGrafo.getChildren().clear();
        int n = grafoAtual.getNumeroVertices();
        double cx = paneGrafo.getWidth() / 2, cy = paneGrafo.getHeight() / 2;
        double r = Math.min(cx, cy) - 40; if(r<50) r=50;
        double[][] pos = new double[n][2];

        for(int i=0; i<n; i++) {
            double ang = 2 * Math.PI * i / n - Math.PI/2;
            pos[i][0] = cx + r * Math.cos(ang);
            pos[i][1] = cy + r * Math.sin(ang);
        }

        int[] g = ind.getGenes();
        for(int i=0; i<n; i++) {
            int o = g[i], d = g[(i+1)%n];
            Line l = new Line(pos[o][0], pos[o][1], pos[d][0], pos[d][1]);
            l.setStroke(Color.CORNFLOWERBLUE); l.setStrokeWidth(2);
            paneGrafo.getChildren().add(l);
        }
        for(int i=0; i<n; i++) {
            Circle c = new Circle(pos[i][0], pos[i][1], 15, Color.LIGHTGRAY);
            c.setStroke(Color.DARKGRAY);
            Text t = new Text(String.valueOf(i));
            t.setX(pos[i][0]-4); t.setY(pos[i][1]+4);
            paneGrafo.getChildren().addAll(c, t);
        }
    }

    private void mostrarErro(String m) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setContentText(m); a.show();
    }

    public static class ResultadoRow {
        public String algoritmo, custo, tempo, caminho;
        public Individuo individuo;
        public ResultadoRow(String a, String c, String t, String cam, Individuo i) {
            this.algoritmo = a; this.custo = c; this.tempo = t; this.caminho = cam; this.individuo = i;
        }
    }
}