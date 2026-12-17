package okhttp3.internal.connection;

import B5.a;
import java.util.List;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.internal.tls.CertificateChainCleaner;

/* loaded from: classes.dex */
final class RealConnection$connectTls$1 extends m implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CertificatePinner f14483a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Handshake f14484b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Address f14485c;

    public RealConnection$connectTls$1(CertificatePinner r12, Handshake r22, Address r32) {
        this.f14483a = r12;
        this.f14484b = r22;
        this.f14485c = r32;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        CertificateChainCleaner r02 = this.f14483a.f14166b;
        l.d(r02);
        List r12 = this.f14484b.a();
        return r02.a(this.f14485c.f14146h.f14239d, r12);
    }
}
