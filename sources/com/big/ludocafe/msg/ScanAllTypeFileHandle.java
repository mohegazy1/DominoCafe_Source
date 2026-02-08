package com.big.ludocafe.msg;

import android.database.Cursor;
import android.provider.MediaStore;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.big.ludocafe.JavaBridge;
import com.big.ludocafe.MainActivity;
import com.big.ludocafe.bean.MusicFileInfo;
import com.big.ludocafe.enums.MsgType;
import com.big.ludocafe.enums.ScanFileType;
import com.big.ludocafe.utils.LogUtil;
import com.facebook.share.internal.ShareConstants;
import com.unity3d.player.UnityPlayer;

/* loaded from: classes.dex */
public class ScanAllTypeFileHandle implements IMsgHandler {
    @Override // com.big.ludocafe.interfaces.IPoolItem
    public void reset() {
    }

    @Override // com.big.ludocafe.msg.IMsgHandler
    public void handleMsg(MsgType msgType, String str) {
        JSONObject jSONObject = new JSONObject();
        int intValue = JSONObject.parseObject(str).getIntValue("scanType");
        JSONArray jSONArray = new JSONArray();
        if (intValue == ScanFileType.MUSIC.getCode()) {
            jSONArray = scanAllMusic();
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("infos", (Object) jSONArray);
        jSONObject.put("data", (Object) jSONObject2);
        jSONObject.put("returnFunStr", (Object) JavaBridge.getReturnMsgType(MsgType.SCAN_ALL_TYPE_FILE));
        UnityPlayer.UnitySendMessage(JavaBridge.receiveObjStr, JavaBridge.receiveCsharpStr, jSONObject.toJSONString());
    }

    private JSONArray scanAllMusic() {
        JSONArray jSONArray = new JSONArray();
        String[] strArr = {ShareConstants.WEB_DIALOG_PARAM_TITLE, "_data", "artist", "duration"};
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = MainActivity.getInstance().getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music!=0 AND (_data LIKE '%.mp3' OR _data LIKE '%.wav' OR _data LIKE '%.aac' OR _data LIKE '%.m4a')", null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(ShareConstants.WEB_DIALOG_PARAM_TITLE));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("artist"));
                        long j = cursorQuery.getLong(cursorQuery.getColumnIndex("duration"));
                        MusicFileInfo musicFileInfo = new MusicFileInfo();
                        musicFileInfo.setTitle(string);
                        musicFileInfo.setFilePath(string2);
                        musicFileInfo.setArtist(string3);
                        musicFileInfo.setDuration(j);
                        jSONArray.add(musicFileInfo);
                    }
                }
            } catch (Exception e) {
                LogUtil.error(e.getMessage());
                if (cursorQuery != null) {
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return jSONArray;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }
}
