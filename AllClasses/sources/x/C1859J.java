package x;

import java.util.concurrent.CancellationException;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: x.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1859J extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.x f16430a;

    /* renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.x f16431b;

    /* renamed from: c, reason: collision with root package name */
    public int f16432c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f16433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1888k0 f16434e;

    public C1859J(C1888k0 r12, InterfaceC1690d r22) {
        this.f16434e = r12;
        super(2, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        C1859J r02 = new C1859J(this.f16434e, r42);
        r02.f16433d = r32;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C1859J) create((L5.D) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0083 -> B:19:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00d3 -> B:19:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00da -> B:19:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00e7 -> B:19:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00f5 -> B:11:0x0029). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f16432c;
        C1514n r22 = C1514n.f14137a;
        C1888k0 r32 = this.f16434e;
        switch(r12) {
            case 0: goto L18;
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L7;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        L5.D r13 = (L5.D) this.f16433d;
        K2.h.R(r10);
    L11:
        L5.D r6 = r13;
    L20:
        if (L5.F.s(r6) == false) goto L55;
        kotlin.jvm.internal.x r14 = new kotlin.jvm.internal.x();
        N5.c r102 = r32.f16593y;
        if (r102 == null) goto L28;
        this.f16433d = r6;
        this.f16430a = r14;
        this.f16431b = r14;
        this.f16432c = 1;
        r10 = r102.a(this);
        if (r10 != r02) goto L26;
        return r02;
    L26:
        kotlin.jvm.internal.x r52 = r14;
    L27:
        AbstractC1905u r103 = (AbstractC1905u) r10;
    L29:
        r14.f12981a = r103;
        Object r104 = r52.f12981a;
        if ((r104 instanceof C1902s) == false) goto L20;
        this.f16433d = r6;
        this.f16430a = r52;
        this.f16431b = null;
        this.f16432c = 2;
        if (C1888k0.y0(r32, (C1902s) r104, this) != r02) goto L34;
        return r02;
    L34:
        kotlin.jvm.internal.x r15 = r52;
        L5.D r53 = r6;
    L35:
        C1858I r105 = new C1858I(r15, r32, null);     // Catch: CancellationException -> L15
        this.f16433d = r53;     // Catch: CancellationException -> L15
        this.f16430a = r15;     // Catch: CancellationException -> L15
        this.f16432c = 3;     // Catch: CancellationException -> L15
        v.f0 r62 = v.f0.f16001b;     // Catch: CancellationException -> L15
        C1903s0 r8 = r32.f16585H;     // Catch: CancellationException -> L15
        Object r106 = r8.e(r62, new C1872c0(r105, r8, null), this);     // Catch: CancellationException -> L15
        if (r106 == EnumC1740a.f15587a) goto L39;
        r106 = r22;
    L39:
        if (r106 == r02) goto L40;
    L14:
        r6 = r53;
        Object r107 = r15.f12981a;     // Catch: CancellationException -> L46
        if ((r107 instanceof C1904t) == false) goto L48;
        kotlin.jvm.internal.l.e(r107, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped");     // Catch: CancellationException -> L46
        this.f16433d = r6;     // Catch: CancellationException -> L46
        this.f16430a = null;     // Catch: CancellationException -> L46
        this.f16432c = 4;     // Catch: CancellationException -> L46
        if (C1888k0.z0(r32, (C1904t) r107, this) != r02) goto L20;
        return r02;
    L48:
        if ((r107 instanceof C1899q) == false) goto L20;
        this.f16433d = r6;     // Catch: CancellationException -> L46
        this.f16430a = null;     // Catch: CancellationException -> L46
        this.f16432c = 5;     // Catch: CancellationException -> L46
        if (C1888k0.x0(r32, this) != r02) goto L20;
        return r02;
    L46:
        r13 = r6;
    L52:
        this.f16433d = r13;
        this.f16430a = null;
        this.f16432c = 6;
        if (C1888k0.x0(r32, this) != r02) goto L11;
        return r02;
    L40:
        return r02;
    L15:
        r13 = r53;
        goto L52
    L28:
        r52 = r14;
        r103 = null;
        goto L29
    L55:
        return r22;
    L7:
        r13 = (L5.D) this.f16433d;
    L59:
        K2.h.R(r10);     // Catch: CancellationException -> L56
    L10:
        r13 = (L5.D) this.f16433d;
        goto L59
    L12:
        r15 = this.f16430a;
        r53 = (L5.D) this.f16433d;
        K2.h.R(r10);     // Catch: CancellationException -> L15
        goto L14
    L16:
        r15 = this.f16430a;
        r53 = (L5.D) this.f16433d;
        K2.h.R(r10);
        goto L35
    L17:
        r14 = this.f16431b;
        r52 = this.f16430a;
        r6 = (L5.D) this.f16433d;
        K2.h.R(r10);
        goto L27
    L18:
        K2.h.R(r10);
        r6 = (L5.D) this.f16433d;
        goto L20
    L5:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
