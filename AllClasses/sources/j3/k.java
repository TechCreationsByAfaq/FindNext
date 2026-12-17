package j3;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.internal.p002firebaseauthapi.zzaao;
import com.google.android.gms.internal.p002firebaseauthapi.zzt;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import r.C1596e;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final A2.a f12758a = null;

    static {
        f12758a = new A2.a("JSONParser", new String[0]);
    }

    public static ArrayList a(JSONArray r42) {
        ArrayList r02 = new ArrayList();
        int r12 = 0;
    L4:
        if (r12 >= r42.length()) goto L12;
        Object r22 = r42.get(r12);
        if ((r22 instanceof JSONArray) == false) goto L9;
        r22 = a((JSONArray) r22);
    L11:
        r02.add(r22);
        r12 = r12 + 1;
        goto L4
    L9:
        if ((r22 instanceof JSONObject) == false) goto L11;
        r22 = c((JSONObject) r22);
        goto L11
    L12:
        return r02;
    }

    public static Map b(String r52) {
        I.e(r52);
        List<String> r02 = zzt.zza('.').zza(r52);
        int r12 = r02.size();
        A2.a r42 = f12758a;
        if (r12 >= 2) goto L6;
        r42.c(f5.f.r("Invalid idToken ", r52), new Object[0]);
        return new HashMap();
    L6:
        String r53 = r02.get(1);
    L15:
        e = move-exception;
        r42.b("Unable to decode token", e, new Object[0]);
        return new HashMap();
    L8:
        if (r53 != null) goto L10;
        byte[] r54 = null;
    L11:
        C1596e r55 = d(new String(r54, "UTF-8"));     // Catch: UnsupportedEncodingException -> L15
        if (r55 != null) goto L17;
        return new HashMap();
    L17:
        return r55;
    L10:
        r54 = Base64.decode(r53, 11);     // Catch: UnsupportedEncodingException -> L15
        goto L11
    }

    public static C1596e c(JSONObject r52) {
        C1596e r02 = new C1596e(0);
        Iterator<String> r12 = r52.keys();
    L4:
        if (r12.hasNext() == false) goto L12;
        String r22 = r12.next();
        Object r32 = r52.get(r22);
        if ((r32 instanceof JSONArray) == false) goto L9;
        r32 = a((JSONArray) r32);
    L11:
        r02.put(r22, r32);
        goto L4
    L9:
        if ((r32 instanceof JSONObject) == false) goto L11;
        r32 = c((JSONObject) r32);
        goto L11
    L12:
        return r02;
    }

    public static C1596e d(String r22) {
        if (TextUtils.isEmpty(r22) == false) goto L14;
        return null;
    L14:
        JSONObject r02 = new JSONObject(r22);     // Catch: Exception -> L9
        if (r02 == JSONObject.NULL) goto L11;
        return c(r02);
    L11:
        return null;
    L9:
        e = move-exception;
        Log.d("JSONParser", "Failed to parse JSONObject into Map.");
        throw new zzaao(e);
    }
}
