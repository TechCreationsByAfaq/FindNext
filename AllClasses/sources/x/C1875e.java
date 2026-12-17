package x;

import S.C0464d;
import S.InterfaceC0473h0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import o5.C1514n;
import x0.AbstractC1925n;
import x0.C1927p;

/* renamed from: x.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1875e extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final C1875e f16531b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1875e f16532c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C1875e f16533d = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16534a;

    static {
        f16531b = new C1875e(1, 0);
        f16532c = new C1875e(1, 1);
        f16533d = new C1875e(1, 2);
    }

    public /* synthetic */ C1875e(int r12, int r22) {
        this.f16534a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f16534a) {
            case 0: goto L8;
            case 1: goto L7;
            default: goto L4;
        };
    L4:
        ((Number) r22).floatValue();
        return C1514n.f14137a;
    L8:
        S.R0 r02 = AndroidCompositionLocals_androidKt.f9091b;
        a0.d r23 = (a0.d) ((InterfaceC0473h0) r22);
        r23.getClass();
        if (((Context) C0464d.N(r23, r02)).getPackageManager().hasSystemFeature("android.software.leanback") == true) goto L12;
        InterfaceC1873d.f16527a.getClass();
        return C1871c.f16522c;
    L12:
        return AbstractC1879g.f16542b;
    L7:
        return Boolean.valueOf(!AbstractC1925n.e(((C1927p) r22).f16755i, 2));
    }
}
