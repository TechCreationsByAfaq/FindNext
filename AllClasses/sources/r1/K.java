package r1;

import E0.AbstractC0192i;
import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public final class K implements OnReceiveContentListener {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1659q f15269a;

    public K(InterfaceC1659q r12) {
        this.f15269a = r12;
    }

    public final ContentInfo onReceiveContent(View r32, ContentInfo r42) {
        C1649g r02 = new C1649g(new L3.c(r42));
        C1649g r33 = ((x1.q) this.f15269a).a(r32, r02);
        if (r33 != null) goto L6;
        return null;
    L6:
        if (r33 != r02) goto L8;
        return r42;
    L8:
        ContentInfo r34 = r33.f15313a.g();
        Objects.requireNonNull(r34);
        return AbstractC0192i.f(r34);
    }
}
