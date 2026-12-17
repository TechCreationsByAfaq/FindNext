package N5;

import L5.C0309n;
import android.os.CancellationSignal;
import o5.C1514n;

/* loaded from: classes.dex */
public final class q implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4346a;

    /* renamed from: b, reason: collision with root package name */
    public Object f4347b;

    public /* synthetic */ q() {
        this.f4346a = 2;
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f4346a) {
            case 0: goto L12;
            case 1: goto L10;
            default: goto L4;
        };
    L4:
        boolean r23 = ((Boolean) r22).booleanValue();
        x0.t r02 = (x0.t) this.f4347b;
        if (r02 == null) goto L9;
        r02.f16775c = r23;
    L9:
        return C1514n.f14137a;
    L10:
        Throwable r24 = (Throwable) r22;
        ((CancellationSignal) this.f4347b).cancel();
        return C1514n.f14137a;
    L12:
        Throwable r25 = (Throwable) r22;
        C1514n r26 = C1514n.f14137a;
        ((C0309n) this.f4347b).resumeWith(r26);
        return r26;
    }

    public /* synthetic */ q(Object r12, int r22) {
        this.f4346a = r22;
        this.f4347b = r12;
    }
}
