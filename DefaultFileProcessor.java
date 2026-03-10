package mm.prog2.exercises.set08;

import java.io.File;
import java.io.IOException;

public class DefaultFileProcessor implements FileProcessor{
    @Override
    public void process(File file) throws IOException {
        System.out.printf("%-100s%6d%n", file.getCanonicalPath(),
                file.length());
    }

}
