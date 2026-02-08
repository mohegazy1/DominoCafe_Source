package com.big.ludocafe.utils;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.preference.PreferenceManager;
import android.provider.DocumentsContract;
import android.util.Log;
import androidx.documentfile.provider.DocumentFile;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DocumentUtils {
    public static final int OPEN_DOCUMENT_TREE_CODE = 8000;
    private static final String TAG = "DocumentUtils";
    private static List<String> sExtSdCardPaths = new ArrayList();

    private DocumentUtils() {
    }

    public static void cleanCache() {
        sExtSdCardPaths.clear();
    }

    private static String[] getExtSdCardPaths(Context context) throws IOException {
        if (sExtSdCardPaths.size() > 0) {
            return (String[]) sExtSdCardPaths.toArray(new String[0]);
        }
        for (File file : context.getExternalFilesDirs("external")) {
            if (file != null && !file.equals(context.getExternalFilesDir("external"))) {
                int iLastIndexOf = file.getAbsolutePath().lastIndexOf("/Android/data");
                if (iLastIndexOf < 0) {
                    Log.w(TAG, "Unexpected external file dir: " + file.getAbsolutePath());
                } else {
                    String strSubstring = file.getAbsolutePath().substring(0, iLastIndexOf);
                    try {
                        strSubstring = new File(strSubstring).getCanonicalPath();
                    } catch (IOException unused) {
                    }
                    sExtSdCardPaths.add(strSubstring);
                }
            }
        }
        if (sExtSdCardPaths.isEmpty()) {
            sExtSdCardPaths.add("/storage/sdcard1");
        }
        return (String[]) sExtSdCardPaths.toArray(new String[0]);
    }

    private static String getExtSdCardFolder(File file, Context context) throws IOException {
        String[] extSdCardPaths = getExtSdCardPaths(context);
        for (int i = 0; i < extSdCardPaths.length; i++) {
            try {
                if (file.getCanonicalPath().startsWith(extSdCardPaths[i])) {
                    return extSdCardPaths[i];
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static boolean isOnExtSdCard(File file, Context context) {
        return getExtSdCardFolder(file, context) != null;
    }

    public static DocumentFile getDocumentFile(File file, boolean z, Context context) throws IOException {
        String strSubstring;
        boolean z2;
        String canonicalPath;
        String extSdCardFolder = getExtSdCardFolder(file, context);
        if (extSdCardFolder == null) {
            return null;
        }
        try {
            canonicalPath = file.getCanonicalPath();
        } catch (IOException unused) {
            return null;
        } catch (Exception unused2) {
        }
        if (extSdCardFolder.equals(canonicalPath)) {
            strSubstring = null;
            z2 = true;
        } else {
            strSubstring = canonicalPath.substring(extSdCardFolder.length() + 1);
            z2 = false;
        }
        String string = PreferenceManager.getDefaultSharedPreferences(context).getString(extSdCardFolder, null);
        Uri uri = string != null ? Uri.parse(string) : null;
        if (uri == null) {
            return null;
        }
        DocumentFile documentFileFromTreeUri = DocumentFile.fromTreeUri(context, uri);
        if (z2) {
            return documentFileFromTreeUri;
        }
        String[] strArrSplit = strSubstring.split(RemoteSettings.FORWARD_SLASH_STRING);
        for (int i = 0; i < strArrSplit.length; i++) {
            DocumentFile documentFileFindFile = documentFileFromTreeUri.findFile(strArrSplit[i]);
            if (documentFileFindFile != null) {
                documentFileFromTreeUri = documentFileFindFile;
            } else if (i < strArrSplit.length - 1 || z) {
                documentFileFromTreeUri = documentFileFromTreeUri.createDirectory(strArrSplit[i]);
            } else {
                documentFileFromTreeUri = documentFileFromTreeUri.createFile("image", strArrSplit[i]);
            }
        }
        return documentFileFromTreeUri;
    }

    public static boolean mkdirs(Context context, File file) throws IOException {
        boolean zMkdirs = file.mkdirs();
        if (zMkdirs || !isOnExtSdCard(file, context)) {
            return zMkdirs;
        }
        DocumentFile documentFile = getDocumentFile(file, true, context);
        return documentFile != null && documentFile.canWrite();
    }

    public static boolean delete(Context context, File file) {
        DocumentFile documentFile;
        boolean zDelete = file.delete();
        return (zDelete || !isOnExtSdCard(file, context) || (documentFile = getDocumentFile(file, false, context)) == null) ? zDelete : documentFile.delete();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean canWrite(java.io.File r4) {
        /*
            boolean r0 = r4.exists()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L10
            boolean r0 = r4.canWrite()
            if (r0 == 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 != 0) goto L40
            boolean r3 = r4.exists()
            if (r3 != 0) goto L40
            boolean r3 = r4.isDirectory()     // Catch: java.io.IOException -> L3c
            if (r3 != 0) goto L2c
            boolean r3 = r4.createNewFile()     // Catch: java.io.IOException -> L3c
            if (r3 == 0) goto L39
            boolean r4 = r4.delete()     // Catch: java.io.IOException -> L3c
            if (r4 == 0) goto L39
            goto L3a
        L2c:
            boolean r3 = r4.mkdirs()     // Catch: java.io.IOException -> L3c
            if (r3 == 0) goto L39
            boolean r4 = r4.delete()     // Catch: java.io.IOException -> L3c
            if (r4 == 0) goto L39
            goto L3a
        L39:
            r1 = 0
        L3a:
            r0 = r1
            goto L40
        L3c:
            r4 = move-exception
            r4.printStackTrace()
        L40:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.big.ludocafe.utils.DocumentUtils.canWrite(java.io.File):boolean");
    }

    public static boolean canWrite(Context context, File file) throws IOException {
        boolean zCanWrite = canWrite(file);
        if (zCanWrite || !isOnExtSdCard(file, context)) {
            return zCanWrite;
        }
        DocumentFile documentFile = getDocumentFile(file, true, context);
        return documentFile != null && documentFile.canWrite();
    }

    public static boolean renameTo(Context context, File file, File file2) throws IOException {
        DocumentFile documentFileFromFile;
        boolean zRenameTo = file.renameTo(file2);
        if (!zRenameTo && isOnExtSdCard(file2, context)) {
            if (isOnExtSdCard(file, context)) {
                documentFileFromFile = getDocumentFile(file, false, context);
            } else {
                documentFileFromFile = DocumentFile.fromFile(file);
            }
            DocumentFile documentFile = getDocumentFile(file2.getParentFile(), true, context);
            if (documentFileFromFile != null && documentFile != null) {
                try {
                    if (file.getParent().equals(file2.getParent())) {
                        zRenameTo = documentFileFromFile.renameTo(file2.getName());
                    } else if (Build.VERSION.SDK_INT >= 24) {
                        zRenameTo = DocumentsContract.moveDocument(context.getContentResolver(), documentFileFromFile.getUri(), documentFileFromFile.getParentFile().getUri(), documentFile.getUri()) != null;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return zRenameTo;
    }

    public static InputStream getInputStream(Context context, File file) throws IOException {
        InputStream fileInputStream = null;
        try {
            if (!canWrite(file) && isOnExtSdCard(file, context)) {
                DocumentFile documentFile = getDocumentFile(file, false, context);
                if (documentFile != null && documentFile.canWrite()) {
                    fileInputStream = context.getContentResolver().openInputStream(documentFile.getUri());
                }
            } else {
                fileInputStream = new FileInputStream(file);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return fileInputStream;
    }

    public static OutputStream getOutputStream(Context context, File file) throws IOException {
        OutputStream fileOutputStream = null;
        try {
            if (!canWrite(file) && isOnExtSdCard(file, context)) {
                DocumentFile documentFile = getDocumentFile(file, false, context);
                if (documentFile != null && documentFile.canWrite()) {
                    fileOutputStream = context.getContentResolver().openOutputStream(documentFile.getUri());
                }
            } else {
                fileOutputStream = new FileOutputStream(file);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return fileOutputStream;
    }

    public static boolean saveTreeUri(Context context, String str, Uri uri) {
        DocumentFile documentFileFromTreeUri = DocumentFile.fromTreeUri(context, uri);
        if (documentFileFromTreeUri != null && documentFileFromTreeUri.canWrite()) {
            PreferenceManager.getDefaultSharedPreferences(context).edit().putString(str, uri.toString()).apply();
            return true;
        }
        Log.e(TAG, "no write permission: " + str);
        return false;
    }

    public static boolean checkWritableRootPath(Context context, String str) throws IOException {
        DocumentFile documentFileFromTreeUri;
        File file = new File(str);
        if (file.canWrite()) {
            return false;
        }
        if (isOnExtSdCard(file, context)) {
            DocumentFile documentFile = getDocumentFile(file, true, context);
            return documentFile == null || !documentFile.canWrite();
        }
        String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str, "");
        return string == null || string.isEmpty() || (documentFileFromTreeUri = DocumentFile.fromTreeUri(context, Uri.parse(string))) == null || !documentFileFromTreeUri.canWrite();
    }
}
