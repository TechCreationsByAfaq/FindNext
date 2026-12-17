package i1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.SparseArray;
import java.util.WeakHashMap;

/* renamed from: i1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1196m {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f12518a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f12519b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f12520c = null;

    static {
        f12518a = new ThreadLocal();
        f12519b = new WeakHashMap(0);
        f12520c = new Object();
    }

    public static void a(C1195l r32, int r42, ColorStateList r52, Resources.Theme r6) {
        Object r02 = f12520c;
        monitor-enter(r02);
        WeakHashMap r12 = f12519b;     // Catch: Throwable -> L7
        SparseArray r22 = (SparseArray) r12.get(r32);     // Catch: Throwable -> L7
        if (r22 != null) goto L9;
        r22 = new SparseArray();     // Catch: Throwable -> L7
        r12.put(r32, r22);     // Catch: Throwable -> L7
    L9:
        r22.append(r42, new C1194k(r52, r32.f12516a.getConfiguration(), r6));     // Catch: Throwable -> L7
        monitor-exit(r02);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
