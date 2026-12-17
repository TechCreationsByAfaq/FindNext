package x3;

import T3.i0;
import T3.j0;
import T3.l0;
import android.database.Cursor;
import c3.C0803o;
import com.google.protobuf.A0;
import com.google.protobuf.AbstractC0911k;
import l0.C1278f;
import v3.C1824A;
import y3.C1975n;

/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public final y f16868a;

    /* renamed from: b, reason: collision with root package name */
    public final C2.f f16869b;

    /* renamed from: c, reason: collision with root package name */
    public int f16870c;

    /* renamed from: d, reason: collision with root package name */
    public long f16871d;

    /* renamed from: e, reason: collision with root package name */
    public C1975n f16872e;

    /* renamed from: f, reason: collision with root package name */
    public long f16873f;

    public F(y r22, C2.f r32) {
        this.f16872e = C1975n.f17088b;
        this.f16868a = r22;
        this.f16869b = r32;
    }

    public final H a(byte[] r42) {
        return this.f16869b.m(A3.g.M(r42));
    L4:
        e = move-exception;
        D5.b.r("TargetData failed to parse: %s", new Object[]{e});
        throw null;
    }

    public final C1975n b() {
        return this.f16872e;
    }

    public final H c(C1824A r6) {
        String r12 = r6.b();
        C1278f r22 = this.f16868a.g("SELECT target_proto FROM targets WHERE canonical_id = ?");
        r22.i(new Object[]{r12});
        Cursor r13 = r22.O();
        H r23 = null;
    L17:
        if (r13.moveToNext() == false) goto L8;
        H r32 = a(r13.getBlob(0));     // Catch: Throwable -> L10
        if (r6.equals(r32.f16874a) == false) goto L17;
        r23 = r32;
        goto L17
    L8:
        r13.close();
        return r23;
    L10:
        th = move-exception;
        if (r13 != null) goto L19;
    L16:
        throw th;
    L19:
        r13.close();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        th.addSuppressed(th);
        goto L16
    }

    public final void d(H r15) {
        C1824A r32 = r15.f16874a;
        String r42 = r32.b();
        C1975n r52 = r15.f16878e;
        C0803o r6 = r52.f17089a;
        C2.f r7 = this.f16869b;
        r7.getClass();
        n r8 = n.f16924a;
        n r9 = r15.f16877d;
        D5.b.B(r8.equals(r9), "Only queries with purpose %s may be stored, got %s", new Object[]{r8, r9});
        A3.e r82 = A3.g.L();
        r82.f();
        A3.g r92 = (A3.g) r82.f10708b;
        int r10 = r15.f16875b;
        A3.g.z(r92, r10);
        r82.f();
        A3.g r93 = (A3.g) r82.f10708b;
        long r11 = r15.f16876c;
        A3.g.C(r93, r11);
        B3.H r72 = (B3.H) r7.f898b;
        A0 r94 = B3.H.m(r15.f16879f.f17089a);
        r82.f();
        A3.g.x((A3.g) r82.f10708b, r94);
        A0 r53 = B3.H.m(r52.f17089a);
        r82.f();
        A3.g.A((A3.g) r82.f10708b, r53);
        r82.f();
        A3.g r54 = (A3.g) r82.f10708b;
        AbstractC0911k r152 = r15.g;
        A3.g.B(r54, r152);
        if (r32.f() == false) goto L5;
        i0 r55 = j0.z();
        String r33 = B3.H.l(r72.f543b, r32.f16144d);
        r55.f();
        j0.v((j0) r55.f10708b, r33);
        j0 r34 = (j0) r55.b();
        r82.f();
        A3.g.w((A3.g) r82.f10708b, r34);
    L6:
        A3.g r35 = (A3.g) r82.b();
        this.f16868a.b("INSERT OR REPLACE INTO targets (target_id, canonical_id, snapshot_version_seconds, snapshot_version_nanos, resume_token, last_listen_sequence_number, target_proto) VALUES (?, ?, ?, ?, ?, ?, ?)", new Object[]{Integer.valueOf(r10), r42, Long.valueOf(r6.f9858a), Integer.valueOf(r6.f9859b), r152.u(), Long.valueOf(r11), r35.d()});
        return;
    L5:
        l0 r36 = r72.k(r32);
        r82.f();
        A3.g.v((A3.g) r82.f10708b, r36);
        goto L6
    }

    public final void e(H r8) {
        d(r8);
        int r02 = this.f16870c;
        int r12 = r8.f16875b;
        boolean r22 = true;
        if (r12 <= r02) goto L5;
        this.f16870c = r12;
        boolean r03 = true;
    L6:
        long r32 = this.f16871d;
        long r52 = r8.f16876c;
        if (r52 <= r32) goto L9;
        this.f16871d = r52;
    L10:
        if (r22 == false) goto L13;
        f();
        return;
    L13:
        return;
    L9:
        r22 = r03;
        goto L10
    L5:
        r03 = false;
        goto L6
    }

    public final void f() {
        this.f16868a.b("UPDATE target_globals SET highest_target_id = ?, highest_listen_sequence_number = ?, last_remote_snapshot_version_seconds = ?, last_remote_snapshot_version_nanos = ?, target_count = ?", new Object[]{Integer.valueOf(this.f16870c), Long.valueOf(this.f16871d), Long.valueOf(this.f16872e.f17089a.f9858a), Integer.valueOf(this.f16872e.f17089a.f9859b), Long.valueOf(this.f16873f)});
    }
}
