package R1;

import C.y;
import K2.h;
import Y0.o;
import androidx.lifecycle.B;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1783c;
import w0.InterfaceC1843a;
import x.C1870b0;
import x.C1903s0;
import x2.C1932d;

/* loaded from: classes.dex */
public final class b implements B, InterfaceC1843a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6265a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6266b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6267c;

    public b(C1932d r12, y r22) {
        this.f6265a = 0;
        this.f6266b = false;
        this.f6267c = r22;
    }

    @Override // w0.InterfaceC1843a
    public long C(int r22, long r32, long r52) {
        if (this.f6266b == false) goto L9;
        C1903s0 r23 = (C1903s0) this.f6267c;
        if (r23.f16642a.b() == false) goto L8;
        return 0;
    L8:
        return r23.g(r23.c(r23.f16642a.d(r23.c(r23.f(r52)))));
    L9:
        return 0;
    }

    @Override // w0.InterfaceC1843a
    public /* synthetic */ long Y(int r12, long r22) {
        return 0;
    }

    @Override // w0.InterfaceC1843a
    public Object e0(long r32, long r52, InterfaceC1690d r7) {
        if ((r7 instanceof C1870b0) == false) goto L7;
        C1870b0 r33 = (C1870b0) r7;
        int r42 = r33.f16519d;
        if ((r42 & Integer.MIN_VALUE) == 0) goto L7;
        r33.f16519d = r42 - Integer.MIN_VALUE;
    L8:
        Object r43 = r33.f16517b;
        EnumC1740a r72 = EnumC1740a.f15587a;
        int r02 = r33.f16519d;
        if (r02 == 0) goto L14;
        if (r02 != 1) goto L13;
        r52 = r33.f16516a;
        h.R(r43);
    L19:
        long r34 = o.d(r52, ((o) r43).f7368a);
    L22:
        return new o(r34);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r43);
        if (this.f6266b == false) goto L20;
        r33.f16516a = r52;
        r33.f16519d = 1;
        r43 = ((C1903s0) this.f6267c).b(r52, r33);
        if (r43 != r72) goto L19;
        return r72;
    L20:
        r34 = 0;
    L7:
        r33 = new C1870b0(this, (AbstractC1783c) r7);
        goto L8
    }

    @Override // androidx.lifecycle.B
    public void t(Object r32) {
        y r02 = (y) this.f6267c;
        r02.getClass();
        Void r33 = (Void) r32;
        SignInHubActivity r34 = (SignInHubActivity) r02.f877b;
        r34.setResult(r34.f10144G, r34.f10145H);
        r34.finish();
        this.f6266b = true;
    }

    public String toString() {
        switch(this.f6265a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return super.toString();
    L7:
        return ((y) this.f6267c).toString();
    }

    @Override // w0.InterfaceC1843a
    public Object v(long r12, InterfaceC1690d r32) {
        return new o(0);
    }

    public b(C1903s0 r22, boolean r32) {
        this.f6265a = 1;
        this.f6267c = r22;
        this.f6266b = r32;
    }
}
