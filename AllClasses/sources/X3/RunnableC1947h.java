package x3;

import B3.C0092q;
import S.N;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import l0.C1278f;
import u.q0;

/* renamed from: x3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1947h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16912a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16913b;

    public /* synthetic */ RunnableC1947h(Object r12, int r22) {
        this.f16912a = r22;
        this.f16913b = r12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object r02 = this.f16913b;
        int r12 = 0;
        int r22 = 1;
        switch(this.f16912a) {
            case 0: goto L29;
            default: goto L4;
        };
    L4:
        Boolean[] r32 = {Boolean.FALSE};
        y r03 = (y) ((q0) r02).f15815a;
        r03.g("SELECT migration_name FROM data_migrations").n(new q(r32, r22));
        if (r32[0].booleanValue() == false) goto L38;
        HashSet r33 = new HashSet();
        Cursor r42 = r03.g("SELECT DISTINCT uid FROM mutation_queues").O();
    L31:
        if (r42.moveToNext() == false) goto L12;
        r33.add(r42.getString(0));     // Catch: Throwable -> L22
        goto L31
    L12:
        r42.close();
        Iterator r34 = r33.iterator();
    L14:
        if (r34.hasNext() == false) goto L20;
        u3.e r52 = new u3.e((String) r34.next());
        v3.C r43 = r03.e(r52, r03.d(r52));
        HashSet r6 = new HashSet();
        Iterator r7 = ((ArrayList) r43.b()).iterator();
    L17:
        if (r7.hasNext() == false) goto L19;
        r6.addAll(((z3.i) r7.next()).b());
        goto L17
    L19:
        C1278f r72 = r03.c(r52);
        r r53 = r03.d(r52);
        C0092q r9 = r03.f16971d;
        new C1278f(r9, r43, r72, r53).F(r9.B(r6));
        goto L14
    L20:
        r03.b("DELETE FROM data_migrations WHERE migration_name = ?", new Object[]{"BUILD_OVERLAYS"});
        return;
    L22:
        th = move-exception;
        if (r42 != null) goto L33;
    L28:
        throw th;
    L33:
        r42.close();     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        th.addSuppressed(th);
        goto L28
    L38:
        return;
    L29:
        N r04 = (N) r02;
        C1944e r35 = (C1944e) r04.f6373d;
        i r36 = (i) r35.f16896a.h("Collect garbage", new B3.D(11, r35, (k) r04.f6374e));
        r04.f6371b = true;
        long r23 = k.f16918d;
        ((C3.g) r04.f6372c).a(C3.f.f921l, r23, new RunnableC1947h(r04, r12));
    }
}
