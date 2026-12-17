package P1;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5567a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5568b;

    public b(int r12) {
        this.f5567a = r12;
        switch(r12) {
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        this.f5568b = new LinkedHashMap();
        return;
    L6:
        this.f5568b = Collections.newSetFromMap(new IdentityHashMap());
    }

    public abstract void a();

    public abstract void b();

    public void c(Object r32, boolean r42) {
        Set r02 = (Set) this.f5568b;
        int r12 = r02.size();
        if (r42 == false) goto L8;
        r02.add(r32);
        if (r12 != 0) goto L13;
        a();
        return;
    L13:
        return;
    L8:
        if (r02.remove(r32) == true) goto L10;
        return;
    L10:
        if (r12 != 1) goto L16;
        b();
        return;
    }

    public String toString() {
        switch(this.f5567a) {
            case 1: goto L7;
            default: goto L5;
        };
    L5:
        return super.toString();
    L7:
        return (String) this.f5568b;
    }

    public b(String r22) {
        this.f5567a = 1;
        this.f5568b = r22;
    }
}
