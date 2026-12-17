package okhttp3;

import B5.a;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.m;
import okhttp3.internal.tls.CertificateChainCleaner;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
final class CertificatePinner$check$1 extends m implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CertificatePinner f14168a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f14169b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14170c;

    public CertificatePinner$check$1(CertificatePinner r12, List r22, String r32) {
        this.f14168a = r12;
        this.f14169b = r22;
        this.f14170c = r32;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        CertificateChainCleaner r02 = this.f14168a.f14166b;
        List r12 = this.f14169b;
        if (r02 != null) goto L5;
        List r03 = null;
    L6:
        if (r03 == null) goto L9;
        r12 = r03;
    L9:
        ArrayList r04 = new ArrayList(AbstractC1547m.i0(r12));
        Iterator r13 = r12.iterator();
    L11:
        if (r13.hasNext() == false) goto L13;
        r04.add((X509Certificate) ((Certificate) r13.next()));
        goto L11
    L13:
        return r04;
    L5:
        r03 = r02.a(this.f14170c, r12);
        goto L6
    }
}
