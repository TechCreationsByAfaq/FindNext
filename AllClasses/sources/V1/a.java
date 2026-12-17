package V1;

import M1.l;
import android.os.Bundle;
import androidx.lifecycle.EnumC0698n;
import androidx.lifecycle.InterfaceC0693i;
import androidx.lifecycle.InterfaceC0703t;
import androidx.lifecycle.Q;
import androidx.lifecycle.T;
import androidx.lifecycle.X;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.lifecycle.r;
import c.AbstractActivityC0756l;
import c.C0753i;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class a implements r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7082a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7083b;

    public /* synthetic */ a(Object r12, int r22) {
        this.f7082a = r22;
        this.f7083b = r12;
    }

    @Override // androidx.lifecycle.r
    public final void e(InterfaceC0703t r6, EnumC0698n r7) {
        switch(this.f7082a) {
            case 0: goto L34;
            case 1: goto L30;
            case 2: goto L20;
            case 3: goto L15;
            default: goto L4;
        };
    L4:
        AbstractActivityC0756l r62 = (AbstractActivityC0756l) this.f7083b;
        if (r62.f9601e != null) goto L12;
        C0753i r72 = (C0753i) r62.getLastNonConfigurationInstance();
        if (r72 == null) goto L10;
        r62.f9601e = r72.f9585a;
    L10:
        if (r62.f9601e != null) goto L12;
        r62.f9601e = new a0();
    L12:
        r62.f11906a.f(this);
        return;
    L20:
        new HashMap();
        InterfaceC0693i[] r63 = (InterfaceC0693i[]) this.f7083b;
        if (r63.length <= 0) goto L23;
        InterfaceC0693i r64 = r63[0];
        throw null;
    L23:
        if (r63.length > 0) goto L25;
        return;
    L25:
        InterfaceC0693i r65 = r63[0];
        throw null;
    L15:
        if (r7 != EnumC0698n.ON_CREATE) goto L19;
        r6.h().f(this);
        ((T) this.f7083b).b();
        return;
    L19:
        throw new IllegalStateException(("Next event must be ON_CREATE, it was " + r7).toString());
    L30:
        if (r7 != EnumC0698n.ON_STOP) goto L86;
        ((l) this.f7083b).getClass();
        return;
    L86:
        return;
    L34:
        if (r7 != EnumC0698n.ON_CREATE) goto L72;
        r6.h().f(this);
        e r66 = (e) this.f7083b;
        Bundle r73 = r66.b().c("androidx.savedstate.Restarter");
        if (r73 == null) goto L68;
        ArrayList<String> r74 = r73.getStringArrayList("classes_to_restore");
        if (r74 == null) goto L70;
        Iterator<String> r75 = r74.iterator();
    L42:
        if (r75.hasNext() == false) goto L87;
        String r02 = r75.next();
        Class<? extends U> r22 = Class.forName(r02, false, a.class.getClassLoader()).asSubclass(b.class);     // Catch: ClassNotFoundException -> L65
        kotlin.jvm.internal.l.f(r22, "{\n                Class.…class.java)\n            }");     // Catch: ClassNotFoundException -> L65
        Constructor r12 = r22.getDeclaredConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L62
        r12.setAccessible(true);
        Object r13 = r12.newInstance(new Object[0]);     // Catch: Exception -> L59
        kotlin.jvm.internal.l.f(r13, "{\n                constr…wInstance()\n            }");     // Catch: Exception -> L59
        b r14 = (b) r13;     // Catch: Exception -> L59
        if ((r66 instanceof b0) == false) goto L58;
        a0 r03 = ((b0) r66).g();
        d r15 = r66.b();
        r03.getClass();
        LinkedHashMap r04 = r03.f9383a;
        Iterator r23 = new HashSet(r04.keySet()).iterator();
    L52:
        if (r23.hasNext() == false) goto L55;
        String r32 = (String) r23.next();
        kotlin.jvm.internal.l.g(r32, "key");
        X r33 = (X) r04.get(r32);
        kotlin.jvm.internal.l.d(r33);
        Q.a(r33, r15, r66.h());
        goto L52
    L55:
        if (new HashSet(r04.keySet()).isEmpty() == true) goto L42;
        r15.g();
        goto L42
    L58:
        throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
    L59:
        e = move-exception;
        throw new RuntimeException(f5.f.r("Failed to instantiate ", r02), e);
    L62:
        e = move-exception;
        throw new IllegalStateException("Class " + r22.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
    L65:
        e = move-exception;
        throw new RuntimeException(f5.f.s("Class ", r02, " wasn't found"), e);
    L87:
        return;
    L70:
        throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
    L68:
        return;
    L72:
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
