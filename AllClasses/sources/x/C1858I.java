package x;

import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1858I extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.x f16423a;

    /* renamed from: b, reason: collision with root package name */
    public int f16424b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16425c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f16426d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1888k0 f16427e;

    public C1858I(kotlin.jvm.internal.x r12, C1888k0 r22, InterfaceC1690d r32) {
        this.f16426d = r12;
        this.f16427e = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        C1858I r02 = new C1858I(this.f16426d, this.f16427e, r52);
        r02.f16425c = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1858I) create((B5.c) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0041 -> B:25:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004d -> B:24:0x0050). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16424b;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        kotlin.jvm.internal.x r13 = this.f16423a;
        B5.c r32 = (B5.c) this.f16425c;
        K2.h.R(r7);
    L24:
        AbstractC1905u r52 = (AbstractC1905u) r7;
    L25:
        r13.f12981a = r52;
    L9:
        r13 = this.f16426d;
        Object r72 = r13.f12981a;
        if ((r72 instanceof C1904t) == true) goto L27;
        if ((r72 instanceof C1899q) == true) goto L27;
        r52 = null;
        if ((r72 instanceof r) == false) goto L16;
        r r73 = (r) r72;
    L17:
        if (r73 == null) goto L19;
        r32.invoke(r73);
    L19:
        N5.c r74 = this.f16427e.f16593y;
        if (r74 == null) goto L25;
        this.f16425c = r32;
        this.f16423a = r13;
        this.f16424b = 1;
        r7 = r74.a(this);
        if (r7 != r02) goto L24;
        return r02;
    L16:
        r73 = null;
    L27:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        r32 = (B5.c) this.f16425c;
        goto L9
    }
}
