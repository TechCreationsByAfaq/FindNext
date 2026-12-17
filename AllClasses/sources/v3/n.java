package v3;

import O5.K;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16221a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f16222b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v f16223c;

    public /* synthetic */ n(o r12, v r22, int r32) {
        this.f16221a = r32;
        this.f16222b = r12;
        this.f16223c = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int r02 = 4;
        v r32 = this.f16223c;
        o r42 = this.f16222b;
        boolean r6 = true;
        switch(this.f16221a) {
            case 0: goto L41;
            default: goto L4;
        };
    L4:
        K r43 = r42.f16229f;
        r43.getClass();
        u r7 = r32.f16245a;
        HashMap r8 = (HashMap) r43.f4659c;
        h r9 = (h) r8.get(r7);
        if (r9 != null) goto L10;
        r9 = new h();
        r8.put(r7, r9);
        if (r32.a() == false) goto L9;
        r02 = 1;
    L19:
        r9.f16195a.add(r32);
        int r12 = r43.f4657a;
        r32.f16249e = r12;
        F r82 = r32.f16250f;
        if (r82 != null) goto L22;
    L26:
        boolean r13 = false;
    L27:
        D5.b.B(!r13, "onOnlineStateChanged() shouldn't raise an event for brand-new listeners.", new Object[0]);
        F r14 = r9.f16196b;
        if (r14 != null) goto L30;
    L32:
        int r03 = AbstractC1756i.e(r02);
        z r15 = (z) r43.f4658b;
        if (r03 == 0) goto L39;
        if (r03 == 1) goto L38;
        if (r03 != 2) goto L82;
        r15.a("listenToRemoteStore");
        D5.b.B(r15.f16266c.containsKey(r7), "This is the first listen to query: %s", new Object[]{r7});
        r15.f16265b.e(r15.f16264a.a(r7.f()));
        return;
    L82:
        return;
    L38:
        r15.d(r7, false);
        return;
    L39:
        r15.d(r7, true);
        return;
    L30:
        if (r32.b(r14) == false) goto L32;
        r43.e();
        goto L32
    L22:
        if (r32.f16248d == true) goto L26;
        if (r32.d(r82, r12) == false) goto L26;
        r32.c(r32.f16250f);
        r13 = true;
        goto L27
    L9:
        r02 = 2;
        goto L19
    L10:
        Iterator r83 = r9.f16195a.iterator();
    L12:
        if (r83.hasNext() == false) goto L17;
        if (((v) r83.next()).a() == false) goto L12;
    L17:
        if (r32.a() == false) goto L19;
        r02 = 3;
        goto L19
    L41:
        K r44 = r42.f16229f;
        r44.getClass();
        u r72 = r32.f16245a;
        HashMap r84 = (HashMap) r44.f4659c;
        h r92 = (h) r84.get(r72);
        if (r92 == null) goto L86;
        ArrayList r93 = r92.f16195a;
        r93.remove(r32);
        if (r93.isEmpty() == true) goto L47;
        Iterator r94 = r93.iterator();
    L52:
        if (r94.hasNext() == false) goto L57;
        if (((v) r94.next()).a() == false) goto L52;
    L59:
        int r04 = AbstractC1756i.e(r02);
        z r16 = (z) r44.f4658b;
        if (r04 == 0) goto L72;
        if (r04 == 1) goto L71;
        if (r04 != 2) goto L87;
        r16.a("stopListeningToRemoteStore");
        w r05 = (w) r16.f16266c.get(r72);
        if (r05 != null) goto L68;
        r6 = false;
    L68:
        D5.b.B(r6, "Trying to stop listening to a query not found", new Object[0]);
        int r06 = r05.f16252b;
        List r22 = (List) r16.f16267d.get(Integer.valueOf(r06));
        r22.remove(r72);
        if (r22.isEmpty() == false) goto L83;
        r16.f16265b.l(r06);
        return;
    L83:
        return;
    L87:
        return;
    L71:
        r84.remove(r72);
        r16.k(r72, false);
        return;
    L72:
        r84.remove(r72);
        r16.k(r72, true);
        return;
    L57:
        if (r32.a() == false) goto L59;
        r02 = 3;
        goto L59
    L47:
        if (r32.a() == false) goto L49;
        r02 = 1;
        goto L59
    L49:
        r02 = 2;
        goto L59
    }
}
