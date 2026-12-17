package D4;

import com.mapbox.common.Cancelable;
import com.mapbox.maps.MapboxMap;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Cancelable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1598a;

    public /* synthetic */ c(int r12) {
        this.f1598a = r12;
    }

    @Override // com.mapbox.common.Cancelable
    public final void cancel() {
        switch(this.f1598a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        MapboxMap.d();
        return;
    L6:
        MapboxMap.k();
        return;
    L8:
        MapboxMap.l();
        return;
    L10:
        I5.j[] r02 = m.f1622D;
    }
}
