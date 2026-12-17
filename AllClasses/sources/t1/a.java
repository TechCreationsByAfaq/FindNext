package T1;

import M1.p;
import W4.d;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final Object f6865e = null;

    /* renamed from: f, reason: collision with root package name */
    public static a f6866f;

    /* renamed from: a, reason: collision with root package name */
    public final Context f6867a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f6868b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f6869c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f6870d;

    static {
        f6865e = new Object();
    }

    public a(Context r22) {
        this.f6868b = new HashMap();
        this.f6869c = new HashMap();
        this.f6870d = new ArrayList();
        this.f6867a = r22;
        new d(this, r22.getMainLooper());
    }

    public static a a(p r22) {
        Object r02 = f6865e;
        monitor-enter(r02);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f6866f != null) goto L9;
        f6866f = new a(r22.getApplicationContext());     // Catch: Throwable -> L7
    L9:
        a r23 = f6866f;     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return r23;
    }

    public final void b(Intent r10) {
        HashMap r22 = this.f6868b;
        monitor-enter(r22);
        r10.getAction();     // Catch: Throwable -> L10
        String r32 = r10.resolveTypeIfNeeded(this.f6867a.getContentResolver());     // Catch: Throwable -> L10
        r10.getData();     // Catch: Throwable -> L10
        String r42 = r10.getScheme();     // Catch: Throwable -> L10
        r10.getCategories();     // Catch: Throwable -> L10
        if ((r10.getFlags() & 8) == 0) goto L7;
        boolean r52 = true;
    L8:
        if (r52 == false) goto L12;
        Log.v("LocalBroadcastManager", "Resolving type " + r32 + " scheme " + r42 + " of intent " + r10);     // Catch: Throwable -> L10
    L12:
        ArrayList r102 = (ArrayList) this.f6869c.get(r10.getAction());     // Catch: Throwable -> L10
        if (r102 == null) goto L26;
        if (r52 == false) goto L17;
        Log.v("LocalBroadcastManager", "Action list: " + r102);     // Catch: Throwable -> L10
    L17:
        if (r102.size() <= 0) goto L26;
        if (r102.get(0) != null) goto L25;
        if (r52 == false) goto L23;
        throw null;     // Catch: Throwable -> L10
    L23:
        throw null;     // Catch: Throwable -> L10
    L25:
        throw new ClassCastException();     // Catch: Throwable -> L10
    L26:
        monitor-exit(r22);     // Catch: Throwable -> L10
        return;
    L7:
        r52 = false;
    L10:
        th = move-exception;
        throw th;
    }
}
