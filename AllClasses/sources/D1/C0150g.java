package D1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: D1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0150g extends AbstractC1789i implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public int f1464a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F1.c f1465b;

    public C0150g(F1.c r12, InterfaceC1690d r22) {
        this.f1465b = r12;
        super(1, r22);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(InterfaceC1690d r32) {
        return new C0150g(this.f1465b, r32);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        return ((C0150g) create((InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r7) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1464a;
        C1514n r22 = C1514n.f14137a;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        K2.h.R(r7);
    L31:
        return r22;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        K2.h.R(r7);
        this.f1464a = 1;
        F1.c r72 = this.f1465b;
        SharedPreferences.Editor r13 = ((SharedPreferences) r72.f2245e.getValue()).edit();
        LinkedHashSet r32 = r72.f2246f;
        if (r32 != null) goto L11;
        r13.clear();
    L16:
        if (r13.commit() == false) goto L33;
        if (((SharedPreferences) r72.f2245e.getValue()).getAll().isEmpty() == false) goto L27;
        Context r14 = r72.f2243c;
        if (r14 == null) goto L27;
        String r73 = r72.f2244d;
        if (r73 == null) goto L27;
        if (Build.VERSION.SDK_INT < 24) goto L26;
        F1.a.a(r14, r73);
        goto L27
    L26:
        File r15 = new File(new File(r14.getApplicationInfo().dataDir, "shared_prefs"), r73.concat(".xml"));
        File r74 = new File(r15.getPath() + ".bak");
        r15.delete();
        r74.delete();
    L27:
        if (r32 == null) goto L29;
        r32.clear();
    L29:
        if (r22 != r02) goto L31;
        return r02;
    L33:
        throw new IOException("Unable to delete migrated keys from SharedPreferences.");
    L11:
        Iterator r42 = r32.iterator();
    L13:
        if (r42.hasNext() == false) goto L16;
        r13.remove((String) r42.next());
        goto L13
    }
}
