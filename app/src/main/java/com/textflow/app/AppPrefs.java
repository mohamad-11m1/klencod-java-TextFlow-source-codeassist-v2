package com.textflow.app;
import android.content.Context;
import java.io.File;
public final class AppPrefs {
    private AppPrefs() {}
    public static File tessdataDir(Context c) { File dir = new File(c.getDir("tesseract", Context.MODE_PRIVATE), "tessdata"); if (!dir.exists()) dir.mkdirs(); return dir; }
    public static boolean hasModels(Context c) { return new File(tessdataDir(c), "eng.traineddata").isFile() && new File(tessdataDir(c), "ara.traineddata").isFile(); }
}
