package E0;

import android.os.SystemClock;
import android.view.MotionEvent;
import o5.C1514n;

/* renamed from: E0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0223y extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2147a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f2148b;

    public /* synthetic */ C0223y(B r12, int r22) {
        this.f2147a = r22;
        this.f2148b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f2147a) {
            case 0: goto L6;
            default: goto L5;
        };
    L6:
        B r02 = this.f2148b;
        MotionEvent r12 = r02.f1776s0;
        if (r12 == null) goto L15;
        int r13 = r12.getActionMasked();
        if (r13 != 7) goto L11;
    L13:
        r02.f1778t0 = SystemClock.uptimeMillis();
        r02.post(r02.f1784w0);
        goto L15
    L11:
        if (r13 == 9) goto L13;
    L15:
        return C1514n.f14137a;
    L5:
        return B.i(this.f2148b);
    }
}
