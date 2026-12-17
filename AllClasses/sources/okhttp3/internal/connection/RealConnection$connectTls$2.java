package okhttp3.internal.connection;

import B5.a;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import okhttp3.Handshake;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
final class RealConnection$connectTls$2 extends m implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RealConnection f14486a;

    public RealConnection$connectTls$2(RealConnection r12) {
        this.f14486a = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        Handshake r02 = this.f14486a.f14471e;
        l.d(r02);
        List r03 = r02.a();
        ArrayList r12 = new ArrayList(AbstractC1547m.i0(r03));
        Iterator r04 = r03.iterator();
    L4:
        if (r04.hasNext() == false) goto L6;
        r12.add((X509Certificate) ((Certificate) r04.next()));
        goto L4
    L6:
        return r12;
    }
}
