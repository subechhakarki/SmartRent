package Controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

/** Keeps the documents renters attach to their applications. */
public class DocumentStore {

    private static final String FOLDER = "uploaded_documents";

    public static boolean isAllowed(String path) {
        return path.toLowerCase().matches(".*\\.(pdf|png|jpg|jpeg)");
    }

    /** Copies the file into the project and returns its relative path. */
    public static String save(String sourcePath) throws IOException {
        File source = new File(sourcePath);
        if (!source.isFile()) {
            throw new IOException("File not found: " + sourcePath);
        }
        if (!isAllowed(sourcePath)) {
            throw new IOException("Please attach a PDF, PNG or JPG file.");
        }
        File folder = new File(PropertyController.getProjectRoot(), FOLDER);
        Files.createDirectories(folder.toPath());
        String extension = sourcePath.substring(sourcePath.lastIndexOf('.')).toLowerCase();
        String relativePath = FOLDER + "/doc_" + java.util.UUID.randomUUID() + extension;
        Files.copy(source.toPath(), new File(PropertyController.getProjectRoot(), relativePath).toPath());
        return relativePath;
    }

    /** Returns the stored file, or null if the path is not one of our documents. */
    public static File find(String relativePath) {
        if (relativePath == null || !relativePath.matches(FOLDER + "/doc_[0-9a-f-]+\\.(pdf|png|jpg|jpeg)")) {
            return null;
        }
        File file = new File(PropertyController.getProjectRoot(), relativePath);
        return file.isFile() ? file : null;
    }

    public static void delete(String relativePath) {
        File file = find(relativePath);
        if (file != null) {
            file.delete();
        }
    }
}
