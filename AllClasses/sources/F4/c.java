package F4;

import S0.r;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.interactions.FeaturesetFeature;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c extends m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2280a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f2281b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f2282c;

    public /* synthetic */ c(f r12, Map r22, int r32) {
        this.f2280a = r32;
        this.f2281b = r12;
        this.f2282c = r22;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r7, Object r8) {
        switch(this.f2280a) {
            case 0: goto L23;
            case 1: goto L19;
            default: goto L4;
        };
    L4:
        Boolean r02 = Boolean.FALSE;
        FeaturesetFeature r72 = (FeaturesetFeature) r7;
        l.g(r72, "selectedFeature");
        l.g((InteractionContext) r8, "<anonymous parameter 1>");
        JSONObject r73 = r72.getProperties();
        f r82 = this.f2281b;
        String r74 = r73.optString(r82.e(), "");
        if (l.c(r74, "") == false) goto L7;
    L18:
        return r02;
    L7:
        if (((G4.a) this.f2282c.get(r74)) == null) goto L18;
        ArrayList r75 = r82.f2303r;
        if ((r75 instanceof Collection) == true) goto L11;
    L13:
        Iterator r76 = r75.iterator();
        if (r76.hasNext() == false) goto L18;
        throw r.o(r76);
    L11:
        if (r75.isEmpty() == false) goto L13;
    L19:
        Boolean r03 = Boolean.FALSE;
        FeaturesetFeature r77 = (FeaturesetFeature) r7;
        l.g(r77, "selectedFeature");
        l.g((InteractionContext) r8, "<anonymous parameter 1>");
        String r78 = r77.getProperties().optString(this.f2281b.e(), "");
        if (l.c(r78, "") == true) goto L22;
        G4.a r79 = (G4.a) this.f2282c.get(r78);
    L22:
        return r03;
    L23:
        Boolean r04 = Boolean.FALSE;
        FeaturesetFeature r710 = (FeaturesetFeature) r7;
        l.g(r710, "selectedFeature");
        l.g((InteractionContext) r8, "<anonymous parameter 1>");
        JSONObject r711 = r710.getProperties();
        f r83 = this.f2281b;
        String r712 = r711.optString(r83.e(), "");
        if (l.c(r712, "") == true) goto L61;
        G4.a r713 = (G4.a) this.f2282c.get(r712);
        if (r713 == null) goto L61;
        ArrayList r12 = r83.f2302q;
        if ((r12 instanceof Collection) == true) goto L30;
    L32:
        Iterator r13 = r12.iterator();
        if (r13.hasNext() == true) goto L60;
    L34:
        LinkedHashMap r14 = r83.f2292e;
        String r22 = r713.f2739a;
        boolean r32 = r14.containsKey(r22);
        ArrayList r42 = r83.f2304s;
        if (r32 == false) goto L46;
        r713.f2742d = !r713.f2742d;
        r14.put(r22, r713);
        Iterator r84 = r42.iterator();
        if (r84.hasNext() == false) goto L61;
        if (r84.next() != null) goto L45;
        if (r713.f2742d == false) goto L43;
        throw null;
    L43:
        throw null;
    L45:
        throw new ClassCastException();
    L46:
        LinkedHashMap r85 = r83.f2293f;
        if (r85.containsKey(r22) == false) goto L58;
        r713.f2742d = !r713.f2742d;
        r85.put(r22, r713);
        Iterator r86 = r42.iterator();
        if (r86.hasNext() == false) goto L61;
        if (r86.next() != null) goto L57;
        if (r713.f2742d == false) goto L55;
        throw null;
    L55:
        throw null;
    L57:
        throw new ClassCastException();
    L58:
        MapboxLogger.logE("AnnotationManagerImpl", "Can't select annotation: " + r713 + ", the annotation isn't an active annotation.");
        goto L61
    L60:
        throw r.o(r13);
    L30:
        if (r12.isEmpty() == false) goto L32;
    L61:
        return r04;
    }
}
