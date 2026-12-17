package E0;

import L5.C0309n;
import android.view.Choreographer;

/* renamed from: E0.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ChoreographerFrameCallbackC0201m0 implements Choreographer.FrameCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2092a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0309n f2093b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.c f2094c;

    public ChoreographerFrameCallbackC0201m0(B5.c r22, C0309n r32) {
        this.f2092a = 1;
        this.f2093b = r32;
        this.f2094c = r22;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r42) {
        C0309n r02 = this.f2093b;
        B5.c r12 = this.f2094c;
        switch(this.f2092a) {
            case 0: goto L19;
            default: goto L4;
        };
    L4:
        S.A r22 = S.A.f6292a;
        Object r43 = r12.invoke(Long.valueOf(r42));     // Catch: Throwable -> L7
    L9:
        r02.resumeWith(r43);
        return;
    L7:
        th = move-exception;
        r43 = K2.h.s(th);
        goto L9
    L19:
        Object r44 = r12.invoke(Long.valueOf(r42));     // Catch: Throwable -> L13
    L15:
        r02.resumeWith(r44);
        return;
    L13:
        th = move-exception;
        r44 = K2.h.s(th);
        goto L15
    }

    public ChoreographerFrameCallbackC0201m0(C0309n r12, C0203n0 r22, B5.c r32) {
        this.f2092a = 0;
        this.f2093b = r12;
        this.f2094c = r32;
    }
}
