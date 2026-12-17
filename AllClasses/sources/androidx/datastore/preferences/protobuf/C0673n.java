package androidx.datastore.preferences.protobuf;

import java.util.Collections;

/* renamed from: androidx.datastore.preferences.protobuf.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0673n {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C0673n f9271a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0673n f9272b = null;

    static {
        C0673n r02 = new C0673n();
        Collections.emptyMap();
        f9272b = r02;
    }

    public static C0673n a() {
        U r02 = U.f9195c;
        C0673n r03 = f9271a;
        if (r03 == null) goto L5;
    L25:
        return r03;
    L5:
        monitor-enter(C0673n.class);
        r03 = f9271a;     // Catch: Throwable -> L19
        if (r03 != null) goto L21;
        Class r22 = AbstractC0672m.f9270a;     // Catch: Throwable -> L19
        C0673n r32 = null;
        if (r22 != null) goto L27;
    L15:
        if (r32 != null) goto L18;
        r32 = f9272b;     // Catch: Throwable -> L19
    L18:
        f9271a = r32;     // Catch: Throwable -> L19
        r03 = r32;
        goto L21
    L27:
        r32 = (C0673n) r22.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L26 Throwable -> L19
    L21:
        monitor-exit(C0673n.class);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }
}
