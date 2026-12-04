package com.example.lab14;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class HelloController {

    @FXML private TextField txtTitle;
    @FXML private ComboBox<String> cmbGenreInput;
    @FXML private TextField txtYear;
    @FXML private TextField txtRating;

    @FXML private TextField txtSearch;
    @FXML private ComboBox<String> cmbGenreFilter;

    @FXML private TableView<Movie> tableMovies;
    @FXML private TableColumn<Movie, String> colTitle;
    @FXML private TableColumn<Movie, String> colGenre;
    @FXML private TableColumn<Movie, Integer> colYear;
    @FXML private TableColumn<Movie, Double> colRating;

    @FXML private Label lblError;
    @FXML private Label lblStatus;
    @FXML private Button btnReset;
    @FXML private Button btnDelete;

    private final MovieService movieService = new MovieService();
    private ObservableList<Movie> masterData;
    private FilteredList<Movie> filteredData;

    @FXML
    public void initialize() {
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colGenre.setCellValueFactory(new PropertyValueFactory<>("genre"));
        colYear.setCellValueFactory(new PropertyValueFactory<>("year"));
        colRating.setCellValueFactory(new PropertyValueFactory<>("rating"));

        cmbGenreInput.setItems(FXCollections.observableArrayList(
                "Боевик", "Драма", "Комедия", "Фантастика", "Триллер", "Приключения", "Мультфильм"));
        cmbGenreFilter.setItems(FXCollections.observableArrayList(
                "Все жанры", "Боевик", "Драма", "Комедия", "Фантастика", "Триллер", "Приключения", "Мультфильм"));
        cmbGenreFilter.setValue("Все жанры");


        masterData = FXCollections.observableArrayList(movieService.getMovies());
        filteredData = new FilteredList<>(masterData, p -> true);

        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> applyFilter());
        cmbGenreFilter.valueProperty().addListener((obs, oldVal, newVal) -> applyFilter());

        SortedList<Movie> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(tableMovies.comparatorProperty());
        tableMovies.setItems(sortedData);

        tableMovies.setPlaceholder(new Label("Фильмы не найдены. Измените условия поиска или добавьте новый фильм."));
        btnReset.setTooltip(new Tooltip("Очистить строку поиска и выбрать все жанры"));
        btnDelete.setTooltip(new Tooltip("Удалить выделенный в таблице фильм"));

        updateStatus();
    }

    private void applyFilter() {
        String query = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();
        String selectedGenre = cmbGenreFilter.getValue();

        filteredData.setPredicate(movie -> {
            boolean matchesTitle = query.isEmpty() || movie.getTitle().toLowerCase().contains(query);
            boolean matchesGenre = selectedGenre == null || selectedGenre.equals("Все жанры")
                    || movie.getGenre().equalsIgnoreCase(selectedGenre);
            return matchesTitle && matchesGenre;
        });
        updateStatus();
    }

    @FXML
    protected void onAddMovie() {
        lblError.setText("");
        try {
            Movie added = movieService.addMovie(
                    txtTitle.getText(),
                    cmbGenreInput.getValue(),
                    txtYear.getText(),
                    txtRating.getText()
            );
            masterData.add(added);
            txtTitle.clear();
            txtYear.clear();
            txtRating.clear();
            cmbGenreInput.setValue(null);
            updateStatus();
        } catch (IllegalArgumentException e) {
            lblError.setText("Ошибка: " + e.getMessage());
            if (txtTitle.getText().trim().isEmpty()) {
                txtTitle.requestFocus();
            }
        }
    }

    @FXML
    protected void onDeleteMovie() {
        lblError.setText("");
        Movie selected = tableMovies.getSelectionModel().getSelectedItem();
        if (selected == null) {
            lblError.setText("Ошибка: Выберите фильм в таблице для удаления!");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
                "Вы действительно хотите удалить фильм «" + selected.getTitle() + "»?",
                ButtonType.YES, ButtonType.NO);
        alert.setTitle("Подтверждение удаления");
        alert.setHeaderText(null);

        if (alert.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
            movieService.deleteMovie(selected);
            masterData.remove(selected);
            updateStatus();
        }
    }

    @FXML
    protected void onResetFilters() {
        txtSearch.clear();
        cmbGenreFilter.setValue("Все жанры");
        lblError.setText("");
    }

    private void updateStatus() {
        lblStatus.setText("Показано фильмов: " + filteredData.size() + " из " + masterData.size());
    }
}
