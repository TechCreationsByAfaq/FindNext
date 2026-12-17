package Q4;

import C.C0110l;
import T3.A;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import java.util.LinkedHashSet;
import o.v1;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class l extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f5900a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5901b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v1 f5902c;

    public l(v1 r12, InterfaceC1690d r22) {
        this.f5902c = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        l r02 = new l(this.f5902c, r42);
        r02.f5901b = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((l) create((N5.s) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f5900a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r11);
    L22:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r11);
        N5.s r112 = (N5.s) this.f5901b;
        k r13 = new k(r112);
        v1 r32 = this.f5902c;
        n r42 = (n) r32.f13957a;
        r42.getClass();
        LinkedHashSet r52 = r42.f5908c;
        if (r52.isEmpty() == false) goto L18;
        Sensor r6 = r42.f5910e;
        if (r6 == null) goto L13;
        boolean r7 = true;
    L14:
        SensorManager r9 = r42.f5907b;
        if (r7 == false) goto L17;
        r9.registerListener(r42, r6, 100000);
        goto L18
    L17:
        r9.registerListener(r42, r42.f5911f, 100000);
        r9.registerListener(r42, r42.g, 100000);
        goto L18
    L13:
        r7 = false;
    L18:
        r52.add(r13);
        C0110l r43 = new C0110l(17, r32, r13);
        this.f5900a = 1;
        if (A.n(r112, r43, this) != r02) goto L22;
        return r02;
    }
}
