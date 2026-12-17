package n;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import g1.AbstractC1126h;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import r1.P;
import r1.S;

/* loaded from: classes.dex */
public class l implements Menu {

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f13519y = null;

    /* renamed from: a, reason: collision with root package name */
    public final Context f13520a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f13521b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13522c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13523d;

    /* renamed from: e, reason: collision with root package name */
    public j f13524e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f13525f;
    public final ArrayList g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f13526h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f13527i;
    public final ArrayList j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f13528k;

    /* renamed from: l, reason: collision with root package name */
    public int f13529l;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f13530m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f13531n;

    /* renamed from: o, reason: collision with root package name */
    public View f13532o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f13533p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f13534q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f13535r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f13536s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f13537t;

    /* renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList f13538u;

    /* renamed from: v, reason: collision with root package name */
    public n f13539v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f13540w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f13541x;

    static {
        f13519y = new int[]{1, 4, 5, 3, 2, 0};
    }

    public l(Context r6) {
        boolean r02 = false;
        this.f13529l = 0;
        this.f13533p = false;
        this.f13534q = false;
        this.f13535r = false;
        this.f13536s = false;
        this.f13537t = new ArrayList();
        this.f13538u = new CopyOnWriteArrayList();
        this.f13540w = false;
        this.f13520a = r6;
        Resources r12 = r6.getResources();
        this.f13521b = r12;
        this.f13525f = new ArrayList();
        this.g = new ArrayList();
        this.f13526h = true;
        this.f13527i = new ArrayList();
        this.j = new ArrayList();
        this.f13528k = true;
        if (r12.getConfiguration().keyboard == 1) goto L15;
        ViewConfiguration r13 = ViewConfiguration.get(r6);
        Method r32 = S.f15279a;
        if (Build.VERSION.SDK_INT < 28) goto L7;
        boolean r62 = P.b(r13);
    L13:
        if (r62 == false) goto L15;
        r02 = true;
        goto L15
    L7:
        Resources r63 = r6.getResources();
        int r14 = r63.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
        if (r14 != 0) goto L10;
    L12:
        r62 = false;
        goto L13
    L10:
        if (r63.getBoolean(r14) == false) goto L12;
        r62 = true;
    L15:
        this.f13523d = r02;
    }

    public final n a(int r11, int r12, int r13, CharSequence r14) {
        int r02 = ((-65536) & r13) >> 16;
        if (r02 < 0) goto L16;
        if (r02 >= 6) goto L16;
        int r03 = (f13519y[r02] << 16) | (65535 & r13);
        n r15 = new n(this, r11, r12, r13, r03, r14, this.f13529l);
        ArrayList r112 = this.f13525f;
        int r122 = r112.size() - 1;
    L7:
        if (r122 < 0) goto L12;
        if (((n) r112.get(r122)).f13551d <= r03) goto L10;
        r122 = r122 - 1;
        goto L7
    L10:
        int r123 = r122 + 1;
    L13:
        r112.add(r123, r15);
        p(true);
        return r15;
    L12:
        r123 = 0;
    L16:
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence r22) {
        return a(0, 0, 0, r22);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int r8, int r9, int r10, ComponentName r11, Intent[] r12, Intent r13, int r14, MenuItem[] r15) {
        PackageManager r02 = this.f13520a.getPackageManager();
        int r16 = 0;
        List<ResolveInfo> r112 = r02.queryIntentActivityOptions(r11, r12, r13, 0);
        if (r112 == null) goto L5;
        int r22 = r112.size();
    L7:
        if ((r14 & 1) != 0) goto L9;
        removeGroup(r8);
    L9:
        if (r16 >= r22) goto L20;
        ResolveInfo r142 = r112.get(r16);
        int r42 = r142.specificIndex;
        if (r42 >= 0) goto L13;
        Intent r43 = r13;
    L14:
        Intent r32 = new Intent(r43);
        ActivityInfo r52 = r142.activityInfo;
        r32.setComponent(new ComponentName(r52.applicationInfo.packageName, r52.name));
        n r44 = a(r8, r9, r10, r142.loadLabel(r02));
        r44.setIcon(r142.loadIcon(r02));
        r44.g = r32;
        if (r15 == null) goto L19;
        int r143 = r142.specificIndex;
        if (r143 < 0) goto L19;
        r15[r143] = r44;
    L19:
        r16 = r16 + 1;
        goto L9
    L13:
        r43 = r12[r42];
        goto L14
    L20:
        return r22;
    L5:
        r22 = 0;
        goto L7
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence r22) {
        return addSubMenu(0, 0, 0, r22);
    }

