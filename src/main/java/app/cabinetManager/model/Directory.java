package app.cabinetManager.model;

import app.cabinetManager.interfaces.Folder;
import app.cabinetManager.interfaces.MultiFolder;
import app.cabinetManager.model.util.Size;

import java.util.List;

public class Directory implements MultiFolder {

    private String name;
    private String size;
    private List<Folder> folders;

    public Directory(String name, Size size, List<Folder> folders) {
        this.folders = folders;
        this.name = name;
        this.size = size.toString();
    }

    @Override
    public List<Folder> getFolders() {
        return folders;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getSize() {
       return this.size;
    }
}
