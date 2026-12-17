package E0;

import O5.InterfaceC0383i;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.Settings;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class z1 extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public N5.b f2159a;

    /* renamed from: b, reason: collision with root package name */
    public int f2160b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2161c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f2162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Uri f2163e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A1.a f2164f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N5.c f2165l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f2166m;

    public z1(ContentResolver r12, Uri r22, A1.a r32, N5.c r42, Context r52, InterfaceC1690d r6) {
        this.f2162d = r12;
        this.f2163e = r22;
        this.f2164f = r32;
        this.f2165l = r42;
        this.f2166m = r52;
        super(2, r6);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r9, InterfaceC1690d r10) {
        N5.c r42 = this.f2165l;
        A1.a r32 = this.f2164f;
        z1 r7 = new z1(this.f2162d, this.f2163e, r32, r42, this.f2166m, r10);
        r7.f2161c = r9;
        return r7;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((z1) create((InterfaceC0383i) r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007d -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f2160b;
        A1.a r22 = this.f2164f;
        ContentResolver r52 = this.f2162d;
        if (r12 == 0) goto L16;
        if (r12 == 1) goto L13;
        if (r12 != 2) goto L12;
        N5.b r13 = this.f2159a;
        InterfaceC0383i r6 = (InterfaceC0383i) this.f2161c;
        K2.h.R(r11);     // Catch: Throwable -> L9
    L8:
        InterfaceC0383i r112 = r6;
        N5.b r62 = r13;
    L18:
        this.f2161c = r112;     // Catch: Throwable -> L9
        this.f2159a = r62;     // Catch: Throwable -> L9
        this.f2160b = 1;     // Catch: Throwable -> L9
        Object r14 = r62.b(this);     // Catch: Throwable -> L9
        if (r14 != r02) goto L21;
        return r02;
    L21:
        N5.b r9 = r62;
        r6 = r112;
        r11 = r14;
        r13 = r9;
    L23:
        if (((Boolean) r11).booleanValue() == false) goto L27;
        r13.c();     // Catch: Throwable -> L9
        Float r7 = new Float(Settings.Global.getFloat(this.f2166m.getContentResolver(), "animator_duration_scale", 1.0f));     // Catch: Throwable -> L9
        this.f2161c = r6;     // Catch: Throwable -> L9
        this.f2159a = r13;     // Catch: Throwable -> L9
        this.f2160b = 2;     // Catch: Throwable -> L9
        if (r6.b(r7, this) != r02) goto L8;
        return r02;
    L27:
        r52.unregisterContentObserver(r22);
        return C1514n.f14137a;
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L13:
        r13 = this.f2159a;
        r6 = (InterfaceC0383i) this.f2161c;
        K2.h.R(r11);     // Catch: Throwable -> L9
        goto L23
    L16:
        K2.h.R(r11);
        r112 = (InterfaceC0383i) this.f2161c;
        r52.registerContentObserver(this.f2163e, false, r22);
        r62 = new N5.b(this.f2165l);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        r52.unregisterContentObserver(r22);
        throw th;
    }
}
