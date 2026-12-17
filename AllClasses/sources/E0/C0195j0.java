package E0;

import android.os.Looper;
import android.view.Choreographer;
import java.util.Random;

/* renamed from: E0.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0195j0 extends ThreadLocal {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2053a;

    public /* synthetic */ C0195j0(int r12) {
        this.f2053a = r12;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch(this.f2053a) {
            case 0: goto L10;
            case 1: goto L9;
            case 2: goto L7;
            default: goto L5;
        };
    L10:
        Choreographer r12 = Choreographer.getInstance();
        Looper r22 = Looper.myLooper();
        if (r22 == null) goto L15;
        C0199l0 r02 = new C0199l0(r12, T3.A.s(r22));
        return r02.plus(r02.f2069o);
    L15:
        throw new IllegalStateException("no Looper on this thread");
    L5:
        return Boolean.FALSE;
    L7:
        return 0L;
    L9:
        return new Random();
    }
}