    public final void b(y r32, Context r42) {
        this.f13538u.add(new WeakReference(r32));
        r32.g(r42, this);
        this.f13528k = true;
    }

    public final void c(boolean r52) {
        if (this.f13536s == false) goto L5;
        return;
    L5:
        this.f13536s = true;
        CopyOnWriteArrayList r02 = this.f13538u;
        Iterator r12 = r02.iterator();
    L7:
        if (r12.hasNext() == false) goto L12;
        WeakReference r22 = (WeakReference) r12.next();
        y r32 = (y) r22.get();
        if (r32 == null) goto L10;
        r32.b(this, r52);
        goto L7
    L10:
        r02.remove(r22);
        goto L7
    L12:
        this.f13536s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        n r02 = this.f13539v;
        if (r02 == null) goto L5;
        d(r02);
    L5:
        this.f13525f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f13531n = null;
        this.f13530m = null;
        this.f13532o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(n r6) {
        CopyOnWriteArrayList r02 = this.f13538u;
        boolean r22 = false;
        if (r02.isEmpty() == false) goto L5;
    L18:
        return r22;
    L5:
        if (this.f13539v != r6) goto L18;
        w();
        Iterator r12 = r02.iterator();
    L9:
        if (r12.hasNext() == false) goto L15;
        WeakReference r32 = (WeakReference) r12.next();
        y r42 = (y) r32.get();
        if (r42 == null) goto L12;
        r22 = r42.k(r6);
        if (r22 == false) goto L9;
    L12:
        r02.remove(r32);
    L15:
        v();
        if (r22 == false) goto L18;
        this.f13539v = null;
        goto L18
    }

    public boolean e(l r22, MenuItem r32) {
        j r02 = this.f13524e;
        if (r02 != null) goto L5;
    L7:
        return false;
    L5:
        if (r02.o(r22, r32) == false) goto L7;
        return true;
    }

    public boolean f(n r6) {
        CopyOnWriteArrayList r02 = this.f13538u;
        boolean r22 = false;
        if (r02.isEmpty() == false) goto L5;
        return false;
    L5:
        w();
        Iterator r12 = r02.iterator();
    L7:
        if (r12.hasNext() == false) goto L13;
        WeakReference r32 = (WeakReference) r12.next();
        y r42 = (y) r32.get();
        if (r42 == null) goto L10;
        r22 = r42.f(r6);
        if (r22 == false) goto L7;
    L10:
        r02.remove(r32);
    L13:
        v();
        if (r22 == false) goto L16;
        this.f13539v = r6;
    L16:
        return r22;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int r6) {
        ArrayList r02 = this.f13525f;
        int r12 = r02.size();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L13;
        n r32 = (n) r02.get(r22);
        if (r32.f13548a == r6) goto L6;
        if (r32.hasSubMenu() == false) goto L12;
        MenuItem r33 = r32.f13560o.findItem(r6);
        if (r33 == null) goto L12;
        return r33;
    L12:
        r22 = r22 + 1;
        goto L3
    L6:
        return r32;
    L13:
        return null;
    }

    public final n g(int r12, KeyEvent r13) {
        ArrayList r02 = this.f13537t;
        r02.clear();
        h(r02, r12, r13);
        if (r02.isEmpty() == false) goto L5;
        return null;
    L5:
        int r14 = r13.getMetaState();
        KeyCharacterMap.KeyData r32 = new KeyCharacterMap.KeyData();
        r13.getKeyData(r32);
        int r132 = r02.size();
        if (r132 == 1) goto L8;
        boolean r42 = n();
        int r6 = 0;
    L10:
        if (r6 >= r132) goto L30;
        n r7 = (n) r02.get(r6);
        if (r42 == false) goto L14;
        char r8 = r7.j;
    L15:
        char[] r9 = r32.meta;
        if (r8 != r9[0]) goto L20;
        if ((r14 & 2) != 0) goto L20;
    L28:
        return r7;
    L20:
        if (r8 == r9[2]) goto L22;
    L23:
        if (r42 == false) goto L29;
        if (r8 != '\b') goto L29;
        if (r12 == 67) goto L28;
    L29:
        r6 = r6 + 1;
        goto L10
    L22:
        if ((r14 & 2) != 0) goto L28;
    L14:
        r8 = r7.f13554h;
        goto L15
    L30:
        return null;
    L8:
        return (n) r02.get(0);
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int r22) {
        return (MenuItem) this.f13525f.get(r22);
    }

    public final void h(ArrayList r17, int r18, KeyEvent r19) {
        boolean r32 = n();
        int r42 = r19.getModifiers();
        KeyCharacterMap.KeyData r52 = new KeyCharacterMap.KeyData();
        if (r19.getKeyData(r52) == true) goto L6;
        if (r18 == 67) goto L6;
        return;
    L6:
        ArrayList r8 = this.f13525f;
        int r9 = r8.size();
        int r11 = 0;
    L7:
        if (r11 >= r9) goto L36;
        n r12 = (n) r8.get(r11);
        if (r12.hasSubMenu() == false) goto L11;
        r12.f13560o.h(r17, r18, r19);
    L11:
        if (r32 == false) goto L13;
        char r13 = r12.j;
    L14:
        if (r32 == false) goto L16;
        int r14 = r12.f13556k;
    L18:
        if ((r42 & 69647) != (r14 & 69647)) goto L35;
        if (r13 == 0) goto L35;
        char[] r7 = r52.meta;
        if (r13 == r7[0]) goto L33;
        if (r13 == r7[2]) goto L33;
        if (r32 == false) goto L35;
        if (r13 != '\b') goto L35;
        if (r18 != 67) goto L35;
    L33:
        if (r12.isEnabled() == false) goto L35;
        r17.add(r12);
    L35:
        r11 = r11 + 1;
        goto L7
    L16:
        r14 = r12.f13555i;
        goto L18
    L13:
        r13 = r12.f13554h;
        goto L14
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f13541x == false) goto L5;
        return true;
    L5:
        ArrayList r02 = this.f13525f;
        int r22 = r02.size();
        int r42 = 0;
    L6:
        if (r42 >= r22) goto L11;
        if (((n) r02.get(r42)).isVisible() == true) goto L9;
        r42 = r42 + 1;
        goto L6
    L9:
        return true;
    L11:
        return false;
    }

