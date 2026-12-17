package M1;

import android.os.Bundle;
import androidx.lifecycle.EnumC0698n;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class m implements V1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3983a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3984b;

    public m(V1.d r22) {
        this.f3983a = 1;
        kotlin.jvm.internal.l.g(r22, "registry");
        this.f3984b = new LinkedHashSet();
        r22.f("androidx.savedstate.Restarter", this);
    }

    @Override // V1.c
    public final Bundle a() {
        switch(this.f3983a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        Bundle r02 = new Bundle();
        r02.putStringArrayList("classes_to_restore", new ArrayList((LinkedHashSet) this.f3984b));
        return r02;
    L6:
        Bundle r03 = new Bundle();
        p r12 = (p) this.f3984b;
    L8:
        if (p.k(r12.j()) == true) goto L8;
        r12.f3995z.d(EnumC0698n.ON_STOP);
        A r13 = ((o) r12.f3994y.f3528b).f3990z.K();
        if (r13 == null) goto L12;
        r03.putParcelable("android:support:fragments", r13);
    L12:
        return r03;
    }

    public m(p r22) {
        this.f3983a = 0;
        this.f3984b = r22;
    }
}
