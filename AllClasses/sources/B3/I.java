package B3;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.HashMap;
import y3.C1962a;
import y3.C1964c;
import y3.C1974m;

/* loaded from: classes.dex */
public final /* synthetic */ class I implements C3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f545a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f546b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f547c;

    public /* synthetic */ I(int r12, Object r22, Object r32) {
        this.f545a = r12;
        this.f546b = r22;
        this.f547c = r32;
    }

    @Override // C3.l
    public final void accept(Object r8) {
        switch(this.f545a) {
            case 0: goto L19;
            case 1: goto L8;
            default: goto L4;
        };
    L4:
        C1974m r82 = (C1974m) r8;
        if (((x3.l) this.f546b).a(r82) == false) goto L23;
        String r02 = r82.f();
        C1974m r83 = (C1974m) r82.j();
        SQLiteStatement r12 = (SQLiteStatement) this.f547c;
        r12.clearBindings();
        r12.bindString(1, r02);
        r12.bindString(2, v.U.e(r83));
        r12.execute();
        return;
    L23:
        return;
    L8:
        HashMap r03 = (HashMap) this.f547c;
        Cursor r84 = (Cursor) r8;
        x3.r r13 = (x3.r) this.f546b;
        r13.getClass();
        int r32 = r84.getInt(0);     // Catch: com.google.protobuf.M -> L12
        String r42 = r84.getString(1);     // Catch: com.google.protobuf.M -> L12
        C2.f r52 = r13.f16943b;     // Catch: com.google.protobuf.M -> L12
        S3.d r85 = S3.d.w(r84.getBlob(2));     // Catch: com.google.protobuf.M -> L12
        r52.getClass();     // Catch: com.google.protobuf.M -> L12
        ArrayList r86 = C2.f.j(r85);     // Catch: com.google.protobuf.M -> L12
        if (r03.containsKey(Integer.valueOf(r32)) == false) goto L14;
        C1964c r04 = (C1964c) r03.get(Integer.valueOf(r32));     // Catch: com.google.protobuf.M -> L12
    L15:
        r13.g(new C1962a(r32, r42, r86, r04));     // Catch: com.google.protobuf.M -> L12
        return;
    L14:
        r04 = C1962a.f17052e;     // Catch: com.google.protobuf.M -> L12
    L12:
        e = move-exception;
        D5.b.r("Failed to decode index: " + e, new Object[0]);
        throw null;
    L19:
        L r05 = (L) this.f546b;
        r05.getClass();
        ((C3.g) this.f547c).b(new RunnableC0081f(2, r05, (EnumC0090o) r8));
    }
}
