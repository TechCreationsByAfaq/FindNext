package androidx.compose.foundation;

import S.C0488p;
import e0.InterfaceC1006q;
import kotlin.jvm.internal.m;
import v.w0;
import v.x0;
import x.EnumC1865P;

/* loaded from: classes.dex */
public final class f extends m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f8954a;

    public f(w0 r12) {
        this.f8954a = r12;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r10, Object r11, Object r12) {
        InterfaceC1006q r102 = (InterfaceC1006q) r10;
        C0488p r112 = (C0488p) r11;
        ((Number) r12).intValue();
        r112.T(1478351300);
        w0 r103 = this.f8954a;
        InterfaceC1006q r104 = x0.e(new ScrollSemanticsElement(r103), r103, EnumC1865P.f16471a, true, null, r103.f16099c, null, r112, 64).e(new ScrollingLayoutElement(r103));
        r112.p(false);
        return r104;
    }
}
