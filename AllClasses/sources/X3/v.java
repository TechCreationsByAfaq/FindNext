package x3;

import B.C0032a;
import android.database.sqlite.SQLiteTransactionListener;

/* loaded from: classes.dex */
public final class v implements SQLiteTransactionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f16963a;

    public v(y r12) {
        this.f16963a = r12;
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public final void onBegin() {
        t r02 = this.f16963a.f16972e;
        if (r02.f16956c != (-1)) goto L5;
        boolean r12 = true;
    L6:
        D5.b.B(r12, "Starting a transaction without committing the previous one", new Object[0]);
        C0032a r13 = r02.f16955b;
        long r22 = r13.f325a + 1;
        r13.f325a = r22;
        r02.f16956c = r22;
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public final void onCommit() {
        t r02 = this.f16963a.f16972e;
        if (r02.f16956c == (-1)) goto L5;
        boolean r12 = true;
    L6:
        D5.b.B(r12, "Committing a transaction without having started one", new Object[0]);
        r02.f16956c = -1;
        return;
    L5:
        r12 = false;
        goto L6
    }

    @Override // android.database.sqlite.SQLiteTransactionListener
    public final void onRollback() {
    }
}
