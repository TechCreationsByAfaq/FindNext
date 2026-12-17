package Y4;

import C4.k;
import C4.l;
import D4.m;
import android.os.Handler;
import android.os.Looper;
import com.mapbox.maps.MapController;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class b implements l {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f7522a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArraySet f7523b;

    /* renamed from: c, reason: collision with root package name */
    public D4.a f7524c;

    /* renamed from: d, reason: collision with root package name */
    public final a f7525d;

    /* renamed from: e, reason: collision with root package name */
    public c f7526e;

    /* renamed from: f, reason: collision with root package name */
    public final Z4.a f7527f;

    public b() {
        this.f7522a = new Handler(Looper.getMainLooper());
        this.f7523b = new CopyOnWriteArraySet();
        this.f7525d = new a(this);
        this.f7526e = c.f7528a;
        this.f7527f = new Z4.a();
    }

    @Override // C4.l
    public final void e(k r6) {
        MapController r62 = r6.f999f;
        kotlin.jvm.internal.l.g(r62, "<this>");
        l r22 = r62.getPlugin("MAPBOX_CAMERA_PLUGIN_ID");
        kotlin.jvm.internal.l.d(r22);
        D4.a r23 = (D4.a) r22;
        this.f7524c = r23;
        a r32 = this.f7525d;
        kotlin.jvm.internal.l.g(r32, "listener");
        ((m) r23).f1635o.add(r32);
        kotlin.jvm.internal.l.g(r62, "<this>");
        l r24 = r62.getPlugin("MAPBOX_CAMERA_PLUGIN_ID");
        kotlin.jvm.internal.l.d(r24);
        D4.a r25 = (D4.a) r24;
        kotlin.jvm.internal.l.g(r62, "<this>");
        l r63 = r62.getPlugin("MAPBOX_CAMERA_PLUGIN_ID");
        kotlin.jvm.internal.l.d(r63);
        D4.a r64 = (D4.a) r63;
    }

    @Override // C4.l
    public final void g() {
        D4.a r02 = this.f7524c;
        if (r02 == null) goto L6;
        a r22 = this.f7525d;
        kotlin.jvm.internal.l.g(r22, "listener");
        ((m) r02).f1635o.remove(r22);
        return;
    L6:
        kotlin.jvm.internal.l.l("cameraPlugin");
        throw null;
    }

    @Override // C4.l
    public final void initialize() {
    }
}
