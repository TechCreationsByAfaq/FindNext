package s1;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import i.AbstractC1162k;
import l0.AbstractC1295x;
import r1.i0;
import r1.s0;

/* renamed from: s1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1678d {

    /* renamed from: c, reason: collision with root package name */
    public static final C1678d f15434c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final C1678d f15435d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C1678d f15436e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final C1678d f15437f = null;
    public static final C1678d g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final C1678d f15438h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final C1678d f15439i = null;
    public static final C1678d j = null;

    /* renamed from: a, reason: collision with root package name */
    public final Object f15440a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15441b;

    static {
        new C1678d(null, 1, null, null);
        new C1678d(null, 2, null, null);
        new C1678d(null, 4, null, null);
        new C1678d(null, 8, null, null);
        new C1678d(null, 16, null, null);
        new C1678d(null, 32, null, null);
        f15434c = new C1678d(null, 64, null, null);
        f15435d = new C1678d(null, 128, null, null);
        new C1678d(null, 256, null, l.class);
        new C1678d(null, 512, null, l.class);
        new C1678d(null, 1024, null, m.class);
        new C1678d(null, 2048, null, m.class);
        f15436e = new C1678d(null, 4096, null, null);
        f15437f = new C1678d(null, 8192, null, null);
        new C1678d(null, 16384, null, null);
        new C1678d(null, 32768, null, null);
        new C1678d(null, 65536, null, null);
        new C1678d(null, 131072, null, q.class);
        new C1678d(null, 262144, null, null);
        new C1678d(null, 524288, null, null);
        new C1678d(null, 1048576, null, null);
        new C1678d(null, 2097152, null, r.class);
        int r32 = Build.VERSION.SDK_INT;
        new C1678d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null);
        new C1678d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, o.class);
        g = new C1678d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null);
        f15438h = new C1678d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null);
        f15439i = new C1678d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null);
        j = new C1678d(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null);
        if (r32 < 29) goto L5;
        AccessibilityNodeInfo.AccessibilityAction r52 = i0.g();
    L6:
        new C1678d(r52, R.id.accessibilityActionPageUp, null, null);
        if (r32 < 29) goto L9;
        AccessibilityNodeInfo.AccessibilityAction r53 = i0.m();
    L10:
        new C1678d(r53, R.id.accessibilityActionPageDown, null, null);
        if (r32 < 29) goto L13;
        AccessibilityNodeInfo.AccessibilityAction r54 = i0.o();
    L14:
        new C1678d(r54, R.id.accessibilityActionPageLeft, null, null);
        if (r32 < 29) goto L17;
        AccessibilityNodeInfo.AccessibilityAction r42 = i0.p();
    L18:
        new C1678d(r42, R.id.accessibilityActionPageRight, null, null);
        new C1678d(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null);
        if (r32 < 24) goto L21;
        AccessibilityNodeInfo.AccessibilityAction r43 = AbstractC1162k.h();
    L22:
        new C1678d(r43, R.id.accessibilityActionSetProgress, null, p.class);
        if (r32 < 26) goto L25;
        AccessibilityNodeInfo.AccessibilityAction r44 = AbstractC1295x.c();
    L26:
        new C1678d(r44, R.id.accessibilityActionMoveWindow, null, n.class);
        if (r32 < 28) goto L29;
        AccessibilityNodeInfo.AccessibilityAction r55 = AbstractC1676b.a();
    L30:
        new C1678d(r55, R.id.accessibilityActionShowTooltip, null, null);
        if (r32 < 28) goto L33;
        AccessibilityNodeInfo.AccessibilityAction r45 = AbstractC1676b.d();
    L34:
        new C1678d(r45, R.id.accessibilityActionHideTooltip, null, null);
        if (r32 < 30) goto L37;
        AccessibilityNodeInfo.AccessibilityAction r56 = s0.c();
    L38:
        new C1678d(r56, R.id.accessibilityActionPressAndHold, null, null);
        if (r32 < 30) goto L41;
        AccessibilityNodeInfo.AccessibilityAction r46 = s0.f();
    L42:
        new C1678d(r46, R.id.accessibilityActionImeEnter, null, null);
        if (r32 < 32) goto L45;
        AccessibilityNodeInfo.AccessibilityAction r47 = AbstractC1677c.a();
    L46:
        new C1678d(r47, R.id.accessibilityActionDragStart, null, null);
        if (r32 < 32) goto L49;
        AccessibilityNodeInfo.AccessibilityAction r48 = AbstractC1677c.b();
    L50:
        new C1678d(r48, R.id.accessibilityActionDragDrop, null, null);
        if (r32 < 32) goto L53;
        AccessibilityNodeInfo.AccessibilityAction r22 = AbstractC1677c.c();
    L54:
        new C1678d(r22, R.id.accessibilityActionDragCancel, null, null);
        if (r32 < 33) goto L57;
        AccessibilityNodeInfo.AccessibilityAction r23 = I.i.j();
    L58:
        new C1678d(r23, R.id.accessibilityActionShowTextSuggestions, null, null);
        if (r32 < 34) goto L61;
        AccessibilityNodeInfo.AccessibilityAction r24 = g.a();
    L62:
        new C1678d(r24, R.id.accessibilityActionScrollInDirection, null, null);
        return;
    L61:
        r24 = null;
        goto L62
    L57:
        r23 = null;
        goto L58
    L53:
        r22 = null;
        goto L54
    L49:
        r48 = null;
        goto L50
    L45:
        r47 = null;
        goto L46
    L41:
        r46 = null;
        goto L42
    L37:
        r56 = null;
        goto L38
    L33:
        r45 = null;
        goto L34
    L29:
        r55 = null;
        goto L30
    L25:
        r44 = null;
        goto L26
    L21:
        r43 = null;
        goto L22
    L17:
        r42 = null;
        goto L18
    L13:
        r54 = null;
        goto L14
    L9:
        r53 = null;
        goto L10
    L5:
        r52 = null;
        goto L6
    }

    public C1678d(int r22, String r32) {
        this(null, r22, r32, null);
    }

    public final boolean equals(Object r32) {
        if (r32 != null) goto L6;
        return false;
    L6:
        if ((r32 instanceof C1678d) == true) goto L8;
        return false;
    L8:
        Object r33 = ((C1678d) r32).f15440a;
        Object r12 = this.f15440a;
        if (r12 != null) goto L13;
        if (r33 == null) goto L15;
        return false;
    L15:
        return true;
    L13:
        if (r12.equals(r33) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        Object r02 = this.f15440a;
        if (r02 != null) goto L7;
        return 0;
    L7:
        return r02.hashCode();
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("AccessibilityActionCompat: ");
        String r12 = i.c(this.f15441b);
        if (r12.equals("ACTION_UNKNOWN") == false) goto L7;
        Object r22 = this.f15440a;
        if (((AccessibilityNodeInfo.AccessibilityAction) r22).getLabel() == null) goto L7;
        r12 = ((AccessibilityNodeInfo.AccessibilityAction) r22).getLabel().toString();
    L7:
        r02.append(r12);
        return r02.toString();
    }

    public C1678d(Object r12, int r22, String r32, Class r42) {
        this.f15441b = r22;
        if (r12 != null) goto L5;
        this.f15440a = new AccessibilityNodeInfo.AccessibilityAction(r22, r32);
        return;
    L5:
        this.f15440a = r12;
    }
}
