package app.cabinetManager;

import app.cabinetManager.interfaces.Folder;
import app.cabinetManager.model.Directory;
import app.cabinetManager.model.File;
import app.cabinetManager.model.util.Size;
import app.cabinetManager.service.FileCabinet;

import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        File image1 = new File("photo_small", Size.SMALL);
        File doc1 = new File("report_medium", Size.MEDIUM);
        File video1 = new File("movie_large", Size.LARGE);
        File image2 = new File("vacation_small", Size.SMALL);

        Directory vacationFolder = new Directory("Holidays", Size.MEDIUM, List.of(image2));
        Directory documentsFolder = new Directory("Documents", Size.LARGE, List.of(doc1, vacationFolder));
        Directory rootFolder = new Directory("My_Cabinet", Size.LARGE, List.of(image1, video1, documentsFolder));

        List<Folder> initialFolders = List.of(rootFolder);

        FileCabinet cabinet = new FileCabinet(initialFolders);

        System.out.println("Liczba wszystkich obiektów: " + cabinet.count());

        Optional<Folder> foundFolder = cabinet.findFolderByName("Holidays");
        boolean isFound = foundFolder.isPresent();
        System.out.println("Znaleziono folder 'Holidays': " + isFound);

        List<Folder> smallFolders = cabinet.findFoldersBySize(Size.SMALL.toString());
        System.out.println("Liczba folderów 'SMALL': " + smallFolders.size());
        ;
    }
}
