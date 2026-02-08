package com.big.ludocafe;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.big.ludocafe.utils.StringUtil;
import org.json.JSONException;

/* loaded from: classes.dex */
public class DeepLinkActivity extends Activity {
    public static String deepLinkQuery = "";

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String query = "";
        deepLinkQuery = "";
        Uri data = getIntent().getData();
        if (data != null) {
            query = data.getQuery();
        }
        Log.e("DeepLinkActivity", "query1:" + query);
        if (!StringUtil.isNullOrEmpty(query) && data != null) {
            Intent intent = new Intent();
            intent.setClass(this, MainActivity.class);
            startActivity(intent);
            String[] strArr = {"deepLinkParams", "deep_link_value"};
            for (int i = 0; i < 2 && !sendClientParams(data.getQueryParameter(strArr[i])); i++) {
            }
        }
        finish();
    }

    private boolean sendClientParams(String str) throws JSONException {
        if (StringUtil.isNullOrEmpty(str)) {
            return false;
        }
        if (MainActivity.getInstance() != null && MainActivity.getInstance().isInit()) {
            MainActivity.getInstance().onGetDeepLinkData(str);
            return true;
        }
        deepLinkQuery = str;
        return true;
    }
}
