package E0;

import B.C0045n;
import S.C0495t;
import android.view.View;
import android.view.ViewGroup;
import com.neartrack.familygps.R;
import java.util.List;
import p5.AbstractC1545k;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public abstract class G1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f1817a = null;

    static {
        f1817a = new ViewGroup.LayoutParams(-2, -2);
    }

    public static final E1 a(AbstractC0169a r6, S.r r7, a0.a r8) {
        E1 r32 = null;
        if (I0.f1827a.compareAndSet(false, true) == false) goto L13;
        N5.c r02 = I2.b.b(1, 6, null);
        L5.F.x(L5.F.b((InterfaceC1696j) C0199l0.f2058p.getValue()), null, new H0(r02, null), 3);
        C0045n r22 = new C0045n(r02, 8);
        Object r03 = c0.m.f9689b;
        monitor-enter(r03);
        c0.m.f9694h = AbstractC1545k.D0((List) c0.m.f9694h, r22);     // Catch: Throwable -> L9
        monitor-exit(r03);
        c0.m.a();
    L9:
        th = move-exception;
        throw th;
    L13:
        if (r6.getChildCount() <= 0) goto L18;
        View r04 = r6.getChildAt(0);
        if ((r04 instanceof B) == false) goto L17;
        B r05 = (B) r04;
    L19:
        if (r05 != null) goto L21;
        r05 = new B(r6.getContext(), r7.h());
        r6.addView(r05.getView(), f1817a);
    L21:
        C0495t r12 = new C0495t(r7, new B.O(r05.getRoot()));
        Object r62 = r05.getView().getTag(R.id.wrapped_composition_tag);
        if ((r62 instanceof E1) == false) goto L24;
        r32 = (E1) r62;
    L24:
        if (r32 != null) goto L26;
        r32 = new E1(r05, r12);
        r05.getView().setTag(R.id.wrapped_composition_tag, r32);
    L26:
        r32.g(r8);
        if (kotlin.jvm.internal.l.c(r05.getCoroutineContext(), r7.h()) == true) goto L29;
        r05.setCoroutineContext(r7.h());
    L29:
        return r32;
    L17:
        r05 = null;
        goto L19
    L18:
        r6.removeAllViews();
        goto L17
    }
}
