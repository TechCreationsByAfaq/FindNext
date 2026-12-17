package u4;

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

/* renamed from: u4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1780b {

    /* renamed from: a, reason: collision with root package name */
    public String f15876a;

    /* renamed from: b, reason: collision with root package name */
    public MapboxStyleManager f15877b;

    /* renamed from: c, reason: collision with root package name */
    public final C1511k f15878c;

    public AbstractC1780b() {
        this.f15878c = I2.b.L(new E(this, 8));
    }

    public final Value a() {
        HashMap r02 = new HashMap();
        Collection r12 = ((HashMap) this.f15878c.getValue()).values();
        l.f(r12, "layerProperties.values");
        Iterator r13 = r12.iterator();
    L4:
        if (r13.hasNext() == false) goto L7;
        C1848a r22 = (C1848a) r13.next();
        r02.put(r22.f16367a, r22.f16369c);
        goto L4
    L7:
        return new Value(r02);
    }

    public abstract String b();

    public abstract String c();

    public final String toString() {
        StringBuilder r02 = new StringBuilder("[");
        Collection r12 = ((HashMap) this.f15878c.getValue()).values();
        l.f(r12, "layerProperties.values");
        return r.u(r02, AbstractC1545k.z0(r12, null, null, null, C1779a.f15875a, 31), "}]");
    }
}
