package e5;

import c5.AbstractC0819g;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class G1 extends AbstractC0819g {

    /* renamed from: b, reason: collision with root package name */
    public final L1 f11283b;

    /* renamed from: c, reason: collision with root package name */
    public long f11284c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ G0 f11285d;

    public G1(G0 r12, L1 r22) {
        this.f11285d = r12;
        this.f11283b = r22;
    }

    @Override // c5.AbstractC0819g
    public final void l(long r9) {
        if (this.f11285d.f11271o.f11305f == null) goto L5;
        return;
    L5:
        Object r02 = this.f11285d.f11266i;
        monitor-enter(r02);
    L16:
        th = move-exception;
        throw th;
    L8:
        if (this.f11285d.f11271o.f11305f != null) goto L32;
        L1 r12 = this.f11283b;     // Catch: Throwable -> L16
        if (r12.f11335b == true) goto L32;
        long r22 = this.f11284c + r9;     // Catch: Throwable -> L16
        this.f11284c = r22;     // Catch: Throwable -> L16
        G0 r92 = this.f11285d;     // Catch: Throwable -> L16
        long r42 = r92.f11276t;     // Catch: Throwable -> L16
        if (r22 > r42) goto L19;
        monitor-exit(r02);     // Catch: Throwable -> L16
        return;
    L19:
        if (r22 <= r92.f11267k) goto L21;
        r12.f11336c = true;     // Catch: Throwable -> L16
    L24:
        L1 r93 = this.f11283b;     // Catch: Throwable -> L16
        if (r93.f11336c == false) goto L27;
        RunnableC1099z1 r94 = this.f11285d.o(r93);     // Catch: Throwable -> L16
    L28:
        monitor-exit(r02);     // Catch: Throwable -> L16
        if (r94 == null) goto L37;
        r94.run();
        return;
    L37:
        return;
    L27:
        r94 = null;
        goto L28
    L21:
        AtomicLong r95 = (AtomicLong) r92.j.f877b;     // Catch: Throwable -> L16
        long r96 = r95.addAndGet(r22 - r42);     // Catch: Throwable -> L16
        G0 r13 = this.f11285d;     // Catch: Throwable -> L16
        r13.f11276t = this.f11284c;     // Catch: Throwable -> L16
        if (r96 <= r13.f11268l) goto L24;
        this.f11283b.f11336c = true;     // Catch: Throwable -> L16
    L32:
        monitor-exit(r02);     // Catch: Throwable -> L16
    }
}
