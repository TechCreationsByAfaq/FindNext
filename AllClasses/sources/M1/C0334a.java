package M1;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* renamed from: M1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0334a implements x {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3883a;

    /* renamed from: b, reason: collision with root package name */
    public int f3884b;

    /* renamed from: c, reason: collision with root package name */
    public int f3885c;

    /* renamed from: d, reason: collision with root package name */
    public int f3886d;

    /* renamed from: e, reason: collision with root package name */
    public int f3887e;

    /* renamed from: f, reason: collision with root package name */
    public int f3888f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public String f3889h;

    /* renamed from: i, reason: collision with root package name */
    public int f3890i;
    public CharSequence j;

    /* renamed from: k, reason: collision with root package name */
    public int f3891k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f3892l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f3893m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f3894n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f3895o;

    /* renamed from: p, reason: collision with root package name */
    public final z f3896p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3897q;

    /* renamed from: r, reason: collision with root package name */
    public int f3898r;

    public C0334a(z r22) {
        r22.x();
        o r02 = r22.f4029n;
        if (r02 == null) goto L5;
        r02.f3988x.getClassLoader();
    L5:
        this.f3883a = new ArrayList();
        this.f3895o = false;
        this.f3898r = -1;
        this.f3896p = r22;
    }

    @Override // M1.x
    public final boolean a(ArrayList r42, ArrayList r52) {
        if (Log.isLoggable("FragmentManager", 2) == false) goto L5;
        Log.v("FragmentManager", "Run: " + this);
    L5:
        r42.add(this);
        r52.add(Boolean.FALSE);
        if (this.g == false) goto L13;
        z r43 = this.f3896p;
        if (r43.f4021d != null) goto L10;
        r43.f4021d = new ArrayList();
    L10:
        r43.f4021d.add(this);
        return true;
    L13:
        return true;
    }

    public final void b(F r22) {
        this.f3883a.add(r22);
        r22.f3876c = this.f3884b;
        r22.f3877d = this.f3885c;
        r22.f3878e = this.f3886d;
        r22.f3879f = this.f3887e;
    }

    public final void c(int r9) {
        if (this.g == true) goto L6;
        return;
    L6:
        if (Log.isLoggable("FragmentManager", 2) == false) goto L8;
        Log.v("FragmentManager", "Bump nesting in " + this + " by " + r9);
    L8:
        ArrayList r22 = this.f3883a;
        int r32 = r22.size();
        int r42 = 0;
    L9:
        if (r42 >= r32) goto L16;
        F r52 = (F) r22.get(r42);
        l r6 = r52.f3875b;
        if (r6 == null) goto L15;
        r6.f3978v += r9;
        if (Log.isLoggable("FragmentManager", 2) == false) goto L15;
        Log.v("FragmentManager", "Bump nesting of " + r52.f3875b + " to " + r52.f3875b.f3978v);
    L15:
        r42 = r42 + 1;
        goto L9
    }

    public final int d(boolean r52) {
        if (this.f3897q == true) goto L14;
        if (Log.isLoggable("FragmentManager", 2) == false) goto L7;
        Log.v("FragmentManager", "Commit: " + this);
        PrintWriter r12 = new PrintWriter(new H());
        f("  ", r12, true);
        r12.close();
    L7:
        this.f3897q = true;
        boolean r02 = this.g;
        z r13 = this.f3896p;
        if (r02 == false) goto L10;
        this.f3898r = r13.f4025i.getAndIncrement();
    L11:
        r13.q(this, r52);
        return this.f3898r;
    L10:
        this.f3898r = -1;
        goto L11
    L14:
        throw new IllegalStateException("commit already called");
    }

    public final void e(int r52, l r6, String r7) {
        Class<?> r02 = r6.getClass();
        int r12 = r02.getModifiers();
        if (r02.isAnonymousClass() == true) goto L35;
        if (Modifier.isPublic(r12) == false) goto L35;
        if (r02.isMemberClass() == false) goto L11;
        if (Modifier.isStatic(r12) == false) goto L35;
    L11:
        if (r7 == null) goto L20;
        String r22 = r6.f3948C;
        if (r22 != null) goto L15;
    L19:
        r6.f3948C = r7;
        goto L20
    L15:
        if (r7.equals(r22) == true) goto L19;
        throw new IllegalStateException("Can't change tag of fragment " + r6 + ": was " + r6.f3948C + " now " + r7);
    L20:
        if (r52 != 0) goto L22;
    L32:
        b(new F(1, r6));
        r6.f3979w = this.f3896p;
        return;
    L22:
        if (r52 == (-1)) goto L31;
        int r72 = r6.f3946A;
        if (r72 == 0) goto L29;
        if (r72 == r52) goto L29;
        throw new IllegalStateException("Can't change container ID of fragment " + r6 + ": was " + r6.f3946A + " now " + r52);
    L29:
        r6.f3946A = r52;
        r6.f3947B = r52;
        goto L32
    L31:
        throw new IllegalArgumentException("Can't add fragment " + r6 + " with tag " + r7 + " to container view with no id");
    L35:
        throw new IllegalStateException("Fragment " + r02.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
    }

    public final void f(String r7, PrintWriter r8, boolean r9) {
        if (r9 == false) goto L26;
        r8.print(r7);
        r8.print("mName=");
        r8.print(this.f3889h);
        r8.print(" mIndex=");
        r8.print(this.f3898r);
        r8.print(" mCommitted=");
        r8.println(this.f3897q);
        if (this.f3888f == 0) goto L7;
        r8.print(r7);
        r8.print("mTransition=#");
        r8.print(Integer.toHexString(this.f3888f));
    L7:
        if (this.f3884b == 0) goto L9;
    L10:
        r8.print(r7);
        r8.print("mEnterAnim=#");
        r8.print(Integer.toHexString(this.f3884b));
        r8.print(" mExitAnim=#");
        r8.println(Integer.toHexString(this.f3885c));
    L12:
        if (this.f3886d == 0) goto L14;
    L15:
        r8.print(r7);
        r8.print("mPopEnterAnim=#");
        r8.print(Integer.toHexString(this.f3886d));
        r8.print(" mPopExitAnim=#");
        r8.println(Integer.toHexString(this.f3887e));
    L17:
        if (this.f3890i == 0) goto L19;
    L20:
        r8.print(r7);
        r8.print("mBreadCrumbTitleRes=#");
        r8.print(Integer.toHexString(this.f3890i));
        r8.print(" mBreadCrumbTitleText=");
        r8.println(this.j);
    L22:
        if (this.f3891k == 0) goto L24;
    L25:
        r8.print(r7);
        r8.print("mBreadCrumbShortTitleRes=#");
        r8.print(Integer.toHexString(this.f3891k));
        r8.print(" mBreadCrumbShortTitleText=");
        r8.println(this.f3892l);
        goto L26
    L24:
        if (this.f3892l == null) goto L26;
    L19:
        if (this.j == null) goto L22;
    L14:
        if (this.f3887e == 0) goto L17;
    L9:
        if (this.f3885c == 0) goto L12;
    L26:
        ArrayList r02 = this.f3883a;
        if (r02.isEmpty() == true) goto L57;
        r8.print(r7);
        r8.println("Operations:");
        int r12 = r02.size();
        int r22 = 0;
    L29:
        if (r22 >= r12) goto L62;
        F r32 = (F) r02.get(r22);
        switch(r32.f3874a) {
            case 0: goto L43;
            case 1: goto L42;
            case 2: goto L41;
            case 3: goto L40;
            case 4: goto L39;
            case 5: goto L38;
            case 6: goto L37;
            case 7: goto L36;
            case 8: goto L35;
            case 9: goto L34;
            case 10: goto L33;
            default: goto L32;
        };
    L32:
        String r42 = "cmd=" + r32.f3874a;
    L44:
        r8.print(r7);
        r8.print("  Op #");
        r8.print(r22);
        r8.print(": ");
        r8.print(r42);
        r8.print(" ");
        r8.println(r32.f3875b);
        if (r9 == false) goto L56;
        if (r32.f3876c == 0) goto L49;
    L50:
        r8.print(r7);
        r8.print("enterAnim=#");
        r8.print(Integer.toHexString(r32.f3876c));
        r8.print(" exitAnim=#");
        r8.println(Integer.toHexString(r32.f3877d));
    L52:
        if (r32.f3878e == 0) goto L54;
    L55:
        r8.print(r7);
        r8.print("popEnterAnim=#");
        r8.print(Integer.toHexString(r32.f3878e));
        r8.print(" popExitAnim=#");
        r8.println(Integer.toHexString(r32.f3879f));
        goto L56
    L54:
        if (r32.f3879f == 0) goto L56;
    L49:
        if (r32.f3877d == 0) goto L52;
    L56:
        r22 = r22 + 1;
        goto L29
    L33:
        r42 = "OP_SET_MAX_LIFECYCLE";
        goto L44
    L34:
        r42 = "UNSET_PRIMARY_NAV";
        goto L44
    L35:
        r42 = "SET_PRIMARY_NAV";
        goto L44
    L36:
        r42 = "ATTACH";
        goto L44
    L37:
        r42 = "DETACH";
        goto L44
    L38:
        r42 = "SHOW";
        goto L44
    L39:
        r42 = "HIDE";
        goto L44
    L40:
        r42 = "REMOVE";
        goto L44
    L41:
        r42 = "REPLACE";
        goto L44
    L42:
        r42 = "ADD";
        goto L44
    L43:
        r42 = "NULL";
        goto L44
    L62:
        return;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder(128);
        r02.append("BackStackEntry{");
        r02.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3898r < 0) goto L6;
        r02.append(" #");
        r02.append(this.f3898r);
    L6:
        if (this.f3889h == null) goto L8;
        r02.append(" ");
        r02.append(this.f3889h);
    L8:
        r02.append("}");
        return r02.toString();
    }
}
