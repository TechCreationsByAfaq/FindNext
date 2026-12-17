package androidx.lifecycle;

import android.view.View;
import com.neartrack.familygps.R;

/* loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final c0 f9388b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final c0 f9389c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f9390d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final c0 f9391e = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9392a;

    static {
        f9388b = new c0(1, 0);
        f9389c = new c0(1, 1);
        f9390d = new c0(1, 2);
        f9391e = new c0(1, 3);
    }

    public /* synthetic */ c0(int r12, int r22) {
        this.f9392a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f9392a) {
            case 0: goto L19;
            case 1: goto L14;
            case 2: goto L9;
            default: goto L4;
        };
    L4:
        View r23 = (View) r22;
        kotlin.jvm.internal.l.g(r23, "view");
        Object r24 = r23.getTag(R.id.view_tree_view_model_store_owner);
        if ((r24 instanceof b0) == true) goto L24;
        return null;
    L24:
        return (b0) r24;
    L9:
        View r25 = (View) r22;
        kotlin.jvm.internal.l.g(r25, "view");
        Object r26 = r25.getParent();
        if ((r26 instanceof View) == true) goto L25;
        return null;
    L25:
        return (View) r26;
    L14:
        View r27 = (View) r22;
        kotlin.jvm.internal.l.g(r27, "viewParent");
        Object r28 = r27.getTag(R.id.view_tree_lifecycle_owner);
        if ((r28 instanceof InterfaceC0703t) == true) goto L26;
        return null;
    L26:
        return (InterfaceC0703t) r28;
    L19:
        View r29 = (View) r22;
        kotlin.jvm.internal.l.g(r29, "currentView");
        Object r210 = r29.getParent();
        if ((r210 instanceof View) == true) goto L27;
        return null;
    L27:
        return (View) r210;
    }
}
