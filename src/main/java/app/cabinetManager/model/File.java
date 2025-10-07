package app.cabinetManager.model;

import app.cabinetManager.interfaces.Folder;
import app.cabinetManager.model.util.Size;

public class File implements Folder {

    private String name;
    private Size size;

    public File(String name, Size size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getSize() {
        return this.size.toString();
    }
}
