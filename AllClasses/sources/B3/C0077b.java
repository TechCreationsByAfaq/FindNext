package B3;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import b2.C0729b;
import b2.EnumC0731d;
import e2.C1011b;
import k2.C1262h;
import k2.InterfaceC1260f;
import n2.AbstractC1396a;
import x.EnumC1865P;

/* renamed from: B3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0077b implements InterfaceC1260f {

    /* renamed from: a, reason: collision with root package name */
    public long f600a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f601b;

    public C0077b(long r12, C1011b r32) {
        this.f600a = r12;
        this.f601b = r32;
    }

    public void a(Runnable r6) {
        AbstractC0082g r02 = (AbstractC0082g) this.f601b;
        r02.f623f.d();
        if (r02.f625i != this.f600a) goto L5;
        r6.run();
        return;
    L5:
        I2.b.z(1, r02.getClass().getSimpleName(), "stream callback skipped by CloseGuardedRunner.", new Object[0]);
    }

    @Override // k2.InterfaceC1260f
    public Object apply(Object r8) {
        SQLiteDatabase r82 = (SQLiteDatabase) r8;
        C0729b r02 = C1262h.f12902e;
        ContentValues r03 = new ContentValues();
        r03.put("next_request_ms", Long.valueOf(this.f600a));
        C1011b r12 = (C1011b) this.f601b;
        String r22 = r12.f11199a;
        EnumC0731d r32 = r12.f11201c;
        if (r82.update("transport_contexts", r03, "backend_name = ? and priority = ?", new String[]{r22, String.valueOf(AbstractC1396a.a(r32))}) >= 1) goto L5;
        r03.put("backend_name", r12.f11199a);
        r03.put("priority", Integer.valueOf(AbstractC1396a.a(r32)));
        r82.insert("transport_contexts", null, r03);
    L5:
        return null;
    }

    public /* synthetic */ C0077b(long r12, Object r32) {
        this.f601b = r32;
        this.f600a = r12;
    }

    public C0077b(EnumC1865P r32) {
        this.f601b = r32;
        this.f600a = 0;
    }
}
