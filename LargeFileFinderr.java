package mm.prog2.exercises.set08;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class LargeFileFinderr {
    public static void main(String[] args) throws IOException {
        FileProcessor specialFileProcessor = new LargeFileFinderr().new SpecialFileProcessor();
        FlexibleFileTreeWalker flexibleFileTreeWalker = new FlexibleFileTreeWalker(specialFileProcessor);
        flexibleFileTreeWalker.walk(".");
        LargeFileFinderr.SpecialFileProcessor.sortedList();
    }
    class SpecialFileProcessor implements FileProcessor{
        static ArrayList<File> filelist = new ArrayList<File>();
        @Override
        public void process(File file) throws IOException {
            filelist.add(file);
        }

        static void sortedList() throws IOException {

            Collections.sort(filelist, new Comparator<File>() {
                @Override
                public int compare(File file2, File file1) {
                    return Long.compare(file1.length(), file2.length());
                }
            });



            for(File file : filelist){
                System.out.printf("%-100s%6d%n", file.getCanonicalPath(), file.length());
            }
        }
    }
}
