package a2;

import S.C0464d;
import S.C0488p;
import e0.InterfaceC1006q;
import java.util.List;
import java.util.Map;
import o5.C1514n;
import r0.C1628f;

/* loaded from: classes.dex */
public final /* synthetic */ class J0 implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7839a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7840b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f7841c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f7844f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f7845l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f7846m;

    public /* synthetic */ J0(String r22, N1 r32, boolean r42, List r52, Map r6, int r7, int r8) {
        this.f7839a = 1;
        this.f7840b = r22;
        this.f7844f = r32;
        this.f7841c = r42;
        this.f7845l = r52;
        this.f7846m = r6;
        this.f7842d = r7;
        this.f7843e = r8;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.Map] */
    @Override // B5.e
    public final Object invoke(Object r10, Object r11) {
        switch(this.f7839a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        C0488p r7 = (C0488p) r10;
        ((Integer) r11).getClass();
        int r8 = C0464d.W(this.f7843e | 1);
        N1 r22 = (N1) this.f7844f;
        ?? r42 = this.f7845l;
        ?? r52 = this.f7846m;
        int r6 = this.f7842d;
        G2.c(this.f7840b, r22, this.f7841c, r42, r52, r6, r7, r8);
        return C1514n.f14137a;
    L6:
        C0488p r53 = (C0488p) r10;
        ((Integer) r11).getClass();
        int r62 = C0464d.W(this.f7842d | 1);
        String r02 = this.f7840b;
        B5.a r43 = (B5.a) this.f7846m;
        int r72 = this.f7843e;
        X0.f(r02, (InterfaceC1006q) this.f7844f, (C1628f) this.f7845l, this.f7841c, r43, r53, r62, r72);
        return C1514n.f14137a;
    }

    public /* synthetic */ J0(String r22, InterfaceC1006q r32, C1628f r42, boolean r52, B5.a r6, int r7, int r8) {
        this.f7839a = 0;
        this.f7840b = r22;
        this.f7844f = r32;
        this.f7845l = r42;
        this.f7841c = r52;
        this.f7846m = r6;
        this.f7842d = r7;
        this.f7843e = r8;
    }
}
