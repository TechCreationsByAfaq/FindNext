package a2;

import S.C0461b0;
import android.content.Context;
import androidx.lifecycle.C0705v;
import androidx.lifecycle.EnumC0699o;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: a2.l1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0600l1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public int f8408a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0705v f8409b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f8410c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S.X f8411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f8412e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S.X f8413f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S.X f8414l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0461b0 f8415m;

    public C0600l1(C0705v r12, Context r22, S.X r32, S.X r42, S.X r52, S.X r6, C0461b0 r7, InterfaceC1690d r8) {
        this.f8409b = r12;
        this.f8410c = r22;
        this.f8411d = r32;
        this.f8412e = r42;
        this.f8413f = r52;
        this.f8414l = r6;
        this.f8415m = r7;
        super(2, r8);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r10, InterfaceC1690d r11) {
        S.X r6 = this.f8414l;
        C0461b0 r7 = this.f8415m;
        return new C0600l1(this.f8409b, this.f8410c, this.f8411d, this.f8412e, this.f8413f, r6, r7, r11);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0600l1) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r14) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f8408a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r14);
    L15:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r14);
        kotlin.jvm.internal.x r6 = new kotlin.jvm.internal.x();
        S.X r7 = this.f8411d;
        S.X r8 = this.f8412e;
        S.X r9 = this.f8413f;
        S.X r10 = this.f8414l;
        C0596k1 r142 = new C0596k1(this.f8410c, r6, r7, r8, r9, r10, this.f8415m, null);
        this.f8408a = 1;
        C0705v r13 = this.f8409b;
        if (r13.f9412c != EnumC0699o.f9401a) goto L11;
    L10:
        Object r143 = r22;
    L13:
        if (r143 != r02) goto L15;
        return r02;
    L11:
        r143 = L5.F.h(new androidx.lifecycle.K(r13, r142, null), this);
        if (r143 != r02) goto L10;
        goto L10
    }
}
