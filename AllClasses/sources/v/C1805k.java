package v;

import java.util.ArrayList;
import k0.C1243c;
import o5.C1514n;
import p5.AbstractC1545k;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1788h;
import x.Q0;
import x0.C1918g;
import x0.C1926o;
import x0.C1927p;

/* renamed from: v.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1805k extends AbstractC1788h implements B5.e {

    /* renamed from: b, reason: collision with root package name */
    public int f16030b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16031c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1807m f16032d;

    public C1805k(C1807m r12, InterfaceC1690d r22) {
        this.f16032d = r12;
        super(r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C1805k r02 = new C1805k(this.f16032d, r42);
        r02.f16031c = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1805k) create((x0.y) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0055 -> B:17:0x0058). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r13) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16030b;
        C1807m r42 = this.f16032d;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        x0.y r14 = (x0.y) this.f16031c;
        K2.h.R(r13);
    L17:
        ?? r132 = ((C1918g) r13).f16734a;
        ArrayList r32 = new ArrayList(r132.size());
        int r52 = r132.size();
        int r6 = 0;
        int r7 = 0;
    L18:
        if (r7 >= r52) goto L23;
        Object r8 = r132.get(r7);
        if (((C1927p) r8).f16751d == false) goto L22;
        r32.add(r8);
    L22:
        r7 = r7 + 1;
        goto L18
    L23:
        int r133 = r32.size();
    L25:
        if (r6 >= r133) goto L32;
        Object r72 = r32.get(r6);
        long r82 = ((C1927p) r72).f16748a;
        C1926o r10 = r42.f16045l;
        if ((r10 instanceof C1926o) == false) goto L31;
        if (r82 != r10.f16747a) goto L31;
    L33:
        C1927p r73 = (C1927p) r72;
        if (r73 != null) goto L36;
        r73 = (C1927p) AbstractC1545k.v0(r32);
    L36:
        if (r73 == null) goto L39;
        r42.f16045l = new C1926o(r73.f16748a);
        r42.f16039a = new C1243c(r73.f16750c);
    L39:
        if (r32.isEmpty() == true) goto L40;
    L14:
        this.f16031c = r14;
        this.f16030b = 2;
        r13 = f5.f.d(r14, this);
        if (r13 != r02) goto L17;
        return r02;
    L40:
        r42.f16045l = null;
        return C1514n.f14137a;
    L31:
        r6 = r6 + 1;
        goto L25
    L32:
        r72 = null;
        goto L33
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r14 = (x0.y) this.f16031c;
        K2.h.R(r13);
    L13:
        C1927p r134 = (C1927p) r13;
        r42.f16045l = new C1926o(r134.f16748a);
        r42.f16039a = new C1243c(r134.f16750c);
        goto L14
    L10:
        K2.h.R(r13);
        r14 = (x0.y) this.f16031c;
        this.f16031c = r14;
        this.f16030b = 1;
        r13 = Q0.c(r14, this, 2);
        if (r13 != r02) goto L13;
        return r02;
    }
}
