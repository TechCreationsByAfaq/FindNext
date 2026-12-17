package x4;

import S0.E;
import S0.r;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxStyleManager;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.l;
import o5.C1511k;
import p5.AbstractC1545k;
import w4.C1848a;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f16985a;

    /* renamed from: b, reason: collision with root package name */
    public final C1511k f16986b;

    /* renamed from: c, reason: collision with root package name */
    public final C1511k f16987c;

    /* renamed from: d, reason: collision with root package name */
    public MapboxStyleManager f16988d;

    public c(String r22) {
        l.g(r22, "sourceId");
        this.f16985a = r22;
        this.f16986b = I2.b.L(new E(this, 13));
        this.f16987c = I2.b.L(C1949b.f16984a);
    }

    public final Value a() {
        HashMap r02 = new HashMap();
        Collection r12 = ((HashMap) this.f16986b.getValue()).values();
        l.f(r12, "sourceProperties.values");
        Iterator r13 = r12.iterator();
    L4:
        if (r13.hasNext() == false) goto L7;
        C1848a r22 = (C1848a) r13.next();
        r02.put(r22.f16367a, r22.f16369c);
        goto L4
    L7:
        return new Value(r02);
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("[sourceId = ");
        r02.append(this.f16985a);
        r02.append(", ");
        Collection r12 = ((HashMap) this.f16986b.getValue()).values();
        l.f(r12, "sourceProperties.values");
        return r.u(r02, AbstractC1545k.z0(r12, null, null, null, C1948a.f16983a, 31), "}]");
    }
}
