package E0;

import com.mapbox.maps.threading.AnimationThreadController;

/* renamed from: E0.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0225z implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2155a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.a f2156b;

    public /* synthetic */ RunnableC0225z(B5.a r12, int r22) {
        this.f2155a = r22;
        this.f2156b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f2155a) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        this.f2156b.invoke();
        return;
    L6:
        AnimationThreadController.a(this.f2156b);
        return;
    L8:
        AnimationThreadController.b(this.f2156b);
        return;
    L10:
        this.f2156b.invoke();
    }
}
