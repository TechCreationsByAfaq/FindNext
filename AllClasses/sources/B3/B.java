package B3;

import D0.Y;
import android.content.Context;
import c5.AbstractC0834w;
import c5.C0815c;
import c5.C0820h;
import d5.C0986a;
import d5.C0987b;
import e5.C1098z0;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import k5.AbstractC1270b;
import k5.EnumC1269a;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final /* synthetic */ class B implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f516a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f517b;

    public /* synthetic */ B(Object r12, int r22) {
        this.f516a = r22;
        this.f517b = r12;
    }

    private final Object a() {
        int r12 = 0;
        E r22 = (E) this.f517b;
        Context r32 = (Context) r22.f528e;
        S2.a.a(r32);     // Catch: IllegalStateException -> L5 Throwable -> L7 com.google.android.gms.common.e -> L9
    L11:
        Logger r42 = c5.T.f9906c;
        monitor-enter(c5.T.class);
    L19:
        th = move-exception;
        throw th;
    L14:
        if (c5.T.f9907d != null) goto L22;
        List r52 = AbstractC0834w.f(c5.Q.class, c5.T.b(), c5.Q.class.getClassLoader(), new C0820h(7));     // Catch: Throwable -> L19
        c5.T.f9907d = new c5.T();     // Catch: Throwable -> L19
        Iterator r53 = r52.iterator();     // Catch: Throwable -> L19
    L17:
        if (r53.hasNext() == false) goto L21;
        c5.Q r6 = (c5.Q) r53.next();     // Catch: Throwable -> L19
        c5.T.f9906c.fine("Service loader found " + r6);     // Catch: Throwable -> L19
        c5.T.f9907d.a(r6);     // Catch: Throwable -> L19
        goto L17
    L21:
        c5.T.f9907d.d();     // Catch: Throwable -> L19
    L22:
        c5.T r54 = c5.T.f9907d;     // Catch: Throwable -> L19
        monitor-exit(c5.T.class);
        if (r54.c() == null) goto L32;
        f5.h r43 = new f5.h();
        long r55 = TimeUnit.SECONDS.toNanos(30);
        r43.f12012k = r55;
        long r56 = Math.max(r55, C1098z0.f11854k);
        r43.f12012k = r56;
        if (r56 < f5.h.f12005q) goto L29;
        r43.f12012k = Long.MAX_VALUE;
    L29:
        C0987b r57 = new C0987b(r43);
        r57.f11132e = r32;
        c5.P r33 = r57.g();
        ((C3.g) r22.f525b).b(new C(r22, (C0986a) r33, r12));
        C0815c r44 = C0815c.f9934i.c(AbstractC1270b.f12968a, EnumC1269a.f12966a);
        C0096v r58 = (C0096v) r22.f529f;
        Y r45 = C0815c.b(r44);
        r45.f1203d = r58;
        C0815c r59 = new C0815c(r45);
        C3.e r46 = ((C3.g) r22.f525b).f926a;
        Y r510 = C0815c.b(r59);
        r510.f1202c = r46;
        r22.f526c = new C0815c(r510);
        I2.b.z(1, "GrpcCallProvider", "Channel successfully reset.", new Object[0]);
        return r33;
    L32:
        throw new I0.f("No functional channel service provider found. Try adding a dependency on the grpc-okhttp, grpc-netty, or grpc-netty-shaded artifact");
    L7:
        e = move-exception;
        I2.b.z(2, "GrpcCallProvider", "Failed to update ssl context: %s", new Object[]{e});
        goto L11
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch(this.f516a) {
            case 0: goto L33;
            case 1: goto L30;
            case 2: goto L29;
            default: goto L4;
        };
    L4:
        N3.q r02 = (N3.q) this.f517b;
        monitor-enter(r02);
        N3.g r12 = null;
        FileInputStream r22 = r02.f4218a.openFileInput(r02.f4219b);     // Catch: Throwable -> L16 Throwable -> L18
        int r32 = r22.available();     // Catch: Throwable -> L14 Throwable -> L34
        byte[] r42 = new byte[r32];     // Catch: Throwable -> L14 Throwable -> L34
        r22.read(r42, 0, r32);     // Catch: Throwable -> L14 Throwable -> L34
        r12 = N3.g.a(new JSONObject(new String(r42, "UTF-8")));     // Catch: Throwable -> L14 Throwable -> L34
        r22.close();     // Catch: Throwable -> L12
        monitor-exit(r02);
    L27:
        return r12;
    L14:
        Throwable th = th;
    L19:
        if (r22 == null) goto L21;
        r22.close();     // Catch: Throwable -> L12
    L21:
        throw th;     // Catch: Throwable -> L12
    L22:
        if (r22 == null) goto L26;
        r22.close();     // Catch: Throwable -> L12
    L26:
        monitor-exit(r02);
        goto L27
    L12:
        th = move-exception;
        throw th;
    L18:
        r22 = null;
    L16:
        th = move-exception;
        r22 = null;
        th = th;
        goto L19
    L30:
        ((Runnable) this.f517b).run();
        return null;
    L29:
        return ((M3.j) this.f517b).c();
    L33:
        return a();
    }
}
