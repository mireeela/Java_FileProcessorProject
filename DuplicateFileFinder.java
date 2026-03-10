package mm.prog2.exercises.set08;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class DuplicateFileFinder {
    public static void main(String[] args) throws IOException {
        FileProcessor duplicateFileProcessor = new DuplicateFileFinder().new DuplicateFileProcessor();
        FlexibleFileTreeWalker flexibleFileTreeWalker = new FlexibleFileTreeWalker(duplicateFileProcessor);
        flexibleFileTreeWalker.walk(".");
        DuplicateFileFinder.DuplicateFileProcessor.duplicatedFiles();
    }

    class DuplicateFileProcessor implements FileProcessor{

        static HashMap<String, Map<Long, String>> duplicateFiles = new HashMap<>();

        @Override
        public void process(File file) throws IOException {
            String fileName = file.getName();
            long fileSize = file.length();
            String filePath = file.getCanonicalPath();

            duplicateFiles.put(fileName, new HashMap<>());
            Map<Long, String> currFile = duplicateFiles.get(fileName);

            
            if(currFile.containsKey(fileSize)){
                String paths = currFile.get(fileSize);
                if(!paths.contains(filePath)){
                    currFile.put(fileSize, paths + " and " + filePath);
                }else{
                    currFile.put(fileSize, filePath);
                }
            }

        }

        static void duplicatedFiles() throws IOException {
            for (Map.Entry<String, Map<Long, String>> entry : duplicateFiles.entrySet()) {
                String fileName = entry.getKey();
                Map<Long, String> currFile = entry.getValue();
                for (Map.Entry<Long, String> fileEntry : currFile.entrySet()) {
                    String apaths = fileEntry.getValue();
                    if (apaths.contains(" and ")) {
                        System.out.printf("Duplicate file: %-100s%6d - %s%n", fileName, fileEntry.getKey(), apaths);
                    }
                }
            }


        }
    }
}