    public final void i() {
        ArrayList r02 = l();
        if (this.f13528k == true) goto L5;
        return;
    L5:
        CopyOnWriteArrayList r12 = this.f13538u;
        Iterator r22 = r12.iterator();
        boolean r42 = false;
    L7:
        if (r22.hasNext() == false) goto L12;
        WeakReference r52 = (WeakReference) r22.next();
        y r6 = (y) r52.get();
        if (r6 == null) goto L10;
        r42 = r42 | r6.i();
        goto L7
    L10:
        r12.remove(r52);
        goto L7
    L12:
        ArrayList r13 = this.f13527i;
        ArrayList r23 = this.j;
        if (r42 == false) goto L21;
        r13.clear();
        r23.clear();
        int r43 = r02.size();
        int r53 = 0;
    L15:
        if (r53 >= r43) goto L22;
        n r62 = (n) r02.get(r53);
        if (r62.f() == false) goto L19;
        r13.add(r62);
    L20:
        r53 = r53 + 1;
        goto L15
    L19:
        r23.add(r62);
    L22:
        this.f13528k = false;
        return;
    L21:
        r13.clear();
        r23.clear();
        r23.addAll(l());
        goto L22
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int r12, KeyEvent r22) {
        if (g(r12, r22) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList l() {
        boolean r02 = this.f13526h;
        ArrayList r12 = this.g;
        if (r02 == true) goto L5;
        return r12;
    L5:
        r12.clear();
        ArrayList r03 = this.f13525f;
        int r22 = r03.size();
        int r42 = 0;
    L6:
        if (r42 >= r22) goto L11;
        n r52 = (n) r03.get(r42);
        if (r52.isVisible() == false) goto L10;
        r12.add(r52);
    L10:
        r42 = r42 + 1;
        goto L6
    L11:
        this.f13526h = false;
        this.f13528k = true;
        return r12;
    }

    public boolean m() {
        return this.f13540w;
    }

    public boolean n() {
        return this.f13522c;
    }

    public boolean o() {
        return this.f13523d;
    }

    public final void p(boolean r42) {
        if (this.f13533p == true) goto L17;
        if (r42 == false) goto L6;
        this.f13526h = true;
        this.f13528k = true;
    L6:
        CopyOnWriteArrayList r43 = this.f13538u;
        if (r43.isEmpty() == true) goto L29;
        w();
        Iterator r02 = r43.iterator();
    L11:
        if (r02.hasNext() == false) goto L16;
        WeakReference r12 = (WeakReference) r02.next();
        y r22 = (y) r12.get();
        if (r22 == null) goto L14;
        r22.d();
        goto L11
    L14:
        r43.remove(r12);
        goto L11
    L16:
        v();
        return;
    L29:
        return;
    L17:
        this.f13534q = true;
        if (r42 == false) goto L28;
        this.f13535r = true;
        return;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int r22, int r32) {
        return q(findItem(r22), null, r32);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int r12, KeyEvent r22, int r32) {
        n r13 = g(r12, r22);
        if (r13 == null) goto L5;
        boolean r14 = q(r13, null, r32);
    L7:
        if ((r32 & 2) == 0) goto L9;
        c(true);
    L9:
        return r14;
    L5:
        r14 = false;
        goto L7
    }

    public final boolean q(MenuItem r7, y r8, int r9) {
        n r72 = (n) r7;
        boolean r02 = false;
        if (r72 != null) goto L5;
    L71:
        return false;
    L5:
        if (r72.isEnabled() == false) goto L71;
        MenuItem.OnMenuItemClickListener r12 = r72.f13561p;
        if (r12 != null) goto L10;
    L12:
        l r13 = r72.f13559n;
        if (r13.e(r13, r72) == true) goto L11;
        Intent r32 = r72.g;
        if (r32 != null) goto L72;
    L21:
        o r14 = r72.f13545A;
        if (r14 != null) goto L24;
    L26:
        boolean r15 = false;
    L27:
        o r33 = r72.f13545A;
        if (r33 != null) goto L30;
    L32:
        boolean r42 = false;
    L34:
        if (r72.e() == false) goto L39;
        r15 = r15 | r72.expandActionView();
        if (r15 == false) goto L70;
        c(true);
    L70:
        return r15;
    L39:
        if (r72.hasSubMenu() == true) goto L46;
        if (r42 == true) goto L46;
        if ((r9 & 1) != 0) goto L70;
        c(true);
    L46:
        if ((r9 & 4) != 0) goto L49;
        c(false);
    L49:
        if (r72.hasSubMenu() == true) goto L51;
        E r92 = new E(this.f13520a, this, r72);
        r72.f13560o = r92;
        r92.setHeaderTitle(r72.f13552e);
    L51:
        E r73 = r72.f13560o;
        if (r42 == false) goto L54;
        s r93 = r33.f13573b;
        r33.f13572a.onPrepareSubMenu(r73);
    L54:
        CopyOnWriteArrayList r94 = this.f13538u;
        if (r94.isEmpty() == true) goto L67;
        if (r8 == null) goto L59;
        r02 = r8.h(r73);
    L59:
        Iterator r82 = r94.iterator();
    L61:
        if (r82.hasNext() == false) goto L67;
        WeakReference r34 = (WeakReference) r82.next();
        y r43 = (y) r34.get();
        if (r43 == null) goto L64;
        if (r02 == true) goto L61;
        r02 = r43.h(r73);
        goto L61
    L64:
        r94.remove(r34);
    L67:
        r15 = r15 | r02;
        if (r15 == true) goto L70;
        c(true);
        goto L70
    L30:
        if (r33.f13572a.hasSubMenu() == false) goto L32;
        r42 = true;
        goto L34
    L24:
        if (r14.f13572a.onPerformDefaultAction() == false) goto L26;
    L72:
        r13.f13520a.startActivity(r32);     // Catch: ActivityNotFoundException -> L19
    L19:
        e = move-exception;
        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
    L11:
        r15 = true;
        goto L27
    L10:
        if (r12.onMenuItemClick(r72) == false) goto L12;
        goto L11
    }

    public final void r(y r52) {
        CopyOnWriteArrayList r02 = this.f13538u;
        Iterator r12 = r02.iterator();
    L4:
        if (r12.hasNext() == false) goto L9;
        WeakReference r22 = (WeakReference) r12.next();
        y r32 = (y) r22.get();
        if (r32 == null) goto L8;
        if (r32 != r52) goto L4;
    L8:
        r02.remove(r22);
        goto L4
    }

    @Override // android.view.Menu
    public final void removeGroup(int r7) {
        ArrayList r02 = this.f13525f;
        int r12 = r02.size();
        int r22 = 0;
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L8;
        if (((n) r02.get(r32)).f13549b == r7) goto L9;
        r32 = r32 + 1;
    L9:
        if (r32 < 0) goto L30;
        int r13 = r02.size() - r32;
    L11:
        int r42 = r22 + 1;
        if (r22 >= r13) goto L21;
        if (((n) r02.get(r32)).f13549b != r7) goto L21;
        if (r32 < 0) goto L20;
        ArrayList r23 = this.f13525f;
        if (r32 >= r23.size()) goto L20;
        r23.remove(r32);
    L20:
        r22 = r42;
    L21:
        p(true);
        return;
    L30:
        return;
    L8:
        r32 = -1;
        goto L9
    }

    @Override // android.view.Menu
    public final void removeItem(int r52) {
        ArrayList r02 = this.f13525f;
        int r12 = r02.size();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L8;
        if (((n) r02.get(r22)).f13548a == r52) goto L9;
        r22 = r22 + 1;
    L9:
        if (r22 < 0) goto L17;
        ArrayList r53 = this.f13525f;
        if (r22 >= r53.size()) goto L18;
        r53.remove(r22);
        p(true);
        return;
    L18:
        return;
    L17:
        return;
    L8:
        r22 = -1;
        goto L9
    }

    public final void s(Bundle r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        SparseArray<Parcelable> r02 = r8.getSparseParcelableArray(j());
        int r12 = this.f13525f.size();
        int r22 = 0;
    L5:
        if (r22 >= r12) goto L15;
        MenuItem r32 = getItem(r22);
        View r42 = r32.getActionView();
        if (r42 == null) goto L12;
        if (r42.getId() == (-1)) goto L12;
        r42.restoreHierarchyState(r02);
    L12:
        if (r32.hasSubMenu() == false) goto L14;
        ((E) r32.getSubMenu()).s(r8);
    L14:
        r22 = r22 + 1;
        goto L5
    L15:
        int r82 = r8.getInt("android:menu:expandedactionview");
        if (r82 <= 0) goto L24;
        MenuItem r83 = findItem(r82);
        if (r83 == null) goto L25;
        r83.expandActionView();
        return;
    L25:
        return;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int r8, boolean r9, boolean r10) {
        ArrayList r02 = this.f13525f;
        int r12 = r02.size();
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L12;
        n r42 = (n) r02.get(r32);
        if (r42.f13549b != r8) goto L11;
        int r52 = r42.f13569x & (-5);
        if (r10 == false) goto L9;
        int r6 = 4;
    L10:
        r42.f13569x = r52 | r6;
        r42.setCheckable(r9);
        goto L11
    L9:
        r6 = 0;
    L11:
        r32 = r32 + 1;
        goto L3
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean r12) {
        this.f13540w = r12;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int r6, boolean r7) {
        ArrayList r02 = this.f13525f;
        int r12 = r02.size();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L8;
        n r32 = (n) r02.get(r22);
        if (r32.f13549b != r6) goto L7;
        r32.setEnabled(r7);
    L7:
        r22 = r22 + 1;
        goto L3
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int r11, boolean r12) {
        ArrayList r02 = this.f13525f;
        int r13 = r02.size();
        int r32 = 0;
        boolean r42 = false;
    L4:
        if (r32 >= r13) goto L15;
        n r6 = (n) r02.get(r32);
        if (r6.f13549b != r11) goto L14;
        int r7 = r6.f13569x;
        int r8 = r7 & (-9);
        if (r12 == false) goto L10;
        int r9 = 0;
    L11:
        int r82 = r8 | r9;
        r6.f13569x = r82;
        if (r7 == r82) goto L14;
        r42 = true;
        goto L14
    L10:
        r9 = 8;
    L14:
        r32 = r32 + 1;
        goto L4
    L15:
        if (r42 == false) goto L22;
        p(true);
        return;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean r12) {
        this.f13522c = r12;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f13525f.size();
    }

    public final void t(Bundle r8) {
        int r02 = this.f13525f.size();
        SparseArray<? extends Parcelable> r12 = null;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L17;
        MenuItem r32 = getItem(r22);
        View r42 = r32.getActionView();
        if (r42 == null) goto L14;
        if (r42.getId() == (-1)) goto L14;
        if (r12 != null) goto L10;
        r12 = new SparseArray();
    L10:
        r42.saveHierarchyState(r12);
        if (r32.isActionViewExpanded() == false) goto L14;
        r8.putInt("android:menu:expandedactionview", r32.getItemId());
    L14:
        if (r32.hasSubMenu() == false) goto L16;
        ((E) r32.getSubMenu()).t(r8);
    L16:
        r22 = r22 + 1;
        goto L3
    L17:
        if (r12 == null) goto L23;
        r8.putSparseParcelableArray(j(), r12);
        return;
    }

    public final void u(int r22, CharSequence r32, int r42, Drawable r52, View r6) {
        if (r6 == null) goto L5;
        this.f13532o = r6;
        this.f13530m = null;
        this.f13531n = null;
    L14:
        p(false);
        return;
    L5:
        if (r22 <= 0) goto L7;
        this.f13530m = this.f13521b.getText(r22);
    L9:
        if (r42 <= 0) goto L11;
        this.f13531n = AbstractC1126h.getDrawable(this.f13520a, r42);
    L13:
        this.f13532o = null;
        goto L14
    L11:
        if (r52 == null) goto L13;
        this.f13531n = r52;
        goto L13
    L7:
        if (r32 == null) goto L9;
        this.f13530m = r32;
        goto L9
    }

    public final void v() {
        this.f13533p = false;
        if (this.f13534q == false) goto L6;
        this.f13534q = false;
        p(this.f13535r);
        return;
    }

    public final void w() {
        if (this.f13533p == true) goto L6;
        this.f13533p = true;
        this.f13534q = false;
        this.f13535r = false;
        return;
    }

    @Override // android.view.Menu
    public final MenuItem add(int r22) {
        return a(0, 0, 0, this.f13521b.getString(r22));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int r22) {
        return addSubMenu(0, 0, 0, this.f13521b.getString(r22));
    }

    @Override // android.view.Menu
    public final MenuItem add(int r12, int r22, int r32, CharSequence r42) {
        return a(r12, r22, r32, r42);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int r12, int r22, int r32, CharSequence r42) {
        n r13 = a(r12, r22, r32, r42);
        E r23 = new E(this.f13520a, this, r13);
        r13.f13560o = r23;
        r23.setHeaderTitle(r13.f13552e);
        return r23;
    }

    @Override // android.view.Menu
    public final MenuItem add(int r22, int r32, int r42, int r52) {
        return a(r22, r32, r42, this.f13521b.getString(r52));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int r22, int r32, int r42, int r52) {
        return addSubMenu(r22, r32, r42, this.f13521b.getString(r52));
    }

    public l k() {
        return this;
    }
}
