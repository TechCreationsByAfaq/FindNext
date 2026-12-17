package M1;

import android.os.Bundle;
import android.os.Parcelable;
import c.AbstractActivityC0756l;
import e.InterfaceC0989b;

/* loaded from: classes.dex */
public final class n implements InterfaceC0989b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f3985a;

    public n(p r12) {
        this.f3985a = r12;
    }

    @Override // e.InterfaceC0989b
    public final void a(AbstractActivityC0756l r52) {
        p r53 = this.f3985a;
        L3.c r02 = r53.f3994y;
        o r12 = (o) r02.f3528b;
        r12.f3990z.b(r12, r12, null);
        Bundle r54 = ((V1.d) r53.f9600d.f3188d).c("android:support:fragments");
        if (r54 == null) goto L6;
        Parcelable r55 = r54.getParcelable("android:support:fragments");
        ((o) r02.f3528b).f3990z.J(r55);
        return;
    }
}
