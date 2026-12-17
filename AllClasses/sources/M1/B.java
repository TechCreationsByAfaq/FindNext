package M1;

import android.util.Log;
import androidx.lifecycle.X;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class B extends X {

    /* renamed from: h, reason: collision with root package name */
    public static final Z3.a f3850h = null;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f3851b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f3852c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f3853d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f3854e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3855f;
    public boolean g;

    static {
        f3850h = new Z3.a(4);
    }

    public B(boolean r22) {
        this.f3851b = new HashMap();
        this.f3852c = new HashMap();
        this.f3853d = new HashMap();
        this.f3855f = false;
        this.g = false;
        this.f3854e = r22;
    }

    @Override // androidx.lifecycle.X
    public final void b() {
        if (Log.isLoggable("FragmentManager", 3) == false) goto L5;
        Log.d("FragmentManager", "onCleared called for " + this);
    L5:
        this.f3855f = true;
    }

    public final void c(l r52) {
        if (this.g == false) goto L9;
        if (Log.isLoggable("FragmentManager", 2) == false) goto L14;
        Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
        return;
    L14:
        return;
    L9:
        if (this.f3851b.remove(r52.f3966e) != null) goto L11;
        return;
    L11:
        if (Log.isLoggable("FragmentManager", 2) == false) goto L16;
        Log.v("FragmentManager", "Updating retained Fragments: Removed " + r52);
        return;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L19:
        return false;
    L8:
        if (B.class != r52.getClass()) goto L19;
        B r53 = (B) r52;
        if (this.f3851b.equals(r53.f3851b) == false) goto L18;
        if (this.f3852c.equals(r53.f3852c) == false) goto L18;
        if (this.f3853d.equals(r53.f3853d) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f3851b.hashCode() * 31;
        int r12 = (this.f3852c.hashCode() + r02) * 31;
        return this.f3853d.hashCode() + r12;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("FragmentManagerViewModel{");
        r02.append(Integer.toHexString(System.identityHashCode(this)));
        r02.append("} Fragments (");
        Iterator r12 = this.f3851b.values().iterator();
    L4:
        if (r12.hasNext() == false) goto L8;
        r02.append(r12.next());
        if (r12.hasNext() == false) goto L4;
        r02.append(", ");
        goto L4
    L8:
        r02.append(") Child Non Config (");
        Iterator r13 = this.f3852c.keySet().iterator();
    L10:
        if (r13.hasNext() == false) goto L14;
        r02.append((String) r13.next());
        if (r13.hasNext() == false) goto L10;
        r02.append(", ");
        goto L10
    L14:
        r02.append(") ViewModelStores (");
        Iterator r14 = this.f3853d.keySet().iterator();
    L16:
        if (r14.hasNext() == false) goto L20;
        r02.append((String) r14.next());
        if (r14.hasNext() == false) goto L16;
        r02.append(", ");
        goto L16
    L20:
        r02.append(')');
        return r02.toString();
    }
}
