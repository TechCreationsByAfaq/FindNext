package m;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import g1.AbstractC1126h;
import h.AbstractC1133a;
import java.io.IOException;
import n.o;
import o.AbstractC1463p0;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class h extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    public static final Class[] f13305e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f13306f = null;

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f13307a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f13308b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f13309c;

    /* renamed from: d, reason: collision with root package name */
    public Object f13310d;

    static {
        Class[] r02 = {Context.class};
        f13305e = r02;
        f13306f = r02;
    }

    public h(Context r32) {
        super(r32);
        this.f13309c = r32;
        Object[] r02 = {r32};
        this.f13307a = r02;
        this.f13308b = r02;
    }

    public static Object a(Object r12) {
        if ((r12 instanceof Activity) == false) goto L6;
        return r12;
    L6:
        if ((r12 instanceof ContextWrapper) == true) goto L8;
        return r12;
    L8:
        return a(((ContextWrapper) r12).getBaseContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v60 */
    public final void b(XmlResourceParser r17, AttributeSet r18, Menu r19) {
        g r22 = new g(this, r19);
        int r32 = r17.getEventType();
    L3:
        ?? r42 = 1;
        int r6 = 2;
        if (r32 == 2) goto L5;
        r32 = r17.next();
        if (r32 != 1) goto L3;
    L12:
        boolean r9 = false;
        boolean r10 = false;
        String r11 = null;
    L13:
        if (r9 == true) goto L97;
        if (r32 == r42) goto L96;
        if (r32 == r6) goto L41;
        if (r32 == 3) goto L19;
    L18:
        boolean r62 = r42;
    L94:
        r32 = r17.next();
        r42 = r62;
        r6 = 2;
        r10 = r10;
        goto L13
    L19:
        String r33 = r17.getName();
        if (r10 == false) goto L25;
        if (r33.equals(r11) == false) goto L25;
        r62 = r42;
        r10 = false;
        r11 = null;
    L25:
        if (r33.equals("group") == false) goto L28;
        r22.f13282b = 0;
        r22.f13283c = 0;
        r22.f13284d = 0;
        r22.f13285e = 0;
        r22.f13286f = r42;
        r22.g = r42;
        goto L18
    L28:
        if (r33.equals("item") == false) goto L38;
        if (r22.f13287h == true) goto L18;
        o r34 = r22.f13304z;
        if (r34 != null) goto L34;
    L36:
        r22.f13287h = r42;
        r22.b(r22.f13281a.add(r22.f13282b, r22.f13288i, r22.j, r22.f13289k));
        goto L18
    L34:
        if (r34.f13572a.hasSubMenu() == false) goto L36;
        r22.f13287h = r42;
        r22.b(r22.f13281a.addSubMenu(r22.f13282b, r22.f13288i, r22.j, r22.f13289k).getItem());
        goto L18
    L38:
        if (r33.equals("menu") == false) goto L18;
        r62 = r42;
        r9 = r62;
        goto L94
    L41:
        if (r10 == true) goto L18;
        String r35 = r17.getName();
        boolean r13 = r35.equals("group");
        h r63 = r22.f13280E;
        if (r13 == false) goto L47;
        TypedArray r36 = r63.f13309c.obtainStyledAttributes(r18, AbstractC1133a.f12218p);
        r22.f13282b = r36.getResourceId(r42, 0);
        r22.f13283c = r36.getInt(3, 0);
        r22.f13284d = r36.getInt(4, 0);
        r22.f13285e = r36.getInt(5, 0);
        r22.f13286f = r36.getBoolean(2, r42);
        r22.g = r36.getBoolean(0, r42);
        r36.recycle();
        goto L18
    L47:
        if (r35.equals("item") == false) goto L91;
        Context r37 = r63.f13309c;
        TypedArray r12 = r37.obtainStyledAttributes(r18, AbstractC1133a.f12219q);
        r22.f13288i = r12.getResourceId(2, 0);
        r22.j = (r12.getInt(5, r22.f13283c) & (-65536)) | (r12.getInt(6, r22.f13284d) & 65535);
        r22.f13289k = r12.getText(7);
        r22.f13290l = r12.getText(8);
        r22.f13291m = r12.getResourceId(0, 0);
        String r43 = r12.getString(9);
        if (r43 != null) goto L51;
        char r44 = 0;
    L52:
        r22.f13292n = r44;
        r22.f13293o = r12.getInt(16, 4096);
        String r45 = r12.getString(10);
        if (r45 != null) goto L55;
        char r46 = 0;
    L56:
        r22.f13294p = r46;
        r22.f13295q = r12.getInt(20, 4096);
        if (r12.hasValue(11) == false) goto L59;
        r22.f13296r = r12.getBoolean(11, false) ? 1 : 0;
    L60:
        r22.f13297s = r12.getBoolean(3, false);
        r22.f13298t = r12.getBoolean(4, r22.f13286f);
        r22.f13299u = r12.getBoolean(1, r22.g);
        r22.f13300v = r12.getInt(21, -1);
        r22.f13303y = r12.getString(12);
        r22.f13301w = r12.getResourceId(13, 0);
        r22.f13302x = r12.getString(15);
        String r47 = r12.getString(14);
        if (r47 == null) goto L63;
        boolean r132 = true;
    L64:
        if (r132 == true) goto L66;
    L70:
        if (r132 == false) goto L72;
        Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
    L72:
        r22.f13304z = null;
    L73:
        r22.f13276A = r12.getText(17);
        r22.f13277B = r12.getText(22);
        if (r12.hasValue(19) == false) goto L76;
        r22.f13279D = AbstractC1463p0.b(r12.getInt(19, -1), r22.f13279D);
    L78:
        if (r12.hasValue(18) == true) goto L80;
        r22.f13278C = null;
    L89:
        r12.recycle();
        r22.f13287h = false;
        r62 = true;
        goto L94
    L80:
        if (r12.hasValue(18) == false) goto L86;
        int r64 = r12.getResourceId(18, 0);
        if (r64 == 0) goto L86;
        ColorStateList r38 = AbstractC1126h.getColorStateList(r37, r64);
        if (r38 == null) goto L86;
    L87:
        r22.f13278C = r38;
    L86:
        r38 = r12.getColorStateList(18);
        goto L87
    L76:
        r22.f13279D = null;
        goto L78
    L66:
        if (r22.f13301w != 0) goto L70;
        if (r22.f13302x != null) goto L70;
        r22.f13304z = (o) r22.a(r47, f13306f, r63.f13308b);
        goto L73
    L63:
        r132 = false;
        goto L64
    L59:
        r22.f13296r = r22.f13285e;
        goto L60
    L55:
        r46 = r45.charAt(0);
        goto L56
    L51:
        r44 = r43.charAt(0);
        goto L52
    L91:
        if (r35.equals("menu") == false) goto L93;
        r62 = true;
        r22.f13287h = true;
        SubMenu r39 = r22.f13281a.addSubMenu(r22.f13282b, r22.f13288i, r22.j, r22.f13289k);
        r22.b(r39.getItem());
        b(r17, r18, r39);
        goto L94
    L93:
        r62 = true;
        r11 = r35;
        r10 = true;
        goto L94
    L96:
        throw new RuntimeException("Unexpected end of document");
    L97:
        return;
    L5:
        String r310 = r17.getName();
        if (r310.equals("menu") == false) goto L9;
        r32 = r17.next();
        goto L12
    L9:
        throw new RuntimeException("Expecting menu, got ".concat(r310));
    }

    @Override // android.view.MenuInflater
    public final void inflate(int r42, Menu r52) {
        if ((r52 instanceof n.l) == true) goto L6;
        super.inflate(r42, r52);
        return;
    L6:
        XmlResourceParser r12 = null;
        r12 = this.f13309c.getResources().getLayout(r42);     // Catch: Throwable -> L10 IOException -> L12 XmlPullParserException -> L14
        b(r12, Xml.asAttributeSet(r12), r52);     // Catch: Throwable -> L10 IOException -> L12 XmlPullParserException -> L14
        r12.close();
        return;
    L10:
        th = move-exception;
        if (r12 == null) goto L22;
        r12.close();
    L22:
        throw th;
    L12:
        e = move-exception;
        throw new InflateException("Error inflating menu XML", e);     // Catch: Throwable -> L10
    L14:
        e = move-exception;
        throw new InflateException("Error inflating menu XML", e);     // Catch: Throwable -> L10
    }
}
