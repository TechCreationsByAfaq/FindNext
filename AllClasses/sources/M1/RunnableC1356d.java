package m1;

import a2.C0620q1;
import android.location.Location;

/* renamed from: m1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1356d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13394a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0620q1 f13395b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Location f13396c;

    public /* synthetic */ RunnableC1356d(C0620q1 r12, Location r22, int r32) {
        this.f13394a = r32;
        this.f13395b = r12;
        this.f13396c = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f13394a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        this.f13395b.accept(this.f13396c);
        return;
    L6:
        this.f13395b.accept(this.f13396c);
    }
}
