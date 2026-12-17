package D1;

import java.io.File;
import java.util.LinkedHashSet;

/* renamed from: D1.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0157n extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1515a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q f1516b;

    public /* synthetic */ C0157n(Q r12, int r22) {
        this.f1515a = r22;
        this.f1516b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f1515a) {
            case 0: goto L19;
            default: goto L4;
        };
    L4:
        V r02 = this.f1516b.f1396a;
        File r22 = ((File) r02.f1417b.invoke()).getCanonicalFile();
        Object r32 = V.f1415d;
        monitor-enter(r32);
        String r42 = r22.getAbsolutePath();     // Catch: Throwable -> L12
        LinkedHashSet r52 = V.f1414c;     // Catch: Throwable -> L12
        if (r52.contains(r42) == true) goto L15;
        kotlin.jvm.internal.l.f(r42, "path");     // Catch: Throwable -> L12
        r52.add(r42);     // Catch: Throwable -> L12
        monitor-exit(r32);
        return new Y(r22, (j0) r02.f1416a.invoke(r22), new B.J(r22, 10));
    L15:
        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + r42 + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    L19:
        return ((Y) this.f1516b.j.getValue()).f1432b;
    }
}
