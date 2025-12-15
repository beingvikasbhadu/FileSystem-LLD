package fileSystem;

public class File extends FileSystem{

    public File(String name) {
        super(name);
    }

    @Override
    public void search(String name) {
        if(this.name.equals(name))
            System.out.println("This is a file having name:"+name);
    }
}
