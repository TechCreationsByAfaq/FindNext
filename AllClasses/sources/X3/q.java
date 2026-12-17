package x3;

import android.database.Cursor;
import c3.C0803o;
import java.util.HashMap;
import v.U;
import y3.C1963b;
import y3.C1964c;
import y3.C1969h;
import y3.C1975n;

/* loaded from: classes.dex */
public final /* synthetic */ class q implements C3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16939a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16940b;

    public /* synthetic */ q(Object r12, int r22) {
        this.f16939a = r22;
        this.f16940b = r12;
    }

    @Override // C3.l
    public final void accept(Object r12) {
        Object r42 = this.f16940b;
        switch(this.f16939a) {
            case 0: goto L16;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        Cursor r122 = (Cursor) r12;
        F r43 = (F) r42;
        r43.getClass();
        r43.f16870c = r122.getInt(0);
        r43.f16871d = r122.getInt(1);
        r43.f16872e = new C1975n(new C0803o(r122.getInt(3), r122.getLong(2)));
        r43.f16873f = r122.getLong(4);
        return;
    L6:
        Boolean[] r44 = (Boolean[]) r42;
    L11:
        e = move-exception;
        D5.b.r("SQLitePersistence.DataMigration failed to parse: %s", new Object[]{e});
        throw null;
    L8:
        if ("BUILD_OVERLAYS".equals(((Cursor) r12).getString(0)) == false) goto L13;
        r44[0] = Boolean.TRUE;     // Catch: IllegalArgumentException -> L11
        return;
    L13:
        return;
    L16:
        Cursor r123 = (Cursor) r12;
        ((HashMap) r42).put(Integer.valueOf(r123.getInt(0)), new C1964c(r123.getLong(1), new C1963b(new C1975n(new C0803o(r123.getInt(3), r123.getLong(2))), new C1969h(U.d(r123.getString(4))), r123.getInt(5))));
    }
}
