package V1;

import android.view.View;
import com.neartrack.familygps.R;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class f extends m implements B5.c {

    /* renamed from: b, reason: collision with root package name */
    public static final f f7090b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final f f7091c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7092a;

    static {
        f7090b = new f(1, 0);
        f7091c = new f(1, 1);
    }

    public /* synthetic */ f(int r12, int r22) {
        this.f7092a = r22;
        super(r12);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        switch(this.f7092a) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        View r23 = (View) r22;
        l.g(r23, "view");
        Object r24 = r23.getTag(R.id.view_tree_saved_state_registry_owner);
        if ((r24 instanceof e) == true) goto L14;
        return null;
    L14:
        return (e) r24;
    L9:
        View r25 = (View) r22;
        l.g(r25, "view");
        Object r26 = r25.getParent();
        if ((r26 instanceof View) == true) goto L15;
        return null;
    L15:
        return (View) r26;
    }
}
