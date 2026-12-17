package A;

import E0.ComponentCallbacks2C0176c0;
import E0.ComponentCallbacks2C0179d0;
import a2.A1;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import com.google.firebase.auth.FirebaseAuth;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class w0 implements S.E {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f214a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f215b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f216c;

    public /* synthetic */ w0(int r12, Object r22, Object r32) {
        this.f214a = r12;
        this.f215b = r22;
        this.f216c = r32;
    }

    @Override // S.E
    public final void a() {
        Object r12 = this.f216c;
        Object r22 = this.f215b;
        switch(this.f214a) {
            case 0: goto L25;
            case 1: goto L23;
            case 2: goto L21;
            case 3: goto L19;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        ((u.f0) r22).g.remove((u.c0) r12);
        return;
    L6:
        ((u.J) r22).f15624a.n((u.G) r12);
        return;
    L8:
        ((SharedPreferences) r22).unregisterOnSharedPreferenceChangeListener((A1) r12);
        return;
    L10:
        ((FirebaseAuth) r22).f10654c.remove((a2.X) r12);
        return;
    L12:
        S.X r23 = (S.X) r22;
        z.l r32 = (z.l) r23.getValue();
        if (r32 == null) goto L29;
        z.k r42 = new z.k(r32);
        z.j r13 = (z.j) r12;
        if (r13 == null) goto L17;
        r13.b(r42);
    L17:
        r23.setValue(null);
        return;
    L29:
        return;
    L19:
        ((Context) r22).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C0179d0) r12);
        return;
    L21:
        ((Context) r22).getApplicationContext().unregisterComponentCallbacks((ComponentCallbacks2C0176c0) r12);
        return;
    L23:
        ((B.I) r22).f290c.add(r12);
        return;
    L25:
        y0 r24 = (y0) r22;
        int r33 = r24.f240t - 1;
        r24.f240t = r33;
        if (r33 != 0) goto L30;
        WeakHashMap r34 = r1.N.f15274a;
        View r14 = (View) r12;
        r1.D.u(r14, null);
        r1.N.j(r14, null);
        r14.removeOnAttachStateChangeListener(r24.f241u);
        return;
    }
}
