package i;

import android.view.ViewGroup;
import java.util.WeakHashMap;
import r1.N;
import r1.V;

/* renamed from: i.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1159h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12376a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C1170s f12377b;

    public /* synthetic */ RunnableC1159h(LayoutInflaterFactory2C1170s r12, int r22) {
        this.f12376a = r22;
        this.f12377b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean r02 = true;
        LayoutInflaterFactory2C1170s r12 = this.f12377b;
        int r22 = 0;
        switch(this.f12376a) {
            case 0: goto L21;
            default: goto L4;
        };
    L4:
        r12.f12445t.showAtLocation(r12.f12444s, 55, 0, 0);
        V r32 = r12.f12447v;
        if (r32 == null) goto L8;
        r32.b();
    L8:
        if (r12.f12449x == false) goto L14;
        ViewGroup r33 = r12.f12450y;
        if (r33 == null) goto L14;
        WeakHashMap r42 = N.f15274a;
        if (r33.isLaidOut() == false) goto L14;
    L16:
        if (r02 == false) goto L18;
        r12.f12444s.setAlpha(0.0f);
        V r03 = N.a(r12.f12444s);
        r03.a(1.0f);
        r12.f12447v = r03;
        r03.d(new C1160i(this, r22));
        return;
    L18:
        r12.f12444s.setAlpha(1.0f);
        r12.f12444s.setVisibility(0);
        return;
    L14:
        r02 = false;
        goto L16
    L21:
        if ((1 & r12.f12426X) == 0) goto L24;
        r12.j(0);
    L24:
        if ((r12.f12426X & 4096) == 0) goto L26;
        r12.j(108);
    L26:
        r12.f12425W = false;
        r12.f12426X = 0;
    }
}
