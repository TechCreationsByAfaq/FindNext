package A4;

import B5.c;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;
import s4.C1684a;
import s4.C1686c;

/* loaded from: classes.dex */
public final class a extends m implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f263a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f264b;

    public a(double r12, int r32) {
        this.f263a = r32;
        this.f264b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r52) {
        C1684a r53 = (C1684a) r52;
        l.g(r53, "$this$rgba");
        int r02 = this.f263a;
        ArrayList r54 = r53.f15457b;
        r54.add(new C1686c((r02 >> 16) & 255));
        r54.add(new C1686c((r02 >> 8) & 255));
        r54.add(new C1686c(r02 & 255));
        NumberFormat r03 = NumberFormat.getNumberInstance(Locale.US);
        l.e(r03, "null cannot be cast to non-null type java.text.DecimalFormat");
        DecimalFormat r04 = (DecimalFormat) r03;
        r04.applyPattern("#.########");
        String r05 = r04.format(this.f264b);
        l.f(r05, "decimalFormat.format(alpha)");
        r54.add(new C1686c(Double.parseDouble(r05)));
        return C1514n.f14137a;
    }
}
