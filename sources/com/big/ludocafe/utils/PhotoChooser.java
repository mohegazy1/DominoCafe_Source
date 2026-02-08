package com.big.ludocafe.utils;

import android.app.AlertDialog;
import android.content.ContentResolver;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.enums.MsgType;
import com.facebook.internal.security.CertificateUtil;
import com.facebook.share.internal.ShareInternalUtility;
import com.unity3d.player.UnityPlayer;
import com.yalantis.ucrop.UCrop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class PhotoChooser {
    public static final int CHOOSE_PHOTO = 10086;
    private static final int COMPRESS_QUALITY = 80;
    private static final int CROP_HEIGHT = 250;
    private static final int CROP_RATIO_X = 1;
    private static final int CROP_RATIO_Y = 1;
    private static final int CROP_WIDTH = 250;
    private static final int GIF_FILE_SIZE_LIMIT = 500;
    private static final int MAX_SOURCE_SIDE = 2048;
    private static PhotoChooser instance;
    private ActivityResultLauncher<PickVisualMediaRequest> pickMedia;
    private int cropWidth = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
    private int cropHeight = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
    private int cropRatioX = 1;
    private int cropRatioY = 1;
    private int compressQuality = 80;
    private boolean allowGif = false;
    private int gifMaxSize = 0;

    public static PhotoChooser getInstance() {
        if (instance == null) {
            instance = new PhotoChooser();
        }
        return instance;
    }

    public void startChoosePhoto(String str) {
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncher;
        parseParams(str);
        if (Build.VERSION.SDK_INT >= 33 && (activityResultLauncher = this.pickMedia) != null) {
            activityResultLauncher.launch(new PickVisualMediaRequest.Builder().setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE).build());
        } else {
            checkPermission();
        }
    }

    private void setParamDefault() {
        this.cropWidth = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        this.cropHeight = ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION;
        this.cropRatioX = 1;
        this.cropRatioY = 1;
        this.compressQuality = 80;
        this.allowGif = false;
        this.gifMaxSize = 500;
    }

    private void parseParams(String str) {
        setParamDefault();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Matcher matcher = Pattern.compile("(\\d+)\\*(\\d+)\\|(\\d+)\\*(\\d+)").matcher(jSONObject.optString("cropSize", "250*250|1*1"));
            if (matcher.find()) {
                this.cropWidth = Integer.parseInt(matcher.group(1));
                this.cropHeight = Integer.parseInt(matcher.group(2));
                this.cropRatioX = Integer.parseInt(matcher.group(3));
                this.cropRatioY = Integer.parseInt(matcher.group(4));
                LogUtil.debug("裁剪配置 - 宽度:" + this.cropWidth + " 高度:" + this.cropHeight + " 比例:" + this.cropRatioX + CertificateUtil.DELIMITER + this.cropRatioY);
            }
            this.allowGif = jSONObject.optBoolean("allowGif", false);
            this.gifMaxSize = jSONObject.optInt("maxGifSize", 500);
            LogUtil.debug("GIF配置 - 允许:" + this.allowGif + " 最大尺寸:" + this.gifMaxSize + "KB");
            int iOptInt = jSONObject.optInt("compressQuality", 80);
            this.compressQuality = iOptInt;
            if (iOptInt < 0 || iOptInt > 100) {
                this.compressQuality = 80;
            }
            LogUtil.debug("压缩质量: " + this.compressQuality);
        } catch (Exception e) {
            setParamDefault();
            LogUtil.error("解析参数失败: " + e.getMessage());
        }
    }

    public void setPickMedia(ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncher) {
        this.pickMedia = activityResultLauncher;
    }

    private void checkPermission() {
        String str;
        if (Build.VERSION.SDK_INT < 33) {
            str = "android.permission.WRITE_EXTERNAL_STORAGE";
        } else {
            str = "android.permission.READ_MEDIA_IMAGES";
        }
        if (ContextCompat.checkSelfPermission(MainActivity.getInstance(), str) != 0) {
            ActivityCompat.requestPermissions(MainActivity.getInstance(), new String[]{str}, CHOOSE_PHOTO);
        } else {
            openAlbum();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openAlbum() {
        Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        intent.addFlags(1);
        MainActivity.getInstance().startActivityForResult(intent, CHOOSE_PHOTO);
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i != 10086) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            new Handler().postDelayed(new Runnable() { // from class: com.big.ludocafe.utils.PhotoChooser.1
                @Override // java.lang.Runnable
                public void run() {
                    PhotoChooser.this.openAlbum();
                }
            }, 300L);
        } else {
            callUnity(false, "", "权限被拒绝");
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i != 69) {
            if (i != 10086) {
                return;
            }
            if (i2 != -1) {
                callUnity(false, "", "取消选择");
                return;
            } else if (intent == null || intent.getData() == null) {
                LogUtil.error("照片是空的");
                callUnity(false, "", "未选择图片");
                return;
            } else {
                handleSelectedImage(intent.getData());
                return;
            }
        }
        try {
            if (i2 == -1 && intent != null) {
                Uri output = UCrop.getOutput(intent);
                if (output == null || output.getPath() == null) {
                    callUnity(false, "", "裁剪失败：resultUri为空");
                    return;
                } else {
                    callUnity(true, output.getPath(), "裁剪成功");
                    return;
                }
            }
            if (i2 == 96) {
                Throwable error = intent != null ? UCrop.getError(intent) : null;
                StringBuilder sb = new StringBuilder("裁剪失败：");
                sb.append(error != null ? error.getMessage() : "unknown");
                callUnity(false, "", sb.toString());
                return;
            }
            StringBuilder sb2 = new StringBuilder("裁剪取消/失败：");
            sb2.append(i2);
            sb2.append(" data=");
            sb2.append(intent == null ? "null" : "not-null");
            callUnity(false, "", sb2.toString());
        } catch (Throwable th) {
            callUnity(false, "", "裁剪异常：" + th.getMessage());
        }
    }

    public void handleSelectedImage(final Uri uri) {
        if (uri == null) {
            callUnity(false, "", "未选择图片");
            return;
        }
        boolean zIsGifImage = isGifImage(uri);
        LogUtil.debug("选择的图片 - URI:" + uri + " 是否GIF:" + zIsGifImage);
        if (zIsGifImage && this.allowGif) {
            LogUtil.debug("处理GIF图片");
            compressAndCopyGif(uri);
        } else {
            LogUtil.debug("裁剪普通图片");
            new Thread(new Runnable() { // from class: com.big.ludocafe.utils.PhotoChooser$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$handleSelectedImage$2(uri);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleSelectedImage$2(Uri uri) {
        try {
            final Uri uriDownscaleIfNeeded = downscaleIfNeeded(copyToCache(uri), 2048);
            LogUtil.debug("裁剪输入URI(已转本地): " + uriDownscaleIfNeeded);
            MainActivity.getInstance().runOnUiThread(new Runnable() { // from class: com.big.ludocafe.utils.PhotoChooser$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.f$0.lambda$handleSelectedImage$0(uriDownscaleIfNeeded);
                }
            });
        } catch (Exception e) {
            LogUtil.error("复制图片失败: " + e.getMessage());
            MainActivity.getInstance().runOnUiThread(new Runnable() { // from class: com.big.ludocafe.utils.PhotoChooser$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.f$0.lambda$handleSelectedImage$1(e);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleSelectedImage$0(Uri uri) throws JSONException {
        cropPhoto(true, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleSelectedImage$1(Exception exc) throws JSONException {
        callUnity(false, "", "复制图片失败：" + exc.getMessage());
    }

    private boolean isGifImage(Uri uri) {
        try {
            String type = MainActivity.getInstance().getContentResolver().getType(uri);
            if (type != null && type.equalsIgnoreCase("image/gif")) {
                return true;
            }
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
            if (fileExtensionFromUrl != null) {
                return fileExtensionFromUrl.equalsIgnoreCase("gif");
            }
            return false;
        } catch (Exception e) {
            LogUtil.error("检查GIF格式失败: " + e.getMessage());
            return false;
        }
    }

    private boolean isJpegImage(Uri uri) {
        String type;
        try {
            type = MainActivity.getInstance().getContentResolver().getType(uri);
        } catch (Exception e) {
            LogUtil.error("检查JPG格式失败: " + e.getMessage());
        }
        if (type != null && (type.equalsIgnoreCase("image/jpeg") || type.equalsIgnoreCase("image/jpg"))) {
            return true;
        }
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        if (fileExtensionFromUrl != null) {
            if (!fileExtensionFromUrl.equalsIgnoreCase("jpg")) {
                if (!fileExtensionFromUrl.equalsIgnoreCase("jpeg")) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    private void compressAndCopyGif(final Uri uri) {
        new Thread(new Runnable() { // from class: com.big.ludocafe.utils.PhotoChooser$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.f$0.lambda$compressAndCopyGif$6(uri);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$compressAndCopyGif$6(Uri uri) throws IOException {
        try {
            final File file = new File(MainActivity.getInstance().getCacheDir(), "photo.gif");
            if (file.exists()) {
                file.delete();
            }
            final int i = this.gifMaxSize;
            if (i <= 0) {
                i = 500;
            }
            final long fileSize = getFileSize(uri) / 1024;
            LogUtil.debug("GIF - 文件大小:" + fileSize + "KB 限制大小:" + i + "KB");
            if (fileSize > i) {
                LogUtil.info("GIF文件过大: " + fileSize + "KB > " + i + "KB");
                MainActivity.getInstance().runOnUiThread(new Runnable() { // from class: com.big.ludocafe.utils.PhotoChooser$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$compressAndCopyGif$3(fileSize, i);
                    }
                });
                return;
            }
            InputStream inputStreamOpenInputStream = MainActivity.getInstance().getContentResolver().openInputStream(uri);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    if (inputStreamOpenInputStream == null) {
                        throw new Exception("无法打开文件流");
                    }
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i2 = inputStreamOpenInputStream.read(bArr);
                        if (i2 <= 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i2);
                        }
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream.close();
                    }
                    final long length = file.length() / 1024;
                    LogUtil.debug("GIF复制成功 - 路径:" + file.getAbsolutePath() + " 大小:" + length + "KB");
                    MainActivity.getInstance().runOnUiThread(new Runnable() { // from class: com.big.ludocafe.utils.PhotoChooser$$ExternalSyntheticLambda8
                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            this.f$0.lambda$compressAndCopyGif$4(file, length);
                        }
                    });
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            LogUtil.error("处理GIF失败: " + e.getMessage());
            e.printStackTrace();
            MainActivity.getInstance().runOnUiThread(new Runnable() { // from class: com.big.ludocafe.utils.PhotoChooser$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.f$0.lambda$compressAndCopyGif$5(e);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$compressAndCopyGif$4(File file, long j) throws JSONException {
        callUnity(true, file.getAbsolutePath(), "GIF处理成功(" + j + "KB)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$compressAndCopyGif$5(Exception exc) throws JSONException {
        Toast.makeText(MainActivity.getInstance(), "Failed to process GIF, please try again", 0).show();
        callUnity(false, "", "GIF处理失败: " + exc.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: showGifTooLargeDialog, reason: merged with bridge method [inline-methods] */
    public void lambda$compressAndCopyGif$3(long j, int i) {
        new AlertDialog.Builder(MainActivity.getInstance()).setTitle("File Too Large").setMessage(String.format("Current GIF size: %dKB\nMax limit: %dKB\nExceeds by: %dKB\n\nPlease select a smaller GIF file.", Long.valueOf(j), Integer.valueOf(i), Long.valueOf(j - i))).setPositiveButton("Reselect", new DialogInterface.OnClickListener() { // from class: com.big.ludocafe.utils.PhotoChooser$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                this.f$0.lambda$showGifTooLargeDialog$7(dialogInterface, i2);
            }
        }).setNegativeButton("Cancel", new DialogInterface.OnClickListener() { // from class: com.big.ludocafe.utils.PhotoChooser$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) throws JSONException {
                this.f$0.lambda$showGifTooLargeDialog$8(dialogInterface, i2);
            }
        }).setCancelable(false).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showGifTooLargeDialog$7(DialogInterface dialogInterface, int i) {
        LogUtil.debug("用户选择重新选择GIF");
        reSelectPhoto();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showGifTooLargeDialog$8(DialogInterface dialogInterface, int i) throws JSONException {
        LogUtil.debug("用户取消选择");
        callUnity(false, "", "GIF文件过大，用户取消");
    }

    private void reSelectPhoto() {
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncher;
        if (Build.VERSION.SDK_INT >= 33 && (activityResultLauncher = this.pickMedia) != null) {
            activityResultLauncher.launch(new PickVisualMediaRequest.Builder().setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE).build());
        } else {
            openAlbum();
        }
    }

    private long getFileSize(Uri uri) {
        int columnIndex;
        long j = 0;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = MainActivity.getInstance().getContentResolver().query(uri, new String[]{"_size"}, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_size")) >= 0 && !cursorQuery.isNull(columnIndex)) {
                    j = cursorQuery.getLong(columnIndex);
                }
            } catch (Exception e) {
                LogUtil.error("获取文件大小失败: " + e.getMessage());
                if (cursorQuery != null) {
                }
            }
            return j;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    private Uri copyToCache(Uri uri) throws Exception {
        String str;
        ContentResolver contentResolver = MainActivity.getInstance().getContentResolver();
        String type = contentResolver.getType(uri);
        if ("image/png".equalsIgnoreCase(type)) {
            str = "png";
        } else if ("image/webp".equalsIgnoreCase(type)) {
            str = "webp";
        } else if (!"image/gif".equalsIgnoreCase(type)) {
            str = "jpg";
        } else {
            str = "gif";
        }
        File file = new File(MainActivity.getInstance().getCacheDir(), "picked_src.".concat(str));
        if (file.exists()) {
            file.delete();
        }
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                if (inputStreamOpenInputStream == null) {
                    throw new Exception("openInputStream null");
                }
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStreamOpenInputStream.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
                fileOutputStream.flush();
                fileOutputStream.close();
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return Uri.fromFile(file);
            } finally {
            }
        } catch (Throwable th) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private Uri downscaleIfNeeded(Uri uri, int i) throws Exception {
        String path;
        int iMax;
        String str;
        if (uri == null || !ShareInternalUtility.STAGING_PARAM.equalsIgnoreCase(uri.getScheme()) || (path = uri.getPath()) == null) {
            return uri;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(path, options);
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (i2 <= 0 || i3 <= 0 || (iMax = Math.max(i2, i3)) <= i) {
            return uri;
        }
        int i4 = 1;
        while (iMax / i4 > i) {
            i4 *= 2;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i4;
        options2.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path, options2);
        if (bitmapDecodeFile == null) {
            return uri;
        }
        int iMax2 = Math.max(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight());
        if (iMax2 > i) {
            float f = i / iMax2;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, Math.max(1, Math.round(bitmapDecodeFile.getWidth() * f)), Math.max(1, Math.round(bitmapDecodeFile.getHeight() * f)), true);
            if (bitmapCreateScaledBitmap != bitmapDecodeFile) {
                bitmapDecodeFile.recycle();
                bitmapDecodeFile = bitmapCreateScaledBitmap;
            }
        }
        String lowerCase = path.toLowerCase();
        if (lowerCase.endsWith(".png")) {
            str = "png";
        } else {
            str = lowerCase.endsWith(".webp") ? "webp" : "jpg";
        }
        File file = new File(MainActivity.getInstance().getCacheDir(), "picked_src_scaled.".concat(str));
        if (file.exists()) {
            file.delete();
        }
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        if ("png".equals(str)) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else if ("webp".equals(str)) {
            if (Build.VERSION.SDK_INT >= 30) {
                compressFormat = Bitmap.CompressFormat.WEBP_LOSSY;
            } else {
                compressFormat = Bitmap.CompressFormat.WEBP;
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmapDecodeFile.compress(compressFormat, this.compressQuality, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                bitmapDecodeFile.recycle();
                LogUtil.debug("源图过大，已缩放至: " + file.getAbsolutePath());
                return Uri.fromFile(file);
            } finally {
            }
        } catch (Throwable th) {
            bitmapDecodeFile.recycle();
            throw th;
        }
    }

    public void cropPhoto(boolean z, Uri uri) throws JSONException {
        if (!z) {
            callUnity(false, "", "裁剪失败");
            return;
        }
        File file = new File(MainActivity.getInstance().getCacheDir(), "photo.jpg");
        if (file.exists()) {
            file.delete();
        }
        LogUtil.debug("目标照片路径: " + file.getAbsolutePath());
        UCrop uCropOf = UCrop.of(uri, Uri.fromFile(file));
        UCrop.Options options = new UCrop.Options();
        options.setAllowedGestures(1, 2, 3);
        options.setCompressionFormat(Bitmap.CompressFormat.JPEG);
        options.setCompressionQuality(this.compressQuality);
        options.setCircleDimmedLayer(false);
        options.setShowCropFrame(true);
        options.setShowCropGrid(true);
        options.setHideBottomControls(true);
        options.setToolbarTitle("قص");
        uCropOf.withOptions(options);
        uCropOf.withAspectRatio(this.cropRatioX, this.cropRatioY);
        uCropOf.withMaxResultSize(this.cropWidth, this.cropHeight);
        Intent intent = uCropOf.getIntent(MainActivity.getInstance());
        intent.addFlags(1);
        intent.addFlags(2);
        MainActivity.getInstance().startActivityForResult(intent, 69);
        StringBuilder sb = new StringBuilder("cropPhoto 参数: success=");
        sb.append(z);
        sb.append(" uri=");
        sb.append(uri != null ? uri.toString() : "null");
        sb.append(" cropWidth=");
        sb.append(this.cropWidth);
        sb.append(" cropHeight=");
        sb.append(this.cropHeight);
        sb.append(" cropRatioX=");
        sb.append(this.cropRatioX);
        sb.append(" cropRatioY=");
        sb.append(this.cropRatioY);
        sb.append(" compressQuality=");
        sb.append(this.compressQuality);
        LogUtil.debug(sb.toString());
    }

    private void callUnity(boolean z, String str, String str2) throws JSONException {
        LogUtil.debug("回调Unity - 成功:" + z + " 路径:" + str + " 消息:" + str2);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("returnFunStr", JavaBridge.getReturnMsgType(MsgType.CHOOSE_PHOTO));
            jSONObject2.put("ret", z ? 0 : -1);
            jSONObject2.put("photoPath", str);
            jSONObject.put("data", jSONObject2);
            UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toString());
        } catch (JSONException e) {
            LogUtil.error("回调Unity失败: " + e.getMessage());
        }
    }

    public void callUnityPublic(boolean z, String str, String str2) {
        callUnity(z, str, str2);
    }
}
