package x3;

import B.C0032a;
import c5.p0;
import v.U;
import y3.C1969h;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final y f16954a;

    /* renamed from: b, reason: collision with root package name */
    public C0032a f16955b;

    /* renamed from: c, reason: collision with root package name */
    public long f16956c;

    /* renamed from: d, reason: collision with root package name */
    public final k f16957d;

    /* renamed from: e, reason: collision with root package name */
    public p0 f16958e;

    public t(y r32, W3.a r42) {
        this.f16956c = -1;
        this.f16954a = r32;
        this.f16957d = new k(this, r42);
    }

    public final long a() {
        if (this.f16956c == (-1)) goto L5;
        boolean r02 = true;
    L6:
        D5.b.B(r02, "Attempting to get a sequence number outside of a transaction", new Object[0]);
        return this.f16956c;
    L5:
        r02 = false;
        goto L6
    }

    public final void b(C1969h r12) {
        c(r12);
    }

    public final void c(C1969h r42) {
        this.f16954a.b("INSERT OR REPLACE INTO target_documents (target_id, path, sequence_number) VALUES (0, ?, ?)", new Object[]{U.e(r42.f17072a), Long.valueOf(a())});
    }
}
