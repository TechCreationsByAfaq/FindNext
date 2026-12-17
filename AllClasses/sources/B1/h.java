package b1;

import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import o5.C1514n;

/* loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9487a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f9488b;

    public /* synthetic */ h(o r12, int r22) {
        this.f9487a = r22;
        this.f9488b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f9487a) {
            case 0: goto L21;
            case 1: goto L12;
            case 2: goto L10;
            case 3: goto L8;
            case 4: goto L6;
            default: goto L4;
        };
    L4:
        o r02 = this.f9488b;
        View r12 = r02.f9527B;
        r02.getUpdateBlock().invoke(r12);
        return C1514n.f14137a;
    L6:
        o r03 = this.f9488b;
        View r13 = r03.f9527B;
        r03.getResetBlock().invoke(r13);
        return C1514n.f14137a;
    L8:
        o r04 = this.f9488b;
        r04.getReleaseBlock().invoke(r04.f9527B);
        o.l(r04);
        return C1514n.f14137a;
    L10:
        SparseArray<Parcelable> r05 = new SparseArray();
        this.f9488b.f9527B.saveHierarchyState(r05);
        return r05;
    L12:
        o r06 = this.f9488b;
        if (r06.f9494e == false) goto L20;
        if (r06.isAttachedToWindow() == false) goto L20;
        if (r06.getView().getParent() != r06) goto L20;
        i.j(r06).a(r06, C0727a.f9463b, r06.getUpdate());
    L20:
        return C1514n.f14137a;
    L21:
        this.f9488b.getLayoutNode().z();
        return C1514n.f14137a;
    }
}
