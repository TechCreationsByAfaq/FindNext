package i3;

import a2.X;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class H implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12559a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f12560b;

    public H(FirebaseAuth r22) {
        this.f12559a = 1;
        this.f12560b = r22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f12559a) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        FirebaseAuth r02 = this.f12560b;
        Iterator r12 = r02.f10654c.iterator();
    L6:
        if (r12.hasNext() == false) goto L8;
        X r22 = (X) r12.next();
        r22.getClass();
        l r32 = r02.f10657f;
        r22.f8098a.setValue(r32);
        goto L6
    L8:
        return;
    L9:
        FirebaseAuth r03 = this.f12560b;
        Iterator r13 = r03.f10655d.iterator();
    L11:
        if (r13.hasNext() == false) goto L13;
        ((u3.b) r13.next()).f15866a.e0();
        goto L11
    L13:
        Iterator r04 = r03.f10653b.iterator();
        if (r04.hasNext() == true) goto L17;
        return;
    L17:
        throw S0.r.o(r04);
    }

    public H(FirebaseAuth r12, J3.a r22) {
        this.f12559a = 0;
        this.f12560b = r12;
    }
}
