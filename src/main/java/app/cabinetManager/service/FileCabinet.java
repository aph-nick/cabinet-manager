package app.cabinetManager.service;

import app.cabinetManager.interfaces.Cabinet;
import app.cabinetManager.interfaces.Folder;
import app.cabinetManager.interfaces.MultiFolder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class FileCabinet implements Cabinet {

    private final List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders;
    }

    private Stream<Folder> getFlatFolders(List<Folder> folders) {
        return folders.stream().flatMap(folder -> {
            if(folder instanceof MultiFolder multiFolder) {
                List<Folder> all = new ArrayList<>();

                // dodaje rowniez nadrzedny multifolder jako folder
                all.add(folder);

                // rekurencja w razie gdyby MultiFolder byl na List<Folder> innego MultiFolderu
                all.addAll(getFlatFolders(multiFolder.getFolders()).toList());
                return all.stream();
            } else {
                return Stream.of(folder);
            }
        });
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return getFlatFolders(folders).filter(
                folder -> folder.getName().equals(name)).findFirst();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        return getFlatFolders(folders).filter(
                folder -> folder.getSize().equals(size)
        ).toList();
    }

    @Override
    public int count() {
        List<Folder> allFolders = getFlatFolders(folders).toList();
        return  allFolders.size();
    }
}
