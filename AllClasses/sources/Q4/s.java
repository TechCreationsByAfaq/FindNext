package Q4;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxLocationComponentException;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxStyleManager;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final String f5932a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f5933b;

    /* renamed from: c, reason: collision with root package name */
    public MapboxStyleManager f5934c;

    public s(String r12) {
        this.f5932a = r12;
        this.f5933b = new HashMap();
    }

    public static Value b() {
        HashMap r02 = new HashMap();
        r02.put("delay", new Value(0));
        r02.put("duration", new Value(0));
        return new Value(r02);
    }

    public static Value c() {
        HashMap r02 = new HashMap();
        r02.put("delay", new Value(0));
        r02.put("duration", new Value(0));
        return new Value(r02);
    }

    public final void a(MapboxStyleManager r32, LayerPosition r42) {
        kotlin.jvm.internal.l.g(r32, "style");
        this.f5934c = r32;
        String r33 = r32.addPersistentStyleLayer(new Value(this.f5933b), r42).getError();
        if (r33 != null) goto L6;
        return;
    L6:
        throw new MapboxLocationComponentException("Add layer failed: ".concat(r33));
    }

    public final void d(String r42, Value r52) {
        this.f5933b.put(r42, r52);
        MapboxStyleManager r02 = this.f5934c;
        if (r02 == null) goto L8;
        String r03 = r02.setStyleLayerProperty(this.f5932a, r42, r52).getError();
        if (r03 == null) goto L9;
        MapboxLogger.logE("MapboxLocationLayerWrapper", "Set layer property \"" + r42 + "\" failed:\nError: " + r03 + "\nValue set: " + r52);
        return;
    L9:
        return;
    }
}
