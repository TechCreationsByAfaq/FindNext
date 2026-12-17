package D4;

import com.mapbox.maps.MapboxMap;
import java.util.HashMap;
import t1.AbstractC1709a;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: d, reason: collision with root package name */
    public static final N1.a f1678d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f1679e = null;

    /* renamed from: a, reason: collision with root package name */
    public final MapboxMap f1680a;

    /* renamed from: b, reason: collision with root package name */
    public final MapboxMap f1681b;

    /* renamed from: c, reason: collision with root package name */
    public final MapboxMap f1682c;

    static {
        kotlin.jvm.internal.l.f(AbstractC1709a.b(0.0f, 0.0f, 0.25f, 1.0f), "create(\n      0.0f,\n    …  0.25f,\n      1.0f\n    )");
        f1678d = new N1.a(N1.a.f4124d);
        HashMap r02 = new HashMap();
        r02.put(o.f1654e, q.f1665b);
        r02.put(o.f1652c, q.f1666c);
        r02.put(o.f1655f, q.f1667d);
        r02.put(o.f1653d, q.f1668e);
        r02.put(o.f1650a, q.f1669f);
        r02.put(o.f1651b, q.f1670l);
        f1679e = r02;
    }

    public s(C4.k r22) {
        kotlin.jvm.internal.l.g(r22, "mapDelegateProvider");
        this.f1680a = r22.f997d;
        this.f1681b = r22.f996c;
        this.f1682c = r22.f995b;
    }

    public static final double a(double r7, double r9, double r11, int r13) {
        double r02 = (r7 * r7) - (r9 * r9);
        if (r13 != 0) goto L5;
        int r32 = 1;
    L6:
        double r33 = ((((r32 * 2.0164d) * 2.0164d) * r11) * r11) + r02;
        double r03 = 2;
        if (r13 != 0) goto L9;
        r7 = r9;
    L9:
        double r34 = r33 / (((r03 * r7) * 2.0164d) * r11);
        return Math.log(Math.sqrt((r34 * r34) + 1) - r34);
    L5:
        r32 = -1;
        goto L6
    }
}
