package S0;

import android.view.Choreographer;
import com.mapbox.maps.renderer.MapboxRenderThread;

/* loaded from: classes.dex */
public final /* synthetic */ class H implements Choreographer.FrameCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6650a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6651b;

    public /* synthetic */ H(Object r12, int r22) {
        this.f6650a = r22;
        this.f6651b = r12;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r22) {
        switch(this.f6650a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        MapboxRenderThread.i((MapboxRenderThread) this.f6651b, r22);
        return;
    L6:
        ((Runnable) this.f6651b).run();
    }
}
