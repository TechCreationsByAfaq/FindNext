package Q4;

import com.mapbox.geojson.Point;
import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f5917a;

    public /* synthetic */ o(r r12) {
        this.f5917a = r12;
    }

    public final void a(Point r32) {
        r r12 = this.f5917a;
        kotlin.jvm.internal.l.g(r12, "this$0");
        kotlin.jvm.internal.l.g(r32, "it");
        Iterator r02 = r12.f5925f.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((o) r02.next()).a(r32);
        goto L4
    }
}
