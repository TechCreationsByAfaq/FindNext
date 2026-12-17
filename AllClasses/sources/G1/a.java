package G1;

import B.J;
import C.C0110l;
import D1.C0148e;
import D1.Q;
import D1.V;
import L5.D;
import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a implements E5.b {

    /* renamed from: a, reason: collision with root package name */
    public final String f2696a;

    /* renamed from: b, reason: collision with root package name */
    public final L3.c f2697b;

    /* renamed from: c, reason: collision with root package name */
    public final B5.c f2698c;

    /* renamed from: d, reason: collision with root package name */
    public final D f2699d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f2700e;

    /* renamed from: f, reason: collision with root package name */
    public volatile H1.d f2701f;

    public a(String r22, L3.c r32, B5.c r42, D r52) {
        l.g(r22, "name");
        this.f2696a = r22;
        this.f2697b = r32;
        this.f2698c = r42;
        this.f2699d = r52;
        this.f2700e = new Object();
    }

    @Override // E5.b
    public final Object getValue(Object r7, I5.j r8) {
        Context r72 = (Context) r7;
        l.g(r72, "thisRef");
        l.g(r8, "property");
        H1.d r82 = this.f2701f;
        if (r82 != null) goto L16;
        Object r83 = this.f2700e;
        monitor-enter(r83);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (this.f2701f != null) goto L11;
        Context r73 = r72.getApplicationContext();     // Catch: Throwable -> L9
        L3.c r02 = this.f2697b;     // Catch: Throwable -> L9
        B5.c r12 = this.f2698c;     // Catch: Throwable -> L9
        l.f(r73, "applicationContext");     // Catch: Throwable -> L9
        List r13 = (List) r12.invoke(r73);     // Catch: Throwable -> L9
        D r22 = this.f2699d;     // Catch: Throwable -> L9
        C0110l r32 = new C0110l(13, r73, this);     // Catch: Throwable -> L9
        l.g(r13, "migrations");     // Catch: Throwable -> L9
        this.f2701f = new H1.d(new H1.d(new Q(new V(new J(r32, 19)), v0.c.W(new C0148e(r13, null)), r02, r22)));     // Catch: Throwable -> L9
    L11:
        H1.d r74 = this.f2701f;     // Catch: Throwable -> L9
        l.d(r74);     // Catch: Throwable -> L9
        monitor-exit(r83);
        return r74;
    L16:
        return r82;
    }
}
