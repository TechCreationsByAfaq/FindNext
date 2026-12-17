package j3;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f12770a = null;

    static {
        HashMap r02 = new HashMap();
        f12770a = r02;
        r02.put("auth/invalid-provider-id", "INVALID_PROVIDER_ID");
        r02.put("auth/invalid-cert-hash", "INVALID_CERT_HASH");
        r02.put("auth/network-request-failed", "WEB_NETWORK_REQUEST_FAILED");
        r02.put("auth/web-storage-unsupported", "WEB_STORAGE_UNSUPPORTED");
        r02.put("auth/operation-not-allowed", "OPERATION_NOT_ALLOWED");
    }

    public static Status a(String r52) {
        JSONObject r12 = new JSONObject(r52);     // Catch: JSONException -> L11
        String r22 = r12.getString("code");     // Catch: JSONException -> L11
        String r13 = r12.getString("message");     // Catch: JSONException -> L11
        if (TextUtils.isEmpty(r22) == true) goto L14;
        if (TextUtils.isEmpty(r13) == true) goto L14;
        HashMap r32 = f12770a;     // Catch: JSONException -> L11
        if (r32.containsKey(r22) == false) goto L14;
        return K2.h.V(((String) r32.get(r22)) + ":" + r13);
    L14:
        return K2.h.V("WEB_INTERNAL_ERROR:" + r52);
    L11:
        e = move-exception;
        return K2.h.V("WEB_INTERNAL_ERROR:" + r52 + "[ " + e.getLocalizedMessage() + " ]");
    }
}
