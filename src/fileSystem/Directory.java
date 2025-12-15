package fileSystem;


import java.util.ArrayList;
import java.util.List;

public class Directory extends FileSystem {
   List<FileSystem> fileSystemList;
    public Directory(String name) {
        super(name);
        fileSystemList=new ArrayList<>();
    }

    public void add(FileSystem fileSystem)
    {
        this.fileSystemList.add(fileSystem);
    }
    @Override
    public void search(String name)
    {
        if(this.name.equals(name))
            System.out.println("this is a directory having name:"+name);
        else
        {
            for(FileSystem fileSystem: fileSystemList)
                 fileSystem.search(name);
        }
    }
}
