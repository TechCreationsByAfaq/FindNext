package G1;

import androidx.datastore.preferences.protobuf.AbstractC0661b;
import androidx.datastore.preferences.protobuf.AbstractC0678t;
import androidx.datastore.preferences.protobuf.AbstractC0680v;
import androidx.datastore.preferences.protobuf.AbstractC0682x;
import androidx.datastore.preferences.protobuf.B;
import androidx.datastore.preferences.protobuf.C0666g;
import androidx.datastore.preferences.protobuf.C0679u;
import androidx.datastore.preferences.protobuf.InterfaceC0681w;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.T;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.W;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class f extends AbstractC0680v {
    private static final f DEFAULT_INSTANCE = null;
    private static volatile S PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC0681w strings_;

    static {
        f r02 = new f();
        DEFAULT_INSTANCE = r02;
        AbstractC0680v.l(f.class, r02);
    }

    public f() {
        this.strings_ = V.f9198d;
    }

    public static void n(f r32, Iterable r42) {
        InterfaceC0681w r02 = r32.strings_;
        if (((AbstractC0661b) r02).f9217a == true) goto L9;
        V r03 = (V) r02;
        int r12 = r03.f9200c;
        if (r12 != 0) goto L7;
        int r13 = 10;
    L8:
        r32.strings_ = r03.d(r13);
        goto L9
    L7:
        r13 = r12 * 2;
    L9:
        RandomAccess r33 = r32.strings_;
        Charset r04 = AbstractC0682x.f9305a;
        r42.getClass();
        if ((r42 instanceof B) == false) goto L28;
        List r43 = ((B) r42).b();
        if (r33 != null) goto L26;
        ((V) r33).getClass();
        Iterator r34 = r43.iterator();
        if (r34.hasNext() == false) goto L46;
        Object r35 = r34.next();
        r35.getClass();
        if ((r35 instanceof C0666g) == false) goto L18;
        C0666g r36 = (C0666g) r35;
        throw null;
    L18:
        if ((r35 instanceof byte[]) == false) goto L21;
        byte[] r37 = (byte[]) r35;
        C0666g.d(r37, 0, r37.length);
        throw null;
    L21:
        String r38 = (String) r35;
        throw null;
    L46:
        return;
    L26:
        throw new ClassCastException();
    L28:
        if ((r42 instanceof T) == false) goto L31;
        ((AbstractC0661b) r33).addAll((Collection) r42);
        return;
    L31:
        if ((r33 instanceof ArrayList) == true) goto L33;
    L35:
        V r39 = (V) r33;
        int r05 = r39.f9200c;
        Iterator r44 = r42.iterator();
    L37:
        if (r44.hasNext() == false) goto L51;
        Object r14 = r44.next();
        if (r14 == null) goto L40;
        r39.add(r14);
        goto L37
    L40:
        String r45 = "Element at index " + (r39.f9200c - r05) + " is null.";
        int r15 = r39.f9200c - 1;
    L41:
        if (r15 < r05) goto L44;
        r39.remove(r15);
        r15 = r15 - 1;
        goto L41
    L44:
        throw new NullPointerException(r45);
    L51:
        return;
    L33:
        if ((r42 instanceof Collection) == false) goto L35;
        ((ArrayList) r33).ensureCapacity(((Collection) r42).size() + ((V) r33).f9200c);
        goto L35
    }

    public static f o() {
        return DEFAULT_INSTANCE;
    }

    public static e q() {
        return (e) ((AbstractC0678t) DEFAULT_INSTANCE.e(5));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0680v
    public final Object e(int r42) {
        switch(AbstractC1756i.e(r42)) {
            case 0: goto L31;
            case 1: goto L28;
            case 2: goto L27;
            case 3: goto L25;
            case 4: goto L23;
            case 5: goto L21;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        S r43 = PARSER;
        if (r43 == null) goto L9;
    L19:
        return r43;
    L9:
        monitor-enter(f.class);
        r43 = PARSER;     // Catch: Throwable -> L13
        if (r43 != null) goto L15;
        r43 = new C0679u();     // Catch: Throwable -> L13
        PARSER = r43;     // Catch: Throwable -> L13
    L15:
        monitor-exit(f.class);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L28:
        return null;
    L5:
        throw new UnsupportedOperationException();
    L21:
        return DEFAULT_INSTANCE;
    L23:
        return new e(DEFAULT_INSTANCE);
    L25:
        return new f();
    L27:
        return new W(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
    L31:
        return (byte) 1;
    }

    public final InterfaceC0681w p() {
        return this.strings_;
    }
}
