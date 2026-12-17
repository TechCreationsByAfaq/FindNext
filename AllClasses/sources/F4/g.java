package F4;

import C4.k;
import C4.l;
import C4.n;
import C4.o;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class g implements l, n, o {

    /* renamed from: a, reason: collision with root package name */
    public k f2305a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f2306b;

    /* renamed from: c, reason: collision with root package name */
    public int f2307c;

    /* renamed from: d, reason: collision with root package name */
    public int f2308d;

    public g() {
        this.f2306b = new ArrayList();
    }

    @Override // C4.l
    public final void e(k r12) {
        this.f2305a = r12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // C4.l
    public final void g() {
        ArrayList r02 = this.f2306b;
        Iterator r12 = r02.iterator();
    L4:
        if (r12.hasNext() == false) goto L26;
        a r22 = (a) ((WeakReference) r12.next()).get();
        if (r22 == null) goto L4;
        f r23 = (f) r22;
        MapboxMap r32 = r23.f2288a.f1000h;
        Iterator r42 = r23.f2295i.iterator();
    L9:
        if (r42.hasNext() == false) goto L13;
        String r52 = (String) r42.next();
        if (r32.styleLayerExists(r52) == false) goto L9;
        r32.removeStyleLayer(r52);
        goto L9
    L13:
        Iterator r43 = r23.j.iterator();
    L15:
        if (r43.hasNext() == false) goto L19;
        String r53 = (String) r43.next();
        if (r32.styleSourceExists(r53) == false) goto L15;
        r32.removeStyleSource(r53);
        goto L15
    L19:
        LinkedHashSet r33 = r23.f2294h;
        Iterator r44 = r33.iterator();
    L21:
        if (r44.hasNext() == false) goto L23;
        ((Cancelable) r44.next()).cancel();
        goto L21
    L23:
        r33.clear();
        r23.f2292e.clear();
        r23.f2293f.clear();
        r23.f2301p.clear();
        r23.f2302q.clear();
        r23.f2303r.clear();
        r23.f2304s.clear();
        if ((r23 instanceof h) == false) goto L4;
        h r24 = (h) r23;
        r24.b().clear();
        r24.a().clear();
        goto L4
    L26:
        r02.clear();
    }

    @Override // C4.n
    public final void onSizeChanged(int r12, int r22) {
        this.f2307c = r12;
        this.f2308d = r22;
        Iterator r13 = this.f2306b.iterator();
    L4:
        if (r13.hasNext() == false) goto L6;
        a r23 = (a) ((WeakReference) r13.next()).get();
        goto L4
    }

    @Override // C4.l
    public final void initialize() {
    }

    @Override // C4.o
    public final void a(Style r12) {
    }
}
