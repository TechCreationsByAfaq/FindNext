package A;

import S.C0464d;
import S.C0480l;
import S.C0488p;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import j1.C1226c;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class T implements InterfaceC0009d, InterfaceC0012f {

    /* renamed from: b, reason: collision with root package name */
    public static final T f74b = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75a;

    static {
        f74b = new T(0);
    }

    public /* synthetic */ T(int r12) {
        this.f75a = r12;
    }

    public static final C0003a d(int r12, String r22) {
        WeakHashMap r02 = y0.f222v;
        return new C0003a(r12, r22);
    }

    public static final t0 e(int r12, String r22) {
        WeakHashMap r13 = y0.f222v;
        return new t0(AbstractC0005b.l(C1226c.f12667e), r22);
    }

    public static y0 f(C0488p r42) {
        View r02 = (View) r42.k(AndroidCompositionLocals_androidKt.f9095f);
        WeakHashMap r12 = y0.f222v;
        monitor-enter(r12);
        Object r22 = r12.get(r02);     // Catch: Throwable -> L7
        if (r22 != null) goto L9;
        r22 = new y0(r02);     // Catch: Throwable -> L7
        r12.put(r02, r22);     // Catch: Throwable -> L7
    L9:
        y0 r23 = (y0) r22;     // Catch: Throwable -> L7
        monitor-exit(r12);
        boolean r13 = r42.h(r23) | r42.h(r02);
        Object r32 = r42.I();
        if (r13 == false) goto L14;
    L15:
        r32 = new x0(0, r23, r02);
        r42.c0(r32);
    L16:
        C0464d.c(r23, (B5.c) r32, r42);
        return r23;
    L14:
        if (r32 != C0480l.f6456a) goto L16;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // A.InterfaceC0009d, A.InterfaceC0012f
    public float a() {
        switch(this.f75a) {
            case 1: goto L13;
            case 2: goto L11;
            case 3: goto L9;
            case 4: goto L7;
            default: goto L5;
        };
    L5:
        return 0;
    L7:
        return 0;
    L9:
        return 0;
    L11:
        return 0;
    L13:
        return 0;
    }

    @Override // A.InterfaceC0009d
    public void b(Y0.b r12, int r22, int[] r32, Y0.k r42, int[] r52) {
        switch(this.f75a) {
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L10;
            default: goto L5;
        };
    L14:
        AbstractC0014h.c(r22, r32, r52, false);
        return;
    L16:
        AbstractC0014h.b(r32, r52, false);
        return;
    L5:
        if (r42 != Y0.k.f7360a) goto L7;
        AbstractC0014h.b(r32, r52, false);
        return;
    L7:
        AbstractC0014h.c(r22, r32, r52, true);
        return;
    L10:
        if (r42 != Y0.k.f7360a) goto L12;
        AbstractC0014h.c(r22, r32, r52, false);
        return;
    L12:
        AbstractC0014h.b(r32, r52, true);
    }

    @Override // A.InterfaceC0012f
    public void c(int r12, B0.H r22, int[] r32, int[] r42) {
        AbstractC0014h.b(r32, r42, false);
    }

    public String toString() {
        switch(this.f75a) {
            case 1: goto L14;
            case 2: goto L12;
            case 3: goto L10;
            case 4: goto L8;
            case 5: goto L6;
            default: goto L5;
        };
    L6:
        return "Arrangement#Top";
    L8:
        return "Arrangement#Start";
    L10:
        return "Arrangement#End";
    L12:
        return "AbsoluteArrangement#Right";
    L14:
        return "AbsoluteArrangement#Left";
    L5:
        return super.toString();
    }
}
