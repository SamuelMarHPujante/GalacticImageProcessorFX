package galactic.fx;

import java.io.File;
import java.nio.file.Path;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.DirectoryChooser;

public class GalacticController {
    //region FXML variable elements
    @FXML private Button chooseFolderButton;
    @FXML private Button startButton;
    @FXML private Button openReportButton;
    @FXML private Label folderLabel;
    @FXML private Label statusLabel;
    @FXML private Label imagesFoundLabel;
    @FXML private Label successfulLabel;
    @FXML private Label failedLabel;
    @FXML private Label totalTimeLabel;

    @FXML private ProgressBar sequentialBar;
    @FXML private Label sequentialCount;
    @FXML private Label sequentialTime;

    @FXML private ProgressBar directThreadsBar;
    @FXML private Label directThreadsCount;
    @FXML private Label directThreadsTime;

    @FXML private ProgressBar executorBar;
    @FXML private Label executorCount;
    @FXML private Label executorTime;

    @FXML private ProgressBar callableBar;
    @FXML private Label callableCount;
    @FXML private Label callableTime;

    @FXML private ProgressBar completableFutureBar;
    @FXML private Label completableFutureCount;
    @FXML private Label completableFutureTime;

    @FXML private TableView<ResultRow> resultsTable;
    @FXML private TableColumn<ResultRow, String> modeColumn;
    @FXML private TableColumn<ResultRow, String> fileColumn;
    @FXML private TableColumn<ResultRow, Number> timeColumn;
    //endregion

    private Path inputDirectory;
    private Path reportPath;

    // TODO 2: Declare the Service and any per-run state you need.
    // TODO 2: Create a fresh Task for each run. Discover images, run the five
    //         modes in order, and generate the report after the last mode.
    // TODO 3: Add a JavaFX-side method to append a result row and update counts.
    //         Keep status and error details in your original ImageResult.
    // TODO 4: Add a method to reset the screen and another to update mode times.
    // TODO 5: Add handlers for successful completion and batch-level failure.

    @FXML
    private void initialize() {
        // TODO 1: Connect Mode, Input file and Time (ms) to the ResultRow accessors.
        // TODO 2: Create the Service and bind its message to the status label.
        // TODO 5: Register lifecycle handlers; restore controls on completion.
    }

    @FXML
    private void chooseFolder(ActionEvent event) {
        // TODO 1: Use a DirectoryChooser. Save and display the selected path.
        //         Enable Start only when an input folder has been selected.
        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle("Select a folder");
        chooser.setInitialDirectory(new File(System.getProperty("user.home")));

        File folder = chooser.showDialog(null);
        if (folder != null) {
            String folderPath = folder.getAbsolutePath();
            inputDirectory = Path.of(folderPath);
            folderLabel.setText(folderPath);
            startButton.setDisable(false);
        }
    }

    @FXML
    private void startProcessing(ActionEvent event) {
        // TODO 2: Capture the input directory and start the Service.
        // TODO 4: Clear results, counts, bars and times before a new run.
        //         Disable folder selection and Start while running.
    }

    @FXML
    private void openReport(ActionEvent event) {
        // TODO 5: Open the report created by the current run.
    }
}
