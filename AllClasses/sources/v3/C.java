package v3;

import B3.RunnableC0079d;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.C0909j;
import com.google.protobuf.M;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l0.C1278f;
import t3.C1727o;
import t3.EnumC1726n;
import v.U;
import y3.C1969h;

/* loaded from: classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public int f16154a;

    /* renamed from: b, reason: collision with root package name */
    public Object f16155b;

    /* renamed from: c, reason: collision with root package name */
    public Object f16156c;

    /* renamed from: d, reason: collision with root package name */
    public Object f16157d;

    /* renamed from: e, reason: collision with root package name */
    public Object f16158e;

    /* renamed from: f, reason: collision with root package name */
    public Object f16159f;

    public C(x3.y r22, String r32, List r42, ArrayList r52, String r6) {
        this.f16154a = 0;
        this.f16155b = r22;
        this.f16156c = r32;
        this.f16158e = r42;
        this.f16157d = r6;
        this.f16159f = r52.iterator();
    }

    public z3.i a(byte[] r12, int r13) {
        int r22 = r12.length;     // Catch: M -> L8
        C2.f r42 = (C2.f) this.f16156c;
        if (r22 < 1000000) goto L7;
        ArrayList r23 = new ArrayList();     // Catch: M -> L8
        r23.add(AbstractC0911k.k(r12, 0, r12.length));     // Catch: M -> L8
        boolean r122 = true;
    L11:
        if (r122 == false) goto L27;
        int r52 = (r23.size() * 1000000) + 1;     // Catch: M -> L8
        C1278f r6 = ((x3.y) this.f16155b).g("SELECT SUBSTR(mutations, ?, ?) FROM mutations WHERE uid = ? AND batch_id = ?");     // Catch: M -> L8
        r6.i(new Object[]{Integer.valueOf(r52), 1000000, (String) this.f16158e, Integer.valueOf(r13)});     // Catch: M -> L8
        Cursor r53 = r6.O();     // Catch: M -> L8
        if (r53.moveToFirst() == false) goto L18;
        byte[] r62 = r53.getBlob(0);     // Catch: Throwable -> L20
        C0909j r7 = AbstractC0911k.f10824b;     // Catch: Throwable -> L20
        r23.add(AbstractC0911k.k(r62, 0, r62.length));     // Catch: Throwable -> L20
        if (r62.length >= 1000000) goto L18;
        r122 = false;
    L18:
        r53.close();     // Catch: M -> L8
        goto L11
    L20:
        th = move-exception;
        if (r53 != null) goto L38;
    L26:
        throw th;     // Catch: M -> L8
    L38:
        r53.close();     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        th.addSuppressed(th);     // Catch: M -> L8
        goto L26
    L27:
        int r123 = r23.size();     // Catch: M -> L8
        if (r123 != 0) goto L30;
        AbstractC0911k r124 = AbstractC0911k.f10824b;     // Catch: M -> L8
    L32:
        return r42.l(A3.k.G(r124));
    L30:
        r124 = AbstractC0911k.c(r23.iterator(), r123);     // Catch: M -> L8
        goto L32
    L7:
        return r42.l(A3.k.H(r12));
    L8:
        e = move-exception;
        D5.b.r("MutationBatch failed to parse: %s", new Object[]{e});
        throw null;
    }

    public List b() {
        ArrayList r02 = new ArrayList();
        C1278f r12 = ((x3.y) this.f16155b).g("SELECT batch_id, SUBSTR(mutations, 1, ?) FROM mutations WHERE uid = ? ORDER BY batch_id ASC");
        r12.i(new Object[]{1000000, (String) this.f16158e});
        Cursor r13 = r12.O();
    L16:
        if (r13.moveToNext() == false) goto L7;
        r02.add(a(r13.getBlob(1), r13.getInt(0)));     // Catch: Throwable -> L9
        goto L16
    L7:
        r13.close();
        return r02;
    L9:
        th = move-exception;
        if (r13 != null) goto L18;
    L15:
        throw th;
    L18:
        r13.close();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        th.addSuppressed(th);
        goto L15
    }

    public void c(Task r32) {
        if (this.f16154a <= 0) goto L15;
        Exception r02 = r32.getException();
        if ((r02 instanceof C1727o) == false) goto L15;
        EnumC1726n r03 = ((C1727o) r02).f15570a;
        if (r03 != EnumC1726n.f15563n) goto L9;
    L14:
        this.f16154a--;
        ((C3.q) this.f16158e).a(new RunnableC0079d(this, 28));
        return;
    L9:
        if (r03 == EnumC1726n.f15560f) goto L14;
        if (r03 == EnumC1726n.f15562m) goto L14;
        if (B3.r.a(r03) == false) goto L14;
    L15:
        ((TaskCompletionSource) this.f16159f).setException(r32.getException());
    }

    public void d() {
        x3.y r22 = (x3.y) this.f16155b;
        C1278f r32 = r22.g("SELECT batch_id FROM mutations WHERE uid = ? LIMIT 1");
        String r42 = (String) this.f16158e;
        r32.i(new Object[]{r42});
        Cursor r33 = r32.O();
        boolean r52 = r33.moveToFirst();     // Catch: Throwable -> L21
        r33.close();
        if (r52 == false) goto L7;
        return;
    L7:
        ArrayList r34 = new ArrayList();
        C1278f r23 = r22.g("SELECT path FROM document_mutations WHERE uid = ?");
        r23.i(new Object[]{r42});
        Cursor r24 = r23.O();
    L34:
        if (r24.moveToNext() == false) goto L12;
        r34.add(U.d(r24.getString(0)));     // Catch: Throwable -> L14
        goto L34
    L12:
        r24.close();
        D5.b.B(r34.isEmpty(), "Document leak -- detected dangling mutation references when queue is empty. Dangling keys: %s", new Object[]{r34});
        return;
    L14:
        th = move-exception;
        if (r24 != null) goto L30;
    L20:
        throw th;
    L30:
        r24.close();     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        th.addSuppressed(th);
    L21:
        th = move-exception;
        if (r33 != null) goto L28;
    L27:
        throw th;
    L28:
        r33.close();     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        th.addSuppressed(th);
        goto L27
    }

    public C1278f e() {
        this.f16154a++;
        List r12 = (List) this.f16158e;
        ArrayList r02 = new ArrayList(r12);
        int r22 = 0;
    L3:
        Iterator r32 = (Iterator) this.f16159f;
        if (r32.hasNext() == false) goto L8;
        if (r22 >= (900 - r12.size())) goto L8;
        r02.add(r32.next());
        r22 = r22 + 1;
    L8:
        Object[] r03 = r02.toArray();
        C1278f r13 = ((x3.y) this.f16155b).g(((String) this.f16156c) + C3.v.g("?", r03.length, ", ") + ((String) this.f16157d));
        r13.i(r03);
        return r13;
    }

    public void f(z3.i r12) {
        x3.y r32 = (x3.y) this.f16155b;
        SQLiteStatement r42 = r32.g.compileStatement("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");
        SQLiteStatement r52 = r32.g.compileStatement("DELETE FROM document_mutations WHERE uid = ? AND path = ? AND batch_id = ?");
        int r6 = r12.f17146a;
        Integer r7 = Integer.valueOf(r6);
        String r8 = (String) this.f16158e;
        r42.clearBindings();
        x3.y.a(r42, new Object[]{r8, r7});
        if (r42.executeUpdateDelete() == 0) goto L5;
        boolean r43 = true;
    L6:
        D5.b.B(r43, "Mutation batch (%s, %d) did not exist", new Object[]{r8, Integer.valueOf(r12.f17146a)});
        Iterator r122 = r12.f17149d.iterator();
    L8:
        if (r122.hasNext() == false) goto L10;
        C1969h r44 = ((z3.h) r122.next()).f17143a;
        Object[] r10 = {r8, U.e(r44.f17072a), Integer.valueOf(r6)};
        r52.clearBindings();
        x3.y.a(r52, r10);
        r52.executeUpdateDelete();
        r32.f16972e.c(r44);
        goto L8
    L10:
        return;
    L5:
        r43 = false;
        goto L6
    }

    public void g() {
        ((x3.y) this.f16155b).b("INSERT OR REPLACE INTO mutation_queues (uid, last_acknowledged_batch_id, last_stream_token) VALUES (?, ?, ?)", new Object[]{(String) this.f16158e, -1, ((AbstractC0911k) this.f16159f).u()});
    }
}
