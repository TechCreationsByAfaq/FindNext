package Q4;

import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f5919a;

    public /* synthetic */ q(r r12) {
        this.f5919a = r12;
    }

    public final void a() {
        r r02 = this.f5919a;
        kotlin.jvm.internal.l.g(r02, "this$0");
        Iterator r03 = r02.f5927m.iterator();
    L4:
        if (r03.hasNext() == false) goto L6;
        ((q) r03.next()).a();
        goto L4
    }
}
