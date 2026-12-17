package E4;

import D4.n;
import D4.o;
import D4.r;
import com.mapbox.maps.EdgeInsets;

/* loaded from: classes.dex */
public final class j extends d {

    /* renamed from: s, reason: collision with root package name */
    public final o f2221s;

    public j(n r22, B5.c r32) {
        EdgeInsets r02 = l.f2227a;
        super(k.f2222b, r22);
        this.f2221s = o.f1651b;
        if (r32 == null) goto L6;
        r32.invoke(this);
        return;
    }

    @Override // E4.d
    public final o o() {
        return this.f2221s;
    }

    public j(r r12, n r22, B5.c r32) {
        super(r12, r22);
        this.f2221s = o.f1651b;
        if (r32 == null) goto L6;
        r32.invoke(this);
        return;
    }
}
