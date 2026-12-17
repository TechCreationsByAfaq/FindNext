package M1;

import android.util.Log;
import android.view.ViewGroup;
import com.neartrack.familygps.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import r1.N;

/* renamed from: M1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0338e {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f3913a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f3914b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f3915c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3916d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3917e;

    public C0338e(ViewGroup r22) {
        this.f3914b = new ArrayList();
        this.f3915c = new ArrayList();
        this.f3916d = false;
        this.f3917e = false;
        this.f3913a = r22;
    }

    public static C0338e d(ViewGroup r32, W3.a r42) {
        Object r12 = r32.getTag(R.id.special_effects_controller_view_tag);
        if ((r12 instanceof C0338e) == true) goto L5;
        r42.getClass();
        C0338e r43 = new C0338e(r32);
        r32.setTag(R.id.special_effects_controller_view_tag, r43);
        return r43;
    L5:
        return (C0338e) r12;
    }

    public final void a(ArrayList r6, boolean r7) {
        Iterator r72 = r6.iterator();
        if (r72.hasNext() == true) goto L35;
        ArrayList r73 = new ArrayList();
        ArrayList r02 = new ArrayList();
        ArrayList r22 = new ArrayList(r6);
        Iterator r62 = r6.iterator();
        if (r62.hasNext() == true) goto L33;
        HashMap r63 = new HashMap();
        Iterator r32 = r02.iterator();
        if (r32.hasNext() == true) goto L31;
        Iterator r03 = r02.iterator();
        if (r03.hasNext() == true) goto L29;
        boolean r64 = r63.containsValue(Boolean.TRUE);
        this.f3913a.getContext();
        ArrayList r04 = new ArrayList();
        Iterator r74 = r73.iterator();
        if (r74.hasNext() == true) goto L27;
        Iterator r75 = r04.iterator();
        if (r75.hasNext() == false) goto L21;
        ((AbstractC0336c) r75.next()).getClass();
        if (r64 == true) goto L17;
        throw null;
    L17:
        if (Log.isLoggable("FragmentManager", 2) == false) goto L37;
        Log.v("FragmentManager", "Ignoring Animation set on null as Animations cannot run alongside Transitions.");
        throw null;
    L37:
        throw null;
    L21:
        Iterator r65 = r22.iterator();
        if (r65.hasNext() == true) goto L25;
        r22.clear();
        return;
    L25:
        ((I) r65.next()).getClass();
        throw null;
    L27:
        ((AbstractC0336c) r74.next()).getClass();
        throw null;
    L29:
        ((AbstractC0337d) r03.next()).getClass();
        r63.put(null, Boolean.FALSE);
        throw null;
    L31:
        ((AbstractC0337d) r32.next()).getClass();
        throw null;
    L33:
        ((I) r62.next()).b();
        throw null;
    L35:
        ((I) r72.next()).getClass();
        throw null;
    }

    public final void b() {
        if (this.f3917e == false) goto L5;
        return;
    L5:
        ViewGroup r02 = this.f3913a;
        WeakHashMap r12 = N.f15274a;
        if (r02.isAttachedToWindow() == true) goto L9;
        c();
        this.f3916d = false;
        return;
    L9:
        ArrayList r03 = this.f3914b;
        monitor-enter(r03);
    L19:
        th = move-exception;
        throw th;
    L12:
        if (this.f3914b.isEmpty() == true) goto L27;
        ArrayList r22 = new ArrayList(this.f3915c);     // Catch: Throwable -> L19
        this.f3915c.clear();     // Catch: Throwable -> L19
        Iterator r23 = r22.iterator();     // Catch: Throwable -> L19
    L15:
        if (r23.hasNext() == false) goto L22;
        I r32 = (I) r23.next();     // Catch: Throwable -> L19
        if (Log.isLoggable("FragmentManager", 2) == false) goto L21;
        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + r32);     // Catch: Throwable -> L19
    L21:
        r32.a();     // Catch: Throwable -> L19
        this.f3915c.add(r32);     // Catch: Throwable -> L19
        goto L15
    L22:
        e();     // Catch: Throwable -> L19
        ArrayList r24 = new ArrayList(this.f3914b);     // Catch: Throwable -> L19
        this.f3914b.clear();     // Catch: Throwable -> L19
        this.f3915c.addAll(r24);     // Catch: Throwable -> L19
        Iterator r33 = r24.iterator();     // Catch: Throwable -> L19
    L24:
        if (r33.hasNext() == false) goto L26;
        ((I) r33.next()).b();     // Catch: Throwable -> L19
        goto L24
    L26:
        a(r24, this.f3916d);     // Catch: Throwable -> L19
        this.f3916d = false;     // Catch: Throwable -> L19
    L27:
        monitor-exit(r03);     // Catch: Throwable -> L19
    }

    public final void c() {
        ViewGroup r02 = this.f3913a;
        WeakHashMap r12 = N.f15274a;
        boolean r03 = r02.isAttachedToWindow();
        ArrayList r13 = this.f3914b;
        monitor-enter(r13);
        e();     // Catch: Throwable -> L8
        Iterator r22 = this.f3914b.iterator();     // Catch: Throwable -> L8
    L6:
        if (r22.hasNext() == false) goto L10;
        ((I) r22.next()).b();     // Catch: Throwable -> L8
        goto L6
    L10:
        Iterator r23 = new ArrayList(this.f3915c).iterator();     // Catch: Throwable -> L8
    L12:
        if (r23.hasNext() == false) goto L21;
        I r32 = (I) r23.next();     // Catch: Throwable -> L8
        if (Log.isLoggable("FragmentManager", 2) == false) goto L20;
        StringBuilder r52 = new StringBuilder();     // Catch: Throwable -> L8
        r52.append("SpecialEffectsController: ");     // Catch: Throwable -> L8
        if (r03 == false) goto L18;
        String r6 = "";
    L19:
        r52.append(r6);     // Catch: Throwable -> L8
        r52.append("Cancelling running operation ");     // Catch: Throwable -> L8
        r52.append(r32);     // Catch: Throwable -> L8
        Log.v("FragmentManager", r52.toString());     // Catch: Throwable -> L8
        goto L20
    L18:
        r6 = "Container " + this.f3913a + " is not attached to window. ";     // Catch: Throwable -> L8
    L20:
        r32.a();     // Catch: Throwable -> L8
        goto L12
    L21:
        Iterator r24 = new ArrayList(this.f3914b).iterator();     // Catch: Throwable -> L8
    L23:
        if (r24.hasNext() == false) goto L32;
        I r33 = (I) r24.next();     // Catch: Throwable -> L8
        if (Log.isLoggable("FragmentManager", 2) == false) goto L31;
        StringBuilder r62 = new StringBuilder();     // Catch: Throwable -> L8
        r62.append("SpecialEffectsController: ");     // Catch: Throwable -> L8
        if (r03 == false) goto L29;
        String r7 = "";
    L30:
        r62.append(r7);     // Catch: Throwable -> L8
        r62.append("Cancelling pending operation ");     // Catch: Throwable -> L8
        r62.append(r33);     // Catch: Throwable -> L8
        Log.v("FragmentManager", r62.toString());     // Catch: Throwable -> L8
        goto L31
    L29:
        r7 = "Container " + this.f3913a + " is not attached to window. ";     // Catch: Throwable -> L8
    L31:
        r33.a();     // Catch: Throwable -> L8
        goto L23
    L32:
        monitor-exit(r13);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void e() {
        Iterator r02 = this.f3914b.iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        ((I) r02.next()).getClass();
        goto L4
    }
}
