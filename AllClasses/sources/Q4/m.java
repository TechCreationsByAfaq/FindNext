package Q4;

import com.mapbox.common.Cancelable;
import com.mapbox.common.location.LocationObserver;
import java.util.List;
import p5.AbstractC1545k;

/* loaded from: classes.dex */
public final class m implements LocationObserver {

    /* renamed from: a, reason: collision with root package name */
    public boolean f5903a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Cancelable f5904b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N5.s f5905c;

    public m(Cancelable r12, N5.s r22) {
        this.f5904b = r12;
        this.f5905c = r22;
        if (r12 == null) goto L5;
        boolean r13 = true;
    L6:
        this.f5903a = r13;
        return;
    L5:
        r13 = false;
        goto L6
    }

    @Override // com.mapbox.common.location.LocationObserver
    public final void onLocationUpdateReceived(List r22) {
        kotlin.jvm.internal.l.g(r22, "locations");
        if (this.f5903a == false) goto L8;
        Cancelable r02 = this.f5904b;
        if (r02 == null) goto L7;
        r02.cancel();
    L7:
        this.f5903a = false;
    L8:
        K2.h.S(this.f5905c, AbstractC1545k.A0(r22));
    }
}
