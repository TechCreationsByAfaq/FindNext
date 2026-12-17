package x2;

import S0.r;
import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.I;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: x2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1930b {

    /* renamed from: c, reason: collision with root package name */
    public static final ReentrantLock f16829c = null;

    /* renamed from: d, reason: collision with root package name */
    public static C1930b f16830d;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantLock f16831a;

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences f16832b;

    static {
        f16829c = new ReentrantLock();
    }

    public C1930b(Context r32) {
        this.f16831a = new ReentrantLock();
        this.f16832b = r32.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static C1930b a(Context r22) {
        I.g(r22);
        ReentrantLock r02 = f16829c;
        r02.lock();
    L6:
        th = move-exception;
        r02.unlock();
        throw th;
    L4:
        if (f16830d != null) goto L8;
        f16830d = new C1930b(r22.getApplicationContext());     // Catch: Throwable -> L6
    L8:
        C1930b r23 = f16830d;     // Catch: Throwable -> L6
        r02.unlock();
        return r23;
    }

    public static final String g(String r12, String r22) {
        return r.r(r12, ":", r22);
    }

    public final GoogleSignInAccount b() {
        String r02 = e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(r02) == true) goto L13;
        String r03 = e(g("googleSignInAccount", r02));
        if (r03 == null) goto L12;
        return GoogleSignInAccount.b(r03);
    L14:
        return null;
    L12:
        return null;
    L13:
        return null;
    }

    public final GoogleSignInOptions c() {
        String r02 = e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(r02) == true) goto L13;
        String r03 = e(g("googleSignInOptions", r02));
        if (r03 == null) goto L12;
        return GoogleSignInOptions.b(r03);
    L14:
        return null;
    L12:
        return null;
    L13:
        return null;
    }

    public final void d(GoogleSignInAccount r9, GoogleSignInOptions r10) {
        I.g(r9);
        I.g(r10);
        String r12 = r9.f10115n;
        f("defaultGoogleSignInAccount", r12);
        String r02 = g("googleSignInAccount", r12);
        JSONObject r22 = new JSONObject();
        String r32 = r9.f10108b;     // Catch: JSONException -> L6
        if (r32 == null) goto L8;
        r22.put("id", r32);     // Catch: JSONException -> L6
    L8:
        String r33 = r9.f10109c;     // Catch: JSONException -> L6
        if (r33 == null) goto L11;
        r22.put("tokenId", r33);     // Catch: JSONException -> L6
    L11:
        String r34 = r9.f10110d;     // Catch: JSONException -> L6
        if (r34 == null) goto L14;
        r22.put("email", r34);     // Catch: JSONException -> L6
    L14:
        String r35 = r9.f10111e;     // Catch: JSONException -> L6
        if (r35 == null) goto L17;
        r22.put("displayName", r35);     // Catch: JSONException -> L6
    L17:
        String r36 = r9.f10117p;     // Catch: JSONException -> L6
        if (r36 == null) goto L20;
        r22.put("givenName", r36);     // Catch: JSONException -> L6
    L20:
        String r37 = r9.f10118q;     // Catch: JSONException -> L6
        if (r37 == null) goto L23;
        r22.put("familyName", r37);     // Catch: JSONException -> L6
    L23:
        Uri r38 = r9.f10112f;     // Catch: JSONException -> L6
        if (r38 == null) goto L26;
        r22.put("photoUrl", r38.toString());     // Catch: JSONException -> L6
    L26:
        String r39 = r9.f10113l;     // Catch: JSONException -> L6
        if (r39 == null) goto L30;
        r22.put("serverAuthCode", r39);     // Catch: JSONException -> L6
    L30:
        r22.put("expirationTime", r9.f10114m);     // Catch: JSONException -> L6
        r22.put("obfuscatedIdentifier", r12);     // Catch: JSONException -> L6
        JSONArray r310 = new JSONArray();     // Catch: JSONException -> L6
        ArrayList r92 = r9.f10116o;     // Catch: JSONException -> L6
        Scope[] r93 = (Scope[]) r92.toArray(new Scope[r92.size()]);     // Catch: JSONException -> L6
        Arrays.sort(r93, w2.c.f16351b);     // Catch: JSONException -> L6
        int r52 = r93.length;     // Catch: JSONException -> L6
        int r6 = 0;
    L31:
        if (r6 >= r52) goto L33;
        r310.put(r93[r6].f10157b);     // Catch: JSONException -> L6
        r6 = r6 + 1;     // Catch: JSONException -> L6
        goto L31
    L33:
        r22.put("grantedScopes", r310);     // Catch: JSONException -> L6
        r22.remove("serverAuthCode");
        f(r02, r22.toString());
        String r94 = g("googleSignInOptions", r12);
        String r03 = r10.f10132m;
        String r13 = r10.f10131l;
        ArrayList r23 = r10.f10126b;
        JSONObject r311 = new JSONObject();
        JSONArray r42 = new JSONArray();     // Catch: JSONException -> L39
        Collections.sort(r23, GoogleSignInOptions.f10124t);     // Catch: JSONException -> L39
        Iterator r24 = r23.iterator();     // Catch: JSONException -> L39
    L37:
        if (r24.hasNext() == false) goto L41;
        r42.put(((Scope) r24.next()).f10157b);     // Catch: JSONException -> L39
        goto L37
    L41:
        r311.put("scopes", r42);     // Catch: JSONException -> L39
        Account r25 = r10.f10127c;     // Catch: JSONException -> L39
        if (r25 == null) goto L44;
        r311.put("accountName", r25.name);     // Catch: JSONException -> L39
    L44:
        r311.put("idTokenRequested", r10.f10128d);     // Catch: JSONException -> L39
        r311.put("forceCodeForRefreshToken", r10.f10130f);     // Catch: JSONException -> L39
        r311.put("serverAuthRequested", r10.f10129e);     // Catch: JSONException -> L39
        if (TextUtils.isEmpty(r13) == true) goto L48;
        r311.put("serverClientId", r13);     // Catch: JSONException -> L39
    L48:
        if (TextUtils.isEmpty(r03) == true) goto L50;
        r311.put("hostedDomain", r03);     // Catch: JSONException -> L39
    L50:
        f(r94, r311.toString());
        return;
    L39:
        e = move-exception;
        throw new RuntimeException(e);
    L6:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public final String e(String r42) {
        ReentrantLock r02 = this.f16831a;
        r02.lock();
        String r43 = this.f16832b.getString(r42, null);     // Catch: Throwable -> L6
        r02.unlock();
        return r43;
    L6:
        th = move-exception;
        r02.unlock();
        throw th;
    }

    public final void f(String r32, String r42) {
        ReentrantLock r02 = this.f16831a;
        r02.lock();
        this.f16832b.edit().putString(r32, r42).apply();     // Catch: Throwable -> L6
        r02.unlock();
        return;
    L6:
        th = move-exception;
        r02.unlock();
        throw th;
    }
}
