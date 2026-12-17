package M1;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class r implements LayoutInflater.Factory2 {

    /* renamed from: a, reason: collision with root package name */
    public final z f4000a;

    public r(z r12) {
        this.f4000a = r12;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String r22, Context r32, AttributeSet r42) {
        return onCreateView(null, r22, r32, r42);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View r11, String r12, Context r13, AttributeSet r14) {
        boolean r02 = q.class.getName().equals(r12);
        int r15 = 0;
        p r22 = null;
        z r42 = this.f4000a;
        if (r02 == false) goto L46;
        q r112 = new q(r13, r14);
        r112.f3999d = true;
        String r122 = r14.getClassAttribute();
        TypedArray r142 = r13.obtainStyledAttributes(r14, L1.a.f3516b);
        if (r122 != null) goto L7;
        r122 = r142.getString(0);
    L7:
        String r03 = r142.getString(1);
        r142.recycle();
        int r143 = r112.getId();
        l r52 = r42.u(r143);
        if (r122 == null) goto L40;
        if (r52 != null) goto L40;
        if (r143 > 0) goto L16;
        if (r03 == null) goto L13;
        String r113 = " with tag ".concat(r03);
    L15:
        throw new IllegalStateException(f5.f.s("FragmentContainerView must have an android:id to add Fragment ", r122, r113));
    L13:
        r113 = "";
        goto L15
    L16:
        t r144 = r42.x();
        r13.getClassLoader();
        l r123 = r144.a(r122);
        r123.f3953H = true;
        o r132 = r123.f3980x;
        if (r132 != null) goto L19;
        p r133 = null;
    L20:
        if (r133 == null) goto L22;
        r123.f3953H = true;
    L22:
        C0334a r134 = new C0334a(r42);
        r134.f3895o = true;
        r123.f3954I = r112;
        r134.e(r112.getId(), r123, r03);
        if (r134.g == true) goto L39;
        z r124 = r134.f3896p;
        if (r124.f4029n == null) goto L40;
        if (r124.f4011A == true) goto L40;
        r124.r(true);
        r134.a(r124.f4013C, r124.f4014D);
        r124.f4019b = true;
        r124.I(r124.f4013C, r124.f4014D);     // Catch: Throwable -> L35
        r124.d();
        r124.S();
        if (r124.f4012B == false) goto L34;
        r124.f4012B = false;
        r124.R();
    L34:
        ((HashMap) r124.f4020c.f319c).values().removeAll(Collections.singleton(null));
    L35:
        th = move-exception;
        r124.d();
        throw th;
    L39:
        throw new IllegalStateException("This transaction is already being added to the back stack");
    L19:
        r133 = r132.f3987w;
    L40:
        Iterator r125 = r42.f4020c.r().iterator();
    L42:
        if (r125.hasNext() == false) goto L44;
        int r135 = ((E) r125.next()).f3871c.f3947B;
        r112.getId();
        goto L42
    L44:
        return r112;
    L46:
        if ("fragment".equals(r12) == true) goto L48;
        return null;
    L48:
        String r126 = r14.getAttributeValue(null, "class");
        TypedArray r04 = r13.obtainStyledAttributes(r14, L1.a.f3515a);
        if (r126 != null) goto L51;
        r126 = r04.getString(0);
    L51:
        int r6 = r04.getResourceId(1, -1);
        String r8 = r04.getString(2);
        r04.recycle();
        if (r126 != null) goto L109;
    L106:
        return null;
    L109:
        boolean r05 = l.class.isAssignableFrom(t.b(r13.getClassLoader(), r126));     // Catch: ClassNotFoundException -> L56
    L57:
        if (r05 == false) goto L106;
        if (r11 == null) goto L61;
        r15 = r11.getId();
    L61:
        if (r15 != (-1)) goto L67;
        if (r6 != (-1)) goto L67;
        if (r8 != null) goto L67;
        throw new IllegalArgumentException(r14.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + r126);
    L67:
        if (r6 == (-1)) goto L69;
        l r06 = r42.u(r6);
    L70:
        if (r06 != null) goto L73;
        if (r8 == null) goto L73;
        r06 = r42.v(r8);
    L73:
        if (r06 != null) goto L77;
        if (r15 == (-1)) goto L77;
        r06 = r42.u(r15);
    L77:
        if (r06 != null) goto L92;
        t r145 = r42.x();
        r13.getClassLoader();
        r06 = r145.a(r126);
        r06.f3974r = true;
        if (r6 == 0) goto L81;
        int r136 = r6;
    L82:
        r06.f3946A = r136;
        r06.f3947B = r15;
        r06.f3948C = r8;
        r06.f3975s = true;
        r06.f3979w = r42;
        o r137 = r42.f4029n;
        r06.f3980x = r137;
        p r146 = r137.f3988x;
        r06.f3953H = true;
        if (r137 == null) goto L86;
        r22 = r137.f3987w;
    L86:
        if (r22 == null) goto L88;
        r06.f3953H = true;
    L88:
        E r138 = r42.a(r06);
        if (Log.isLoggable("FragmentManager", 2) == false) goto L102;
        Log.v("FragmentManager", "Fragment " + r06 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(r6));
    L102:
        r06.f3954I = (ViewGroup) r11;
        r138.j();
        r138.i();
        throw new IllegalStateException(f5.f.s("Fragment ", r126, " did not create a view."));
    L81:
        r136 = r15;
        goto L82
    L92:
        if (r06.f3975s == true) goto L105;
        r06.f3975s = true;
        r06.f3979w = r42;
        o r139 = r42.f4029n;
        r06.f3980x = r139;
        p r147 = r139.f3988x;
        r06.f3953H = true;
        if (r139 == null) goto L97;
        r22 = r139.f3987w;
    L97:
        if (r22 == null) goto L99;
        r06.f3953H = true;
    L99:
        r138 = r42.f(r06);
        if (Log.isLoggable("FragmentManager", 2) == false) goto L102;
        Log.v("FragmentManager", "Retained Fragment " + r06 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(r6));
        goto L102
    L105:
        throw new IllegalArgumentException(r14.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(r6) + ", tag " + r8 + ", or parent id 0x" + Integer.toHexString(r15) + " with another fragment for " + r126);
    L69:
        r06 = null;
    L56:
        r05 = false;
        goto L57
    }
}
