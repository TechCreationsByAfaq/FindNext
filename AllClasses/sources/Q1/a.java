package Q1;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final b f5745a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f5746b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f5747c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f5748d;

    public a() {
        this.f5745a = new b();
        this.f5746b = new LinkedHashMap();
        this.f5747c = new LinkedHashSet();
    }

    public static void a(AutoCloseable r12) {
        if (r12 != null) goto L9;
        return;
    L9:
        r12.close();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
