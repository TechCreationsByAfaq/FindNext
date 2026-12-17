package J0;

import B3.AbstractC0083h;
import L5.D;
import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;
import l0.M;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class b extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f3069a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f3070b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ScrollCaptureSession f3071c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Rect f3072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Consumer f3073e;

    public b(f r12, ScrollCaptureSession r22, Rect r32, Consumer r42, InterfaceC1690d r52) {
        this.f3070b = r12;
        this.f3071c = r22;
        this.f3072d = r32;
        this.f3073e = r42;
        super(2, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r7, InterfaceC1690d r8) {
        ScrollCaptureSession r22 = this.f3071c;
        Rect r32 = this.f3072d;
        Consumer r42 = this.f3073e;
        return new b(this.f3070b, r22, r32, r42, r8);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((b) create((D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r8) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f3069a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r8);
    L11:
        AbstractC0083h.x(this.f3073e, M.A((Y0.i) r8));
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r8);
        ScrollCaptureSession r82 = this.f3071c;
        Rect r32 = this.f3072d;
        Y0.i r13 = new Y0.i(r32.left, r32.top, r32.right, r32.bottom);
        this.f3069a = 1;
        r8 = f.a(this.f3070b, r82, r13, this);
        if (r8 != r02) goto L11;
        return r02;
    }
}
