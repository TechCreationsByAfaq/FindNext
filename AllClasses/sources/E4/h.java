package E4;

import D4.n;
import D4.o;
import com.mapbox.maps.EdgeInsets;

/* loaded from: classes.dex */
public final class h extends d {

    /* renamed from: s, reason: collision with root package name */
    public final o f2220s;

    public h(n r22, B5.c r32) {
        EdgeInsets r02 = l.f2227a;
        super(k.f2222b, r22);
        if (r32 == null) goto L5;
        r32.invoke(this);
    L5:
        this.f2220s = o.f1653d;
    }

    @Override // E4.d
    public final o o() {
        return this.f2220s;
    }
}
