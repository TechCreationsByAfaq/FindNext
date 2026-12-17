package x3;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;

/* loaded from: classes.dex */
public final /* synthetic */ class x implements SQLiteDatabase.CursorFactory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object[] f16966a;

    public /* synthetic */ x(Object[] r12) {
        this.f16966a = r12;
    }

    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
    public final Cursor newCursor(SQLiteDatabase r12, SQLiteCursorDriver r22, String r32, SQLiteQuery r42) {
        y.a(r42, this.f16966a);
        return new SQLiteCursor(r22, r32, r42);
    }
}
