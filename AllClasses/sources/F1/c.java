package F1;

import C.C0110l;
import G1.i;
import G1.j;
import K2.h;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.l;
import o5.C1511k;
import p5.AbstractC1545k;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final j f2241a;

    /* renamed from: b, reason: collision with root package name */
    public final i f2242b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f2243c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2244d;

    /* renamed from: e, reason: collision with root package name */
    public final C1511k f2245e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f2246f;

    public c(Context r32, String r42, Set r52, j r6, i r7) {
        l.g(r32, "context");
        l.g(r42, "sharedPreferencesName");
        l.g(r52, "keysToMigrate");
        C0110l r02 = new C0110l(9, r32, r42);
        this.f2241a = r6;
        this.f2242b = r7;
        this.f2243c = r32;
        this.f2244d = r42;
        this.f2245e = I2.b.L(r02);
        if (r52 != d.f2247a) goto L5;
        LinkedHashSet r33 = null;
    L9:
        this.f2246f = r33;
        return;
    L5:
        Set r53 = r52;
        if ((r53 instanceof Collection) == false) goto L8;
        r33 = new LinkedHashSet(r53);
        goto L9
    L8:
        r33 = new LinkedHashSet();
        AbstractC1545k.H0(r53, r33);
        goto L9
    }

    public final Object a(Object r52, AbstractC1783c r6) {
        if ((r6 instanceof b) == false) goto L7;
        b r02 = (b) r6;
        int r12 = r02.f2240d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f2240d = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.f2238b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f2240d;
        boolean r32 = true;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        c r53 = r02.f2237a;
        h.R(r62);
    L19:
        if (((Boolean) r62).booleanValue() == false) goto L21;
        LinkedHashSet r63 = r53.f2246f;
        C1511k r54 = r53.f2245e;
        if (r63 != null) goto L28;
        Map<String, ?> r55 = ((SharedPreferences) r54.getValue()).getAll();
        l.f(r55, "sharedPrefs.all");
        if (r55.isEmpty() == false) goto L37;
    L27:
        r32 = false;
    L37:
        return Boolean.valueOf(r32);
    L28:
        SharedPreferences r56 = (SharedPreferences) r54.getValue();
        if (r63.isEmpty() == true) goto L27;
        Iterator r64 = r63.iterator();
    L33:
        if (r64.hasNext() == false) goto L27;
        if (r56.contains((String) r64.next()) == false) goto L33;
    L21:
        return Boolean.FALSE;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        h.R(r62);
        r02.f2237a = this;
        r02.f2240d = 1;
        r62 = this.f2241a.invoke(r52, r02);
        if (r62 != r13) goto L17;
        return r13;
    L17:
        r53 = this;
    L7:
        r02 = new b(this, r6);
        goto L8
    }
}
