package g5;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class j implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f12182a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12183b;

    /* renamed from: c, reason: collision with root package name */
    public String f12184c;

    public j(ArrayList r12) {
        this.f12182a = r12;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object r7, Method r8, Object[] r9) {
        String r72 = r8.getName();
        Class<?> r02 = r8.getReturnType();
        if (r9 != null) goto L6;
        r9 = n.f12202a;
    L6:
        if (r72.equals("supports") == false) goto L12;
        if (Boolean.TYPE != r02) goto L12;
        return Boolean.TRUE;
    L12:
        if (r72.equals("unsupported") == true) goto L14;
    L17:
        boolean r12 = r72.equals("protocols");
        ArrayList r42 = this.f12182a;
        if (r12 == false) goto L23;
        if (r9.length != 0) goto L23;
        return r42;
    L23:
        if (r72.equals("selectProtocol") == true) goto L27;
        if (r72.equals("select") == true) goto L27;
    L42:
        if (r72.equals("protocolSelected") == true) goto L46;
        if (r72.equals("selected") == true) goto L46;
    L50:
        return r8.invoke(this, r9);
    L46:
        if (r9.length != 1) goto L50;
        this.f12184c = (String) r9[0];
        return null;
    L27:
        if (String.class != r02) goto L42;
        if (r9.length != 1) goto L42;
        Object r03 = r9[0];
        if ((r03 instanceof List) == false) goto L42;
        List r04 = (List) r03;
        int r73 = r04.size();
        int r82 = 0;
    L33:
        if (r82 >= r73) goto L39;
        if (r42.contains(r04.get(r82)) == true) goto L36;
        r82 = r82 + 1;
        goto L33
    L36:
        String r74 = (String) r04.get(r82);
        this.f12184c = r74;
        return r74;
    L39:
        String r75 = (String) r42.get(0);
        this.f12184c = r75;
        return r75;
    L14:
        if (Void.TYPE != r02) goto L17;
        this.f12183b = true;
        return null;
    }
}
