package s1;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import i.AbstractC1162k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static int f15442d;

    /* renamed from: a, reason: collision with root package name */
    public final AccessibilityNodeInfo f15443a;

    /* renamed from: b, reason: collision with root package name */
    public int f15444b;

    /* renamed from: c, reason: collision with root package name */
    public int f15445c;

    public i(AccessibilityNodeInfo r12, int r22) {
        this.f15444b = -1;
        this.f15445c = -1;
        this.f15443a = r12;
    }

    public static String c(int r12) {
        if (r12 != 1) goto L5;
        return "ACTION_FOCUS";
    L5:
        if (r12 == 2) goto L92;
        switch(r12) {
            case 4: goto L90;
            case 8: goto L88;
            case 16: goto L86;
            case 32: goto L84;
            case 64: goto L82;
            case 128: goto L80;
            case 256: goto L78;
            case 512: goto L76;
            case 1024: goto L74;
            case 2048: goto L72;
            case 4096: goto L70;
            case 8192: goto L68;
            case 16384: goto L66;
            case 32768: goto L64;
            case 65536: goto L62;
            case 131072: goto L60;
            case 262144: goto L58;
            case 524288: goto L56;
            case 2097152: goto L54;
            case 16908354: goto L52;
            case 16908382: goto L50;
            default: goto L7;
        };
    L7:
        switch(r12) {
            case 16908342: goto L48;
            case 16908343: goto L46;
            case 16908344: goto L44;
            case 16908345: goto L42;
            case 16908346: goto L40;
            case 16908347: goto L38;
            case 16908348: goto L36;
            case 16908349: goto L34;
            default: goto L8;
        };
    L8:
        switch(r12) {
            case 16908356: goto L32;
            case 16908357: goto L30;
            case 16908358: goto L28;
            case 16908359: goto L26;
            case 16908360: goto L24;
            case 16908361: goto L22;
            case 16908362: goto L20;
            default: goto L9;
        };
    L9:
        switch(r12) {
            case 16908372: goto L18;
            case 16908373: goto L16;
            case 16908374: goto L14;
            case 16908375: goto L12;
            default: goto L10;
        };
    L10:
        return "ACTION_UNKNOWN";
    L12:
        return "ACTION_DRAG_CANCEL";
    L14:
        return "ACTION_DRAG_DROP";
    L16:
        return "ACTION_DRAG_START";
    L18:
        return "ACTION_IME_ENTER";
    L20:
        return "ACTION_PRESS_AND_HOLD";
    L22:
        return "ACTION_PAGE_RIGHT";
    L24:
        return "ACTION_PAGE_LEFT";
    L26:
        return "ACTION_PAGE_DOWN";
    L28:
        return "ACTION_PAGE_UP";
    L30:
        return "ACTION_HIDE_TOOLTIP";
    L32:
        return "ACTION_SHOW_TOOLTIP";
    L34:
        return "ACTION_SET_PROGRESS";
    L36:
        return "ACTION_CONTEXT_CLICK";
    L38:
        return "ACTION_SCROLL_RIGHT";
    L40:
        return "ACTION_SCROLL_DOWN";
    L42:
        return "ACTION_SCROLL_LEFT";
    L44:
        return "ACTION_SCROLL_UP";
    L46:
        return "ACTION_SCROLL_TO_POSITION";
    L48:
        return "ACTION_SHOW_ON_SCREEN";
    L50:
        return "ACTION_SCROLL_IN_DIRECTION";
    L52:
        return "ACTION_MOVE_WINDOW";
    L54:
        return "ACTION_SET_TEXT";
    L56:
        return "ACTION_COLLAPSE";
    L58:
        return "ACTION_EXPAND";
    L60:
        return "ACTION_SET_SELECTION";
    L62:
        return "ACTION_CUT";
    L64:
        return "ACTION_PASTE";
    L66:
        return "ACTION_COPY";
    L68:
        return "ACTION_SCROLL_BACKWARD";
    L70:
        return "ACTION_SCROLL_FORWARD";
    L72:
        return "ACTION_PREVIOUS_HTML_ELEMENT";
    L74:
        return "ACTION_NEXT_HTML_ELEMENT";
    L76:
        return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
    L78:
        return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
    L80:
        return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
    L82:
        return "ACTION_ACCESSIBILITY_FOCUS";
    L84:
        return "ACTION_LONG_CLICK";
    L86:
        return "ACTION_CLICK";
    L88:
        return "ACTION_CLEAR_SELECTION";
    L90:
        return "ACTION_SELECT";
    L92:
        return "ACTION_CLEAR_FOCUS";
    }

    public final void a(C1678d r22) {
        AccessibilityNodeInfo.AccessibilityAction r23 = (AccessibilityNodeInfo.AccessibilityAction) r22.f15440a;
        this.f15443a.addAction(r23);
    }

    public final ArrayList b(String r32) {
        AccessibilityNodeInfo r02 = this.f15443a;
        ArrayList<Integer> r12 = r02.getExtras().getIntegerArrayList(r32);
        if (r12 != null) goto L6;
        ArrayList<Integer> r13 = new ArrayList();
        r02.getExtras().putIntegerArrayList(r32, r13);
        return r13;
    L6:
        return r12;
    }

    public final boolean d(int r42) {
        Bundle r02 = this.f15443a.getExtras();
        if (r02 != null) goto L6;
        return false;
    L6:
        if ((r02.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & r42) != r42) goto L9;
        return true;
    L9:
        return false;
    }

    public final CharSequence e() {
        boolean r12 = b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
        AccessibilityNodeInfo r22 = this.f15443a;
        if (r12 == true) goto L10;
        ArrayList r02 = b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        ArrayList r13 = b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        ArrayList r32 = b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        ArrayList r42 = b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        int r8 = 0;
        SpannableString r52 = new SpannableString(TextUtils.substring(r22.getText(), 0, r22.getText().length()));
    L6:
        if (r8 >= r02.size()) goto L8;
        r52.setSpan(new C1675a(((Integer) r42.get(r8)).intValue(), this, r22.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) r02.get(r8)).intValue(), ((Integer) r13.get(r8)).intValue(), ((Integer) r32.get(r8)).intValue());
        r8 = r8 + 1;
        goto L6
    L8:
        return r52;
    L10:
        return r22.getText();
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L9;
        return false;
    L9:
        if ((r52 instanceof i) == true) goto L11;
        return false;
    L11:
        i r53 = (i) r52;
        AccessibilityNodeInfo r22 = r53.f15443a;
        AccessibilityNodeInfo r32 = this.f15443a;
        if (r32 != null) goto L16;
        if (r22 == null) goto L19;
        return false;
    L19:
        if (this.f15445c == r53.f15445c) goto L22;
        return false;
    L22:
        if (this.f15444b == r53.f15444b) goto L24;
        return false;
    L24:
        return true;
    L16:
        if (r32.equals(r22) == true) goto L19;
        return false;
    }

    public final void f(String r22) {
        this.f15443a.setClassName(r22);
    }

    public final int hashCode() {
        AccessibilityNodeInfo r02 = this.f15443a;
        if (r02 != null) goto L6;
        return 0;
    L6:
        return r02.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.ArrayList] */
    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(super.toString());
        Rect r12 = new Rect();
        AccessibilityNodeInfo r22 = this.f15443a;
        r22.getBoundsInParent(r12);
        r02.append("; boundsInParent: " + r12);
        r22.getBoundsInScreen(r12);
        r02.append("; boundsInScreen: " + r12);
        int r32 = Build.VERSION.SDK_INT;
        if (r32 < 34) goto L5;
        g.b(r22, r12);
    L8:
        r02.append("; boundsInWindow: " + r12);
        r02.append("; packageName: ");
        r02.append(r22.getPackageName());
        r02.append("; className: ");
        r02.append(r22.getClassName());
        r02.append("; text: ");
        r02.append(e());
        r02.append("; error: ");
        r02.append(r22.getError());
        r02.append("; maxTextLength: ");
        r02.append(r22.getMaxTextLength());
        r02.append("; stateDescription: ");
        if (r32 < 30) goto L11;
        CharSequence r13 = AbstractC1679e.b(r22);
    L12:
        r02.append(r13);
        r02.append("; contentDescription: ");
        r02.append(r22.getContentDescription());
        r02.append("; tooltipText: ");
        if (r32 < 28) goto L15;
        CharSequence r14 = AbstractC1676b.b(r22);
    L16:
        r02.append(r14);
        r02.append("; viewIdResName: ");
        r02.append(r22.getViewIdResourceName());
        r02.append("; uniqueId: ");
        if (r32 < 33) goto L19;
        String r52 = AbstractC1680f.g(r22);
    L20:
        r02.append(r52);
        r02.append("; checkable: ");
        r02.append(r22.isCheckable());
        r02.append("; checked: ");
        r02.append(r22.isChecked());
        r02.append("; focusable: ");
        r02.append(r22.isFocusable());
        r02.append("; focused: ");
        r02.append(r22.isFocused());
        r02.append("; selected: ");
        r02.append(r22.isSelected());
        r02.append("; clickable: ");
        r02.append(r22.isClickable());
        r02.append("; longClickable: ");
        r02.append(r22.isLongClickable());
        r02.append("; contextClickable: ");
        r02.append(r22.isContextClickable());
        r02.append("; enabled: ");
        r02.append(r22.isEnabled());
        r02.append("; password: ");
        r02.append(r22.isPassword());
        r02.append("; scrollable: " + r22.isScrollable());
        r02.append("; containerTitle: ");
        if (r32 < 34) goto L23;
        CharSequence r53 = g.c(r22);
    L24:
        r02.append(r53);
        r02.append("; granularScrollingSupported: ");
        r02.append(d(67108864));
        r02.append("; importantForAccessibility: ");
        if (r32 < 24) goto L27;
        boolean r54 = AbstractC1162k.p(r22);
    L28:
        r02.append(r54);
        r02.append("; visible: ");
        r02.append(r22.isVisibleToUser());
        r02.append("; isTextSelectable: ");
        if (r32 < 33) goto L31;
        boolean r15 = AbstractC1680f.h(r22);
    L32:
        r02.append(r15);
        r02.append("; accessibilityDataSensitive: ");
        if (r32 < 34) goto L35;
        boolean r16 = g.f(r22);
    L36:
        r02.append(r16);
        r02.append("; [");
        List<AccessibilityNodeInfo.AccessibilityAction> r17 = r22.getActionList();
        int r23 = 0;
        if (r17 == null) goto L41;
        ?? r33 = new ArrayList();
        int r42 = r17.size();
        int r55 = 0;
    L39:
        if (r55 >= r42) goto L43;
        r33.add(new C1678d(r17.get(r55), 0, null, null));
        r55 = r55 + 1;
    L43:
        if (r23 >= r33.size()) goto L53;
        C1678d r18 = (C1678d) r33.get(r23);
        String r43 = c(((AccessibilityNodeInfo.AccessibilityAction) r18.f15440a).getId());
        if (r43.equals("ACTION_UNKNOWN") == false) goto L49;
        Object r19 = r18.f15440a;
        if (((AccessibilityNodeInfo.AccessibilityAction) r19).getLabel() == null) goto L49;
        r43 = ((AccessibilityNodeInfo.AccessibilityAction) r19).getLabel().toString();
    L49:
        r02.append(r43);
        if (r23 == (r33.size() - 1)) goto L52;
        r02.append(", ");
    L52:
        r23 = r23 + 1;
        goto L43
    L53:
        r02.append("]");
        return r02.toString();
    L41:
        r33 = Collections.emptyList();
        goto L43
    L35:
        r16 = d(64);
        goto L36
    L31:
        r15 = d(8388608);
        goto L32
    L27:
        r54 = true;
        goto L28
    L23:
        r53 = r22.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
        goto L24
    L19:
        r52 = r22.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
        goto L20
    L15:
        r14 = r22.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
        goto L16
    L11:
        r13 = r22.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
        goto L12
    L5:
        Rect r56 = (Rect) r22.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (r56 == null) goto L8;
        r12.set(r56.left, r56.top, r56.right, r56.bottom);
        goto L8
    }

    public i(AccessibilityNodeInfo r22) {
        this.f15444b = -1;
        this.f15445c = -1;
        this.f15443a = r22;
    }
}
