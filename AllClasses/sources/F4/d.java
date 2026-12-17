package F4;

import com.mapbox.maps.ClickInteraction;
import com.mapbox.maps.DragInteraction;
import com.mapbox.maps.LongClickInteraction;
import java.util.Map;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class d extends m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2283a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f2284b;

    public /* synthetic */ d(f r12, int r22) {
        this.f2283a = r22;
        this.f2284b = r12;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r9, Object r10) {
        switch(this.f2283a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        String r22 = (String) r9;
        Map r102 = (Map) r10;
        l.g(r22, "layerId");
        l.g(r102, "map");
        return LongClickInteraction.Companion.layer$default(LongClickInteraction.Companion, r22, null, null, new c(this.f2284b, r102, 2), 6, null);
    L6:
        String r12 = (String) r9;
        Map r103 = (Map) r10;
        l.g(r12, "layerId");
        l.g(r103, "map");
        DragInteraction.Companion r02 = DragInteraction.Companion;
        f r92 = this.f2284b;
        return DragInteraction.Companion.layer$default(r02, r12, null, new c(r92, r103, 1), new e(r92, 0), new e(r92, 1), 2, null);
    L8:
        String r13 = (String) r9;
        Map r104 = (Map) r10;
        l.g(r13, "layerId");
        l.g(r104, "map");
        return ClickInteraction.Companion.layer$default(ClickInteraction.Companion, r13, null, null, new c(this.f2284b, r104, 0), 6, null);
    }
}
