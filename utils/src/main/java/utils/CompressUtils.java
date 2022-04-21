package utils;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CompressUtils {
    public static void unZip(File fileToUnZip, File zipFileDir) {
//        try (ZipFile zipFile = new ZipFile(fileToUnZip)) {
//            Enumeration<? extends ZipEntry> entries = zipFile.entries();
//            while (entries.hasMoreElements()) {
//                ZipEntry entry = entries.nextElement();
//                if (entry.isDirectory()) {
//                    System.out.print("dir  : " + entry.getName());
//                    String destPath = unzipDir + File.separator + entry.getName();
//                    System.out.println(" => " + destPath);
//
//                    //todo check destPath for Zip Slip problem - see further down this page.
//                    if(!isValidDestPath(zipFileDir, destPath)){
//                        throw new IOException("Final directory output path is invalid: " + destPath);
//                    }
//
//                    File file = new File(destPath);
//                    file.mkdirs();
//                } else {
//                    String destPath = unzipDir + File.separator + entry.getName();
//
//                    //todo check destPath for Zip Slip problem - see further down this page.
//
//                    try (InputStream inputStream = zipFile.getInputStream(entry);
//                         FileOutputStream outputStream = new FileOutputStream(destPath);
//                    ) {
//                        int data = inputStream.read();
//                        while (data != -1) {
//                            outputStream.write(data);
//                            data = inputStream.read();
//                        }
//                    }
//                    System.out.println("file : " + entry.getName() + " => " + destPath);
//                }
//            }
//
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
    }

    private static boolean isValidDestPath(String targetDir, String destPathStr) {
        // validate the destination path of a ZipFile entry,
        // and return true or false telling if it's valid or not.

        Path destPath           = Paths.get(destPathStr);
        Path destPathNormalized = destPath.normalize(); //remove ../../ etc.

        return destPathNormalized.toString().startsWith(targetDir + File.separator);
    }
}
