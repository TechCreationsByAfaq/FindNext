package R0;

import A.x0;
import B.C0045n;
import I.v;
import L5.E0;
import L5.F;
import d4.AbstractC0984a;
import s5.C1697k;

/* loaded from: classes.dex */
public final class e implements d {

    /* renamed from: a, reason: collision with root package name */
    public final D3.f f6235a;

    /* renamed from: b, reason: collision with root package name */
    public final a f6236b;

    /* renamed from: c, reason: collision with root package name */
    public final v f6237c;

    /* renamed from: d, reason: collision with root package name */
    public final h f6238d;

    /* renamed from: e, reason: collision with root package name */
    public final C2.f f6239e;

    public e(D3.f r6, a r7) {
        v r02 = f.f6240a;
        v r22 = f.f6240a;
        C1697k r23 = C1697k.f15469a;
        h r12 = new h();
        M5.d r32 = U0.g.f6990a;
        F.b(h.f6241a.plus(r32).plus(r23).plus(new E0(null)));
        C2.f r24 = new C2.f(6);
        this.f6235a = r6;
        this.f6236b = r7;
        this.f6237c = r02;
        this.f6238d = r12;
        this.f6239e = r24;
        new C0045n(this, 21);
    }

    public final q a(p r6) {
        v r02 = this.f6237c;
        x0 r12 = new x0(21, this, r6);
        D3.f r22 = (D3.f) r02.f2902b;
        monitor-enter(r22);
        q r32 = (q) ((I1.q) r02.f2903c).a(r6);     // Catch: Throwable -> L12
        if (r32 != null) goto L7;
    L14:
        monitor-exit(r22);
        r32 = (q) r12.invoke(new x0(22, r02, r6));     // Catch: Exception -> L30
        D3.f r13 = (D3.f) r02.f2902b;
        monitor-enter(r13);
    L24:
        th = move-exception;
        throw th;
    L19:
        if (((I1.q) r02.f2903c).a(r6) == null) goto L21;
    L26:
        monitor-exit(r13);
    L27:
        return r32;
    L21:
        if (r32.f6261b == false) goto L26;
        ((I1.q) r02.f2903c).b(r6, r32);     // Catch: Throwable -> L24
    L30:
        e = move-exception;
        throw new IllegalStateException("Could not load font", e);
    L7:
        if (r32.f6261b == false) goto L10;
        monitor-exit(r22);
        goto L27
    L10:
        q r33 = (q) ((I1.q) r02.f2903c).c(r6);     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public final q b(o r8, k r9, int r10, int r11) {
        a r02 = this.f6236b;
        r02.getClass();
        int r03 = r02.f6234a;
        if (r03 != 0) goto L5;
    L8:
        k r22 = r9;
    L9:
        this.f6235a.getClass();
        return a(new p(r8, r22, r10, r11, null));
    L5:
        if (r03 == Integer.MAX_VALUE) goto L8;
        r22 = new k(AbstractC0984a.w(r9.f6251a + r03, 1, 1000));
        goto L9
    }
}
