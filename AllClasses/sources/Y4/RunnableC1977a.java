package y4;

import android.os.Handler;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.maps.GeoJSONSourceData;
import com.mapbox.maps.MapLoadingError;
import com.mapbox.maps.MapLoadingErrorType;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxStyleManager;
import java.util.Date;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* renamed from: y4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1977a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17104a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MapboxStyleManager f17105b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17106c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f17107d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17108e;

    public /* synthetic */ RunnableC1977a(MapboxStyleManager r22, String r32, d r42, Date r52) {
        this.f17104a = 1;
        this.f17105b = r22;
        this.f17106c = r32;
        this.f17107d = r42;
        this.f17108e = r52;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f17104a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        MapboxStyleManager r02 = this.f17105b;
        l.g(r02, "$style");
        String r42 = this.f17106c;
        d r12 = this.f17107d;
        l.g(r12, "this$0");
        r02.getMapLoadingErrorDelegate().sendMapLoadingError(new MapLoadingError(MapLoadingErrorType.SOURCE, r42, r12.f16985a, null, (Date) this.f17108e));
        return;
    L6:
        MapboxStyleManager r03 = this.f17105b;
        l.g(r03, "$style");
        d r13 = this.f17107d;
        l.g(r13, "this$0");
        String r22 = this.f17106c;
        l.g(r22, "$dataId");
        String r43 = null;
        Expected<String, None> r32 = r03.setStyleGeoJSONSourceData(r13.f16985a, r22, (GeoJSONSourceData) this.f17108e);     // Catch: Throwable -> L9
        Throwable r52 = null;
    L11:
        if (r32 != null) goto L13;
    L15:
        if (r52 == null) goto L28;
    L16:
        JSONObject r6 = new JSONObject();
        r6.put("dataId", r22);
        StringBuilder r23 = new StringBuilder("setStyleGeoJSONSourceData error: ");
        if (r32 == null) goto L22;
        String r33 = r32.getError();
        if (r33 == null) goto L22;
        r43 = r33;
    L24:
        r23.append(r43);
        r6.put("message", r23.toString());
        String r24 = r6.toString();
        l.f(r24, "JSONObject().apply {\n   …\")\n          }.toString()");
        Date r34 = new Date();
        MapboxLogger.logE("GeoJsonSource", r24);
        ((Handler) r13.f17119h.getValue()).post(new RunnableC1977a(r03, r24, r13, r34));
        return;
    L22:
        if (r52 == null) goto L24;
        r43 = r52.getMessage();
        goto L24
    L28:
        return;
    L13:
        if (r32.isError() != true) goto L15;
    L9:
        th = move-exception;
        r52 = th;
        r32 = null;
        goto L11
    }

    public /* synthetic */ RunnableC1977a(MapboxStyleManager r22, d r32, String r42, GeoJSONSourceData r52) {
        this.f17104a = 0;
        this.f17105b = r22;
        this.f17107d = r32;
        this.f17106c = r42;
        this.f17108e = r52;
    }
}
