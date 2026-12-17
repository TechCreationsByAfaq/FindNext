package C4;

import com.mapbox.maps.MapController;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements Style.OnStyleLoaded {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f992a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f993b;

    public /* synthetic */ j(Object r12, int r22) {
        this.f992a = r22;
        this.f993b = r12;
    }

    @Override // com.mapbox.maps.Style.OnStyleLoaded
    public final void onStyleLoaded(Style r32) {
        switch(this.f992a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        MapboxMap.c((MapboxMap) this.f993b, r32);
        return;
    L6:
        MapController.e((MapController) this.f993b, r32);
        return;
    L8:
        N4.n r02 = (N4.n) this.f993b;
        kotlin.jvm.internal.l.g(r32, "style");
        r02.invoke(r32);
    }
}
