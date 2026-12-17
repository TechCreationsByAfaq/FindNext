package v;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final Context f15916a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15917b;

    /* renamed from: c, reason: collision with root package name */
    public long f15918c;

    /* renamed from: d, reason: collision with root package name */
    public EdgeEffect f15919d;

    /* renamed from: e, reason: collision with root package name */
    public EdgeEffect f15920e;

    /* renamed from: f, reason: collision with root package name */
    public EdgeEffect f15921f;
    public EdgeEffect g;

    /* renamed from: h, reason: collision with root package name */
    public EdgeEffect f15922h;

    /* renamed from: i, reason: collision with root package name */
    public EdgeEffect f15923i;
    public EdgeEffect j;

    /* renamed from: k, reason: collision with root package name */
    public EdgeEffect f15924k;

    public H(Context r12, int r22) {
        this.f15916a = r12;
        this.f15917b = r22;
        this.f15918c = 0;
    }

    public static boolean f(EdgeEffect r02) {
        if (r02 != null) goto L6;
        return false;
    L6:
        return !r02.isFinished();
    }

    public static boolean g(EdgeEffect r42) {
        boolean r02 = false;
        if (r42 != null) goto L6;
        return false;
    L6:
        if (Build.VERSION.SDK_INT < 31) goto L8;
        float r43 = C1808n.f16047a.b(r42);
    L10:
        if (r43 != 0.0f) goto L13;
        r02 = true;
    L13:
        return !r02;
    L8:
        r43 = 0.0f;
        goto L10
    }

    public final EdgeEffect a() {
        int r02 = Build.VERSION.SDK_INT;
        Context r22 = this.f15916a;
        if (r02 < 31) goto L5;
        EdgeEffect r03 = C1808n.f16047a.a(r22, null);
    L6:
        r03.setColor(this.f15917b);
        if (Y0.j.a(this.f15918c, 0) == true) goto L9;
        long r12 = this.f15918c;
        r03.setSize((int) (r12 >> 32), (int) (r12 & 4294967295L));
    L9:
        return r03;
    L5:
        r03 = new Q(r22);
        goto L6
    }

    public final EdgeEffect b() {
        EdgeEffect r02 = this.f15920e;
        if (r02 != null) goto L6;
        EdgeEffect r03 = a();
        this.f15920e = r03;
        return r03;
    L6:
        return r02;
    }

    public final EdgeEffect c() {
        EdgeEffect r02 = this.f15921f;
        if (r02 != null) goto L6;
        EdgeEffect r03 = a();
        this.f15921f = r03;
        return r03;
    L6:
        return r02;
    }

    public final EdgeEffect d() {
        EdgeEffect r02 = this.g;
        if (r02 != null) goto L6;
        EdgeEffect r03 = a();
        this.g = r03;
        return r03;
    L6:
        return r02;
    }

    public final EdgeEffect e() {
        EdgeEffect r02 = this.f15919d;
        if (r02 != null) goto L6;
        EdgeEffect r03 = a();
        this.f15919d = r03;
        return r03;
    L6:
        return r02;
    }
}
