package Q4;

import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f5918a;

    public /* synthetic */ p(r r12) {
        this.f5918a = r12;
    }

    public final void a() {
        r r02 = this.f5918a;
        kotlin.jvm.internal.l.g(r02, "this$0");
        Iterator r03 = r02.f5926l.iterator();
    L4:
        if (r03.hasNext() == false) goto L6;
        ((p) r03.next()).a();
        goto L4
    }
}
