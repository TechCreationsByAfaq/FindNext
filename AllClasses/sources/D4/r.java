package D4;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class r implements E4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ double f1672a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ double f1673b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1674c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f1675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f1676e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f1677f;

    public r(double r12, s r32, double r42, boolean r6, double r7, double r9, double r11) {
        this.f1672a = r12;
        this.f1673b = r42;
        this.f1674c = r6;
        this.f1675d = r7;
        this.f1676e = r9;
        this.f1677f = r11;
    }

    @Override // E4.i
    public final boolean a(Serializable r32, Object r42, Object[] r52) {
        kotlin.jvm.internal.l.g(r32, "cameraCurrentValue");
        kotlin.jvm.internal.l.g(r42, "startValue");
        kotlin.jvm.internal.l.g(r52, "values");
        if (this.f1672a != 0.0d) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float r10, Object r11, Object r12) {
        ((Number) r11).doubleValue();
        ((Number) r12).doubleValue();
        if (Float.isNaN(r10) == false) goto L5;
        r10 = 0.0f;
    L5:
        double r102 = r10 * this.f1672a;
        int r122 = 1;
        double r02 = 1;
        if (this.f1674c == true) goto L8;
        double r52 = this.f1677f;
        double r103 = Math.cosh(r52) / Math.cosh((1.42d * r102) + r52);
    L13:
        return Double.valueOf((Math.log(r02 / r103) / D5.a.f1688a) + this.f1673b);
    L8:
        if (this.f1675d >= this.f1676e) goto L10;
        r122 = -1;
    L10:
        r103 = Math.exp((r122 * 1.42d) * r102);
        goto L13
    }
}
