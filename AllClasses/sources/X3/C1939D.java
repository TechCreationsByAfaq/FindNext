package x3;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.google.protobuf.M;

/* renamed from: x3.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1939D implements C3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16864a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f16865b;

    public /* synthetic */ C1939D(E r12, int r22) {
        this.f16864a = r22;
        this.f16865b = r12;
    }

    @Override // C3.l
    public final void accept(Object r10) {
        E r22 = this.f16865b;
        int r6 = this.f16864a;
        Cursor r102 = (Cursor) r10;
        r22.getClass();
        switch(r6) {
            case 0: goto L27;
            case 1: goto L22;
            default: goto L4;
        };
    L4:
        String r02 = r102.getString(0);
        x r103 = new x(new Object[]{r02, Long.valueOf(r102.getLong(1))});
        SQLiteDatabase r23 = (SQLiteDatabase) r22.f16866a;
        Cursor r104 = r23.rawQueryWithFactory(r103, "SELECT batch_id FROM mutations WHERE uid = ? AND batch_id <= ?", null, null);
    L38:
        if (r104.moveToNext() == false) goto L13;
        int r12 = r104.getInt(0);     // Catch: Throwable -> L15
        SQLiteStatement r62 = r23.compileStatement("DELETE FROM mutations WHERE uid = ? AND batch_id = ?");     // Catch: Throwable -> L15
        r62.bindString(1, r02);     // Catch: Throwable -> L15
        r62.bindLong(2, r12);     // Catch: Throwable -> L15
        if (r62.executeUpdateDelete() == 0) goto L10;
        boolean r63 = true;
    L11:
        D5.b.B(r63, "Mutation batch (%s, %d) did not exist", new Object[]{r02, Integer.valueOf(r12)});     // Catch: Throwable -> L15
        r23.execSQL("DELETE FROM document_mutations WHERE uid = ? AND batch_id = ?", new Object[]{r02, Integer.valueOf(r12)});     // Catch: Throwable -> L15
        goto L38
    L10:
        r63 = false;
        goto L11
    L13:
        r104.close();
        return;
    L15:
        th = move-exception;
        if (r104 != null) goto L42;
    L21:
        throw th;
    L42:
        r104.close();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        th.addSuppressed(th);
        goto L21
    L22:
        int r64 = r102.getInt(0);
        ((SQLiteDatabase) r22.f16866a).execSQL("UPDATE targets SET canonical_id  = ? WHERE target_id = ?", new Object[]{((C2.f) r22.f16867b).m(A3.g.M(r102.getBlob(1))).f16874a.b(), Integer.valueOf(r64)});     // Catch: M -> L25
        return;
    L25:
        D5.b.r("Failed to decode Query data for target %s", new Object[]{Integer.valueOf(r64)});
        throw null;
    L27:
        int r65 = r102.getInt(0);
        A3.g r105 = A3.g.M(r102.getBlob(1));     // Catch: M -> L34
        com.google.protobuf.B r7 = (com.google.protobuf.B) r105.j(5);     // Catch: M -> L34
        if (r7.f10707a.equals(r105) == true) goto L32;
        r7.f();     // Catch: M -> L34
        com.google.protobuf.B.g(r7.f10708b, r105);     // Catch: M -> L34
    L32:
        A3.e r72 = (A3.e) r7;     // Catch: M -> L34
        r72.f();     // Catch: M -> L34
        A3.g.y((A3.g) r72.f10708b);     // Catch: M -> L34
        ((SQLiteDatabase) r22.f16866a).execSQL("UPDATE targets SET target_proto = ? WHERE target_id = ?", new Object[]{((A3.g) r72.b()).d(), Integer.valueOf(r65)});     // Catch: M -> L34
        return;
    L34:
        D5.b.r("Failed to decode Query data for target %s", new Object[]{Integer.valueOf(r65)});
        throw null;
    }
}
