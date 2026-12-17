package H3;

import D3.e;
import D3.g;
import F3.f;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import n1.n;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f2787d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f2788e = null;

    /* renamed from: a, reason: collision with root package name */
    public final Context f2789a;

    /* renamed from: b, reason: collision with root package name */
    public final E3.b f2790b;

    /* renamed from: c, reason: collision with root package name */
    public final d f2791c;

    static {
        f2787d = Pattern.compile("[0-9]+s");
        f2788e = Charset.forName("UTF-8");
    }

    public c(Context r12, E3.b r22) {
        this.f2789a = r12;
        this.f2790b = r22;
        this.f2791c = new d();
    }

    public static URL a(String r32) {
        return new URL("https://firebaseinstallations.googleapis.com/v1/" + r32);
    L5:
        e = move-exception;
        throw new f(e.getMessage());
    }

    public static void b(HttpURLConnection r7, String r8, String r9, String r10) {
        InputStream r02 = r7.getErrorStream();
        String r12 = null;
        if (r02 == null) goto L18;
        BufferedReader r22 = new BufferedReader(new InputStreamReader(r02, f2788e));
        StringBuilder r03 = new StringBuilder();     // Catch: Throwable -> L10 IOException -> L26
    L7:
        String r32 = r22.readLine();     // Catch: Throwable -> L10 IOException -> L26
        if (r32 == null) goto L12;
        r03.append(r32);     // Catch: Throwable -> L10 IOException -> L26
        r03.append('\n');     // Catch: Throwable -> L10 IOException -> L26
        goto L7
    L12:
        r12 = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", new Object[]{Integer.valueOf(r7.getResponseCode()), r7.getResponseMessage(), r03});     // Catch: Throwable -> L10 IOException -> L26
    L10:
        th = move-exception;
        r22.close();     // Catch: IOException -> L25
    L16:
        throw th;
    L30:
        r22.close();     // Catch: IOException -> L27
    L18:
        if (TextUtils.isEmpty(r12) == true) goto L35;
        Log.w("Firebase-Installations", r12);
        if (TextUtils.isEmpty(r8) == false) goto L22;
        String r82 = "";
    L23:
        Log.w("Firebase-Installations", "Firebase options used while communicating with Firebase server APIs: " + r9 + ", " + r10 + r82);
        return;
    L22:
        r82 = f5.f.r(", ", r8);
        goto L23
    }

    public static long d(String r22) {
        I.a("Invalid Expiration Timestamp.", f2787d.matcher(r22).matches());
        if (r22 != null) goto L5;
    L8:
        return 0;
    L5:
        if (r22.length() == 0) goto L8;
        return Long.parseLong(r22.substring(0, r22.length() - 1));
    }

    public static a e(HttpURLConnection r12) {
        InputStream r122 = r12.getInputStream();
        JsonReader r02 = new JsonReader(new InputStreamReader(r122, f2788e));
        byte r13 = (byte) (0 | 1);
        r02.beginObject();
        String r32 = null;
        String r7 = null;
        String r8 = null;
        b r9 = null;
        long r52 = 0;
        String r42 = null;
    L4:
        if (r02.hasNext() == false) goto L31;
        String r10 = r02.nextName();
        if (r10.equals("name") == true) goto L7;
        if (r10.equals("fid") == true) goto L10;
        if (r10.equals("refreshToken") == true) goto L13;
        if (r10.equals("authToken") == true) goto L16;
        r02.skipValue();
        goto L4
    L16:
        r02.beginObject();
    L18:
        if (r02.hasNext() == false) goto L26;
        String r92 = r02.nextName();
        if (r92.equals("token") == true) goto L21;
        if (r92.equals("expiresIn") == true) goto L24;
        r02.skipValue();
        goto L18
    L24:
        r52 = d(r02.nextString());
        r13 = (byte) (r13 | 1);
        goto L18
    L21:
        r32 = r02.nextString();
        goto L18
    L26:
        if (r13 != 1) goto L29;
        r9 = new b(r32, r52, 0);
        r02.endObject();
        goto L4
    L29:
        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
    L13:
        r8 = r02.nextString();
        goto L4
    L10:
        r7 = r02.nextString();
        goto L4
    L7:
        r42 = r02.nextString();
        goto L4
    L31:
        r02.endObject();
        r02.close();
        r122.close();
        return new a(r42, r7, r8, r9, 1);
    }

    public static b f(HttpURLConnection r8) {
        InputStream r82 = r8.getInputStream();
        JsonReader r02 = new JsonReader(new InputStreamReader(r82, f2788e));
        byte r12 = (byte) (0 | 1);
        r02.beginObject();
        String r32 = null;
        long r42 = 0;
    L4:
        if (r02.hasNext() == false) goto L12;
        String r6 = r02.nextName();
        if (r6.equals("token") == true) goto L7;
        if (r6.equals("expiresIn") == true) goto L10;
        r02.skipValue();
        goto L4
    L10:
        r42 = d(r02.nextString());
        r12 = (byte) (r12 | 1);
        goto L4
    L7:
        r32 = r02.nextString();
        goto L4
    L12:
        r02.endObject();
        r02.close();
        r82.close();
        if (r12 != 1) goto L17;
        return new b(r32, r42, 1);
    L17:
        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
    }

    public static void g(HttpURLConnection r22, String r32, String r42) {
        JSONObject r02 = new JSONObject();     // Catch: JSONException -> L5
        r02.put("fid", r32);     // Catch: JSONException -> L5
        r02.put("appId", r42);     // Catch: JSONException -> L5
        r02.put("authVersion", "FIS_v2");     // Catch: JSONException -> L5
        r02.put("sdkVersion", "a:19.0.1");     // Catch: JSONException -> L5
        i(r22, r02.toString().getBytes("UTF-8"));
        return;
    L5:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public static void h(HttpURLConnection r32) {
        JSONObject r02 = new JSONObject();     // Catch: JSONException -> L5
        r02.put("sdkVersion", "a:19.0.1");     // Catch: JSONException -> L5
        JSONObject r12 = new JSONObject();     // Catch: JSONException -> L5
        r12.put("installation", r02);     // Catch: JSONException -> L5
        i(r32, r12.toString().getBytes("UTF-8"));
        return;
    L5:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    public static void i(HttpURLConnection r12, byte[] r22) {
        OutputStream r13 = r12.getOutputStream();
        if (r13 == null) goto L12;
        GZIPOutputStream r02 = new GZIPOutputStream(r13);
        r02.write(r22);     // Catch: Throwable -> L8
        r02.close();     // Catch: IOException -> L13
        r13.close();     // Catch: IOException -> L13
        return;
    L21:
        return;
    L8:
        th = move-exception;
        r02.close();     // Catch: IOException -> L14
        r13.close();     // Catch: IOException -> L14
    L10:
        throw th;
    L12:
        throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
    }

    public final HttpURLConnection c(URL r8, String r9) {
        HttpURLConnection r82 = (HttpURLConnection) r8.openConnection();     // Catch: IOException -> L32
        r82.setConnectTimeout(10000);
        r82.setUseCaches(false);
        r82.setReadTimeout(10000);
        r82.addRequestProperty("Content-Type", "application/json");
        r82.addRequestProperty("Accept", "application/json");
        r82.addRequestProperty("Content-Encoding", "gzip");
        r82.addRequestProperty("Cache-Control", "no-cache");
        Context r12 = this.f2789a;
        r82.addRequestProperty("X-Android-Package", r12.getPackageName());
        g r22 = (g) this.f2790b.get();
        if (r22 != null) goto L39;
    L21:
        String r23 = null;
        byte[] r42 = G2.b.c(r12, r12.getPackageName());     // Catch: PackageManager.NameNotFoundException -> L25
        if (r42 != null) goto L27;
        Log.e("ContentValues", "Could not get fingerprint hash for package: " + r12.getPackageName());     // Catch: PackageManager.NameNotFoundException -> L25
    L34:
    L30:
        r82.addRequestProperty("X-Android-Cert", r23);
        r82.addRequestProperty("x-goog-api-key", r9);
        return r82;
    L27:
        r23 = G2.b.a(r42);     // Catch: PackageManager.NameNotFoundException -> L25
    L25:
        e = move-exception;
        Log.e("ContentValues", "No such package: " + r12.getPackageName(), e);
        goto L30
    L39:
        e r24 = (e) r22;     // Catch: InterruptedException -> L15 ExecutionException -> L17
        if (Build.VERSION.SDK_INT < 24) goto L9;
        boolean r52 = n.a(r24.f1575b);     // Catch: InterruptedException -> L15 ExecutionException -> L17
    L10:
        if (r52 == true) goto L12;
        Task r25 = Tasks.forResult("");     // Catch: InterruptedException -> L15 ExecutionException -> L17
    L13:
        r82.addRequestProperty("x-firebase-client", (String) Tasks.await(r25));     // Catch: InterruptedException -> L15 ExecutionException -> L17
    L12:
        r25 = Tasks.call(r24.f1578e, new D3.d(r24, 0));     // Catch: InterruptedException -> L15 ExecutionException -> L17
        goto L13
    L9:
        r52 = true;
    L15:
        e = move-exception;
        Thread.currentThread().interrupt();
        Log.w("ContentValues", "Failed to get heartbeats header", e);
    L17:
        e = move-exception;
        Log.w("ContentValues", "Failed to get heartbeats header", e);
    L33:
        throw new f("Firebase Installations Service is unavailable. Please try again later.");
    }
}
