package mm.prog2.exercises.set08;

import java.io.File;
import java.io.IOException;
/**
 * Prints recursively all files which are contained in
 * the current directory or in sub-directories.
 * @author Reinhard Schiedermeier, Ruediger Lunde
 */


public class FlexibleFileTreeWalker{
    /*
    public static void main(String[] args) throws IOException {
        FileProcessor defaultFileProcessor = new DefaultFileProcessor();
        new FlexibleFileTreeWalker(defaultFileProcessor).walk(".");
    }

     */

    public void walk(String pathname) throws IOException {
        File[] files = new File(pathname).listFiles();
        if (files != null) {
            for (File file : files)
                if (file.isDirectory())
                    walk(file.getCanonicalPath());
                else
                    fileProcessor.process(file);
        }
    }

    private final FileProcessor fileProcessor;
    public FlexibleFileTreeWalker(FileProcessor fileProcessor){
        this.fileProcessor = fileProcessor;
    }


}