import fileSystem.Directory;
import fileSystem.File;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Directory directory=new Directory("directory1");
        directory.add(new File("file11"));

        Directory directory2=new Directory("directory12");
        directory2.add(new Directory("Directory21"));
        directory2.add(new File("File22"));
        directory.add(directory2);

        directory.search("file11");

    }
}