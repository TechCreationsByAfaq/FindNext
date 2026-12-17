package D4;

import com.mapbox.geojson.Point;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ScreenCoordinate;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class j extends E5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1613a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f1614b;

    public /* synthetic */ j(m r12, int r22) {
        this.f1613a = r22;
        this.f1614b = r12;
        super(null);
    }

    @Override // E5.a
    public final void afterChange(I5.j r32, Object r42, Object r52) {
        switch(this.f1613a) {
            case 0: goto L48;
            case 1: goto L39;
            case 2: goto L30;
            case 3: goto L22;
            case 4: goto L13;
            default: goto L4;
        };
    L4:
        Double r53 = (Double) r52;
        Double r43 = (Double) r42;
        if (r53 == null) goto L12;
        double r02 = r53.doubleValue();
        if (kotlin.jvm.internal.l.a(r43, r02) == true) goto L62;
        Iterator r33 = this.f1614b.f1634n.iterator();
    L10:
        if (r33.hasNext() == false) goto L63;
        ((N4.d) r33.next()).a(Double.valueOf(r02));
        goto L10
    L63:
        return;
    L62:
        return;
    L12:
        return;
    L13:
        Double r54 = (Double) r52;
        Double r44 = (Double) r42;
        if (r54 == null) goto L21;
        double r03 = r54.doubleValue();
        if (kotlin.jvm.internal.l.a(r44, r03) == true) goto L64;
        Iterator r34 = this.f1614b.f1633m.iterator();
    L19:
        if (r34.hasNext() == false) goto L65;
        ((N4.d) r34.next()).a(Double.valueOf(r03));
        goto L19
    L65:
        return;
    L64:
        return;
    L21:
        return;
    L22:
        ScreenCoordinate r45 = (ScreenCoordinate) r42;
        if (kotlin.jvm.internal.l.c(r45, (ScreenCoordinate) r52) == true) goto L29;
        Iterator r35 = this.f1614b.f1632l.iterator();
        if (r35.hasNext() == true) goto L28;
        return;
    L28:
        throw S0.r.o(r35);
    L29:
        return;
    L30:
        EdgeInsets r55 = (EdgeInsets) r52;
        EdgeInsets r46 = (EdgeInsets) r42;
        if (r55 != null) goto L33;
        return;
    L33:
        if (kotlin.jvm.internal.l.c(r46, r55) == true) goto L67;
        Iterator r36 = this.f1614b.f1631f.iterator();
    L36:
        if (r36.hasNext() == false) goto L68;
        ((N4.d) r36.next()).a(r55);
        goto L36
    L68:
        return;
    L67:
        return;
    L39:
        Double r56 = (Double) r52;
        Double r47 = (Double) r42;
        if (r56 == null) goto L47;
        double r04 = r56.doubleValue();
        if (kotlin.jvm.internal.l.a(r47, r04) == true) goto L69;
        Iterator r37 = this.f1614b.f1630e.iterator();
    L45:
        if (r37.hasNext() == false) goto L70;
        ((N4.d) r37.next()).a(Double.valueOf(r04));
        goto L45
    L70:
        return;
    L69:
        return;
    L47:
        return;
    L48:
        Point r57 = (Point) r52;
        Point r48 = (Point) r42;
        if (r57 != null) goto L51;
        return;
    L51:
        if (kotlin.jvm.internal.l.c(r48, r57) == true) goto L71;
        Iterator r38 = this.f1614b.f1629d.iterator();
    L54:
        if (r38.hasNext() == false) goto L72;
        ((N4.d) r38.next()).a(r57);
        goto L54
    L72:
        return;
    }
}
