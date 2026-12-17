package a2;

import A.C0024s;
import S.C0488p;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import o5.C1514n;

/* loaded from: classes.dex */
public final class Z1 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f8145a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N1 f8146b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f8147c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8148d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedHashMap f8149e;

    public Z1(String r12, N1 r22, boolean r32, ArrayList r42, LinkedHashMap r52) {
        this.f8145a = r12;
        this.f8146b = r22;
        this.f8147c = r32;
        this.f8148d = r42;
        this.f8149e = r52;
    }

    @Override // B5.f
    public final Object invoke(Object r9, Object r10, Object r11) {
        C0024s r92 = (C0024s) r9;
        C0488p r6 = (C0488p) r10;
        int r102 = ((Number) r11).intValue();
        kotlin.jvm.internal.l.g(r92, "$this$BoxWithConstraints");
        if ((r102 & 6) != 0) goto L10;
        if (r6.f(r92) == false) goto L7;
        int r112 = 4;
    L8:
        r102 = r102 | r112;
        goto L10
    L7:
        r112 = 2;
    L10:
        if ((r102 & 19) == 18) goto L12;
    L15:
        int r93 = (int) r92.a();
        if (r93 <= 620) goto L18;
        int r52 = 620;
    L19:
        ArrayList r32 = this.f8148d;
        LinkedHashMap r42 = this.f8149e;
        G2.c(this.f8145a, this.f8146b, this.f8147c, r32, r42, r52, r6, 0);
    L21:
        return C1514n.f14137a;
    L18:
        r52 = r93;
        goto L19
    L12:
        if (r6.z() == false) goto L15;
        r6.N();
        goto L21
    }
}
