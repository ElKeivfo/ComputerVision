import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javafx.application.Application;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.stage.Stage;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Size;
import org.opencv.highgui.HighGui;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

public class GaussianBlurExample extends Application {
    public void start(Stage stage) {
        // Load the OpenCV core library
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);

        String file = "sailboat.pgm"; // Replace with your image file path
        Mat src = Imgcodecs.imread(file);

        // Create a destination matrix
        Mat dst = new Mat(src.rows(), src.cols(), src.type());

        // Apply GaussianBlur on the image
        Imgproc.GaussianBlur(src, dst, new Size(15, 15), 0);

        // Convert the matrix to a JavaFX writable image
        WritableImage writableImage = SwingFXUtils.toFXImage(HighGui.toBufferedImage(dst), null);

        // Display the blurred image
        ImageView imageView = new ImageView(writableImage);
        imageView.setX(10);
        imageView.setY(10);
        imageView.setFitWidth(575);
        imageView.setPreserveRatio(true);

        // Set up the scene
        Group root = new Group(imageView);
        Scene scene = new Scene(root, 595, 400);
        stage.setTitle("Gaussian Blur Example");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}