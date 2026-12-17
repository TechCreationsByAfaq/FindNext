package n3;

import D1.C0146c;
import G1.i;
import G1.j;
import G1.k;
import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.y;

/* renamed from: n3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1397a implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13618a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1404h f13619b;

    public /* synthetic */ C1397a(C1404h r12, int r22) {
        this.f13618a = r22;
        this.f13619b = r12;
    }

    @Override // B5.c
    public final Object invoke(Object r8) {
        switch(this.f13618a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        Context r22 = (Context) r8;
        l.g(r22, "it");
        String r32 = this.f13619b.f13638a;
        LinkedHashSet r82 = k.f2707a;
        l.g(r32, "sharedPreferencesName");
        l.g(r82, "keysToMigrate");
        return v0.c.W(new F1.c(r22, r32, F1.d.f2247a, new j(r82, null), new i(3, null)));
    L6:
        C0146c r83 = (C0146c) r8;
        l.g(r83, "ex");
        Log.w(y.a(C1404h.class).b(), "CorruptionException in " + this.f13619b.f13638a + " DataStore running in process " + Process.myPid(), r83);
        return new H1.b(true);
    }
}
