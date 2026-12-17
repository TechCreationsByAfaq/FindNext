package R1;

import D3.f;
import androidx.lifecycle.X;
import r.C1591I;
import x2.C1932d;

/* loaded from: classes.dex */
public class c extends X {

    /* renamed from: d, reason: collision with root package name */
    public static final f f6268d = null;

    /* renamed from: b, reason: collision with root package name */
    public final C1591I f6269b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6270c;

    static {
        f6268d = new f(6);
    }

    public c() {
        this.f6269b = new C1591I(0);
        this.f6270c = false;
    }

    @Override // androidx.lifecycle.X
    public final void b() {
        C1591I r02 = this.f6269b;
        int r12 = r02.f15010c;
        int r32 = 0;
    L4:
        if (r32 >= r12) goto L19;
        a r52 = (a) r02.f15009b[r32];
        C1932d r6 = r52.f6262l;
        r6.a();
        r6.f16838c = true;
        b r8 = r52.f6264n;
        if (r8 == null) goto L8;
        r52.g(r8);
    L8:
        a r9 = r6.f16836a;
        if (r9 == null) goto L18;
        if (r9 != r52) goto L16;
        r6.f16836a = null;
        if (r8 == null) goto L14;
        boolean r42 = r8.f6266b;
    L14:
        r6.f16839d = true;
        r6.f16837b = false;
        r6.f16838c = false;
        r6.f16840e = false;
        r32 = r32 + 1;
        goto L4
    L16:
        throw new IllegalArgumentException("Attempting to unregister the wrong listener");
    L18:
        throw new IllegalStateException("No listener register");
    L19:
        int r13 = r02.f15010c;
        Object[] r33 = r02.f15009b;
        int r53 = 0;
    L20:
        if (r53 >= r13) goto L22;
        r33[r53] = null;
        r53 = r53 + 1;
        goto L20
    L22:
        r02.f15010c = 0;
    }
}
