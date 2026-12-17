package I;

import B3.AbstractC0083h;
import android.util.SparseArray;
import java.util.Iterator;
import java.util.function.IntConsumer;
import m3.C1369d;
import x3.C1944e;
import x3.H;
import y3.C1969h;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2884a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2885b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2886c;

    public /* synthetic */ g(Object r12, int r22, int r32) {
        this.f2884a = r32;
        this.f2886c = r12;
        this.f2885b = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int r22 = this.f2885b;
        Object r32 = this.f2886c;
        switch(this.f2884a) {
            case 0: goto L14;
            default: goto L4;
        };
    L4:
        C1944e r33 = (C1944e) r32;
        SparseArray r42 = r33.j;
        H r52 = (H) r42.get(r22);
        if (r52 == null) goto L7;
        boolean r6 = true;
    L8:
        D5.b.B(r6, "Tried to release nonexistent target: %s", new Object[]{Integer.valueOf(r22)});
        Iterator r02 = r33.f16902h.u(r22).iterator();
    L9:
        C1369d r12 = (C1369d) r02;
        boolean r62 = ((Iterator) r12.f13415b).hasNext();
        x3.y r7 = r33.f16896a;
        if (r62 == false) goto L12;
        r7.f().b((C1969h) r12.next());
        goto L9
    L12:
        x3.t r03 = r7.f();
        r03.f16954a.f16970c.e(r52.b(r03.a()));
        r42.remove(r22);
        r33.f16904k.remove(r52.f16874a);
        return;
    L7:
        r6 = false;
        goto L8
    L14:
        AbstractC0083h.z((IntConsumer) r32, r22);
    }
}
