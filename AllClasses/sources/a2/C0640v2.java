package a2;

import a.AbstractC0552a;
import a4.C0658a;
import android.content.Context;
import android.os.SystemClock;
import b4.C0734a;
import c4.C0805b;
import c4.C0806c;
import com.google.android.gms.internal.base.zav;
import com.google.android.gms.internal.mlkit_code_scanner.zzoz;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Arrays;
import java.util.List;
import o5.C1514n;
import p5.AbstractC1545k;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.v2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0640v2 extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public int f8640a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8641b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S.X f8642c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f8644e;

    public C0640v2(Context r12, S.X r22, S.X r32, S.X r42, InterfaceC1690d r52) {
        this.f8641b = r12;
        this.f8642c = r22;
        this.f8643d = r32;
        this.f8644e = r42;
        super(1, r52);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r8) {
        S.X r32 = this.f8643d;
        S.X r42 = this.f8644e;
        return new C0640v2(this.f8641b, this.f8642c, r32, r42, r8);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((C0640v2) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r12) {
        EnumC1740a r22 = EnumC1740a.f15587a;
        int r32 = this.f8640a;
        if (r32 == 0) goto L8;
        if (r32 != 1) goto L7;
        K2.h.R(r12);
    L19:
        String r122 = ((zzoz) ((C0658a) r12).f8715a.f877b).zzm();
        K5.e r02 = AbstractC0567d0.f8225a;
        String r03 = null;
        if (r122 == null) goto L26;
        String r123 = K5.f.C0(r122).toString();
        if (r123 == null) goto L26;
        if (AbstractC0567d0.f8225a.a(r123) == false) goto L26;
        r03 = r123;
    L26:
        if (r03 != null) goto L28;
        this.f8642c.setValue("This QR code is not a FindNext invitation.");
    L30:
        return C1514n.f14137a;
    L28:
        this.f8643d.setValue(r03);
        S.X r124 = this.f8644e;
        r124.setValue(AbstractC1545k.D0(AbstractC1545k.s0((List) r124.getValue()), P1.f7944l));
        goto L30
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r12);
        C0806c r42 = new C0806c(this.f8641b, new C0734a(256));
        com.google.android.gms.common.d r125 = com.google.android.gms.common.d.getInstance();
        Context r6 = r42.f9866a;
        if (r125.getApkVersion(r6) >= 221500000) goto L11;
        r42.b(207, SystemClock.elapsedRealtime(), System.currentTimeMillis());
        Task r126 = Tasks.forException(new U3.a("Code scanner module is not supported on current Google Play Services version, please upgrade.", 207));
    L16:
        kotlin.jvm.internal.l.f(r126, "startScan(...)");
        this.f8640a = 1;
        r12 = AbstractC0552a.w(r126, this);
        if (r12 != r22) goto L19;
        return r22;
    L11:
        C2.i r127 = new C2.i(r6, null, C2.i.f902a, com.google.android.gms.common.api.e.j, com.google.android.gms.common.api.l.f10309c);
        com.google.android.gms.common.api.r[] r33 = {C0805b.f9863a};
        com.google.android.gms.common.internal.I.h(r33[0], "Requested API must not be null.");
        C2.a r34 = C2.a.b(Arrays.asList(r33), false);
        if (r34.f892a.isEmpty() == false) goto L14;
        Task r128 = Tasks.forResult(new B2.a(0, true));
    L15:
        r126 = r128.onSuccessTask(new C2.f(r42, 10));
        goto L16
    L14:
        com.google.android.gms.common.api.internal.A r52 = com.google.android.gms.common.api.internal.B.a();
        r52.f10172c = new com.google.android.gms.common.c[]{zav.zaa};
        r52.f10173d = 27301;
        r52.f10171b = false;
        r52.f10170a = new C2.f(r127, r34);
        r128 = r127.doRead(r52.a());
        goto L15
    }
}
