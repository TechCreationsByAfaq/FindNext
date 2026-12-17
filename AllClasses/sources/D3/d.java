package D3;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1572a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f1573b;

    public /* synthetic */ d(e r12, int r22) {
        this.f1572a = r22;
        this.f1573b = r12;
    }

    private final Object a() {
        e r02 = this.f1573b;
        monitor-enter(r02);
        n r12 = (n) r02.f1574a.get();     // Catch: Throwable -> L8
        ArrayList r22 = r12.c();     // Catch: Throwable -> L8
        r12.b();     // Catch: Throwable -> L8
        JSONArray r13 = new JSONArray();     // Catch: Throwable -> L8
        int r32 = 0;
    L6:
        if (r32 >= r22.size()) goto L10;
        a r42 = (a) r22.get(r32);     // Catch: Throwable -> L8
        JSONObject r52 = new JSONObject();     // Catch: Throwable -> L8
        r52.put("agent", r42.f1565a);     // Catch: Throwable -> L8
        r52.put("dates", new JSONArray(r42.f1566b));     // Catch: Throwable -> L8
        r13.put(r52);     // Catch: Throwable -> L8
        r32 = r32 + 1;     // Catch: Throwable -> L8
        goto L6
    L10:
        JSONObject r23 = new JSONObject();     // Catch: Throwable -> L8
        r23.put("heartbeats", r13);     // Catch: Throwable -> L8
        r23.put("version", "2");     // Catch: Throwable -> L8
        ByteArrayOutputStream r14 = new ByteArrayOutputStream();     // Catch: Throwable -> L8
        Base64OutputStream r33 = new Base64OutputStream(r14, 11);     // Catch: Throwable -> L8
        GZIPOutputStream r43 = new GZIPOutputStream(r33);     // Catch: Throwable -> L17
        r43.write(r23.toString().getBytes("UTF-8"));     // Catch: Throwable -> L19
        r43.close();     // Catch: Throwable -> L17
        r33.close();     // Catch: Throwable -> L8
        String r15 = r14.toString("UTF-8");     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        return r15;
    L19:
        th = move-exception;
        r43.close();     // Catch: Throwable -> L22
    L24:
        throw th;     // Catch: Throwable -> L17
    L22:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        r33.close();     // Catch: Throwable -> L27
    L29:
        throw th;     // Catch: Throwable -> L8
    L27:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch(this.f1572a) {
            case 0: goto L14;
            default: goto L4;
        };
    L4:
        e r02 = this.f1573b;
        monitor-enter(r02);
        n r12 = (n) r02.f1574a.get();     // Catch: Throwable -> L10
        long r22 = System.currentTimeMillis();     // Catch: Throwable -> L10
        r12.k(((L3.b) r02.f1576c.get()).a(), r22);     // Catch: Throwable -> L10
        monitor-exit(r02);     // Catch: Throwable -> L10
        return null;
    L10:
        th = move-exception;
        throw th;
    L14:
        return a();
    }
}
