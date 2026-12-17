package r1;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.neartrack.familygps.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import s1.C1678d;

/* renamed from: r1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1644b {

    /* renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f15292c = null;

    /* renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f15293a;

    /* renamed from: b, reason: collision with root package name */
    public final C1643a f15294b;

    static {
        f15292c = new View.AccessibilityDelegate();
    }

    public C1644b() {
        this(f15292c);
    }

    public C.y a(View r32) {
        AccessibilityNodeProvider r33 = this.f15293a.getAccessibilityNodeProvider(r32);
        if (r33 != null) goto L5;
        return null;
    L5:
        return new C.y(r33, 21);
    }

    public void b(View r22, AccessibilityEvent r32) {
        this.f15293a.onInitializeAccessibilityEvent(r22, r32);
    }

    public void c(View r22, s1.i r32) {
        this.f15293a.onInitializeAccessibilityNodeInfo(r22, r32.f15443a);
    }

    public boolean d(View r52, int r6, Bundle r7) {
        List r02 = (List) r52.getTag(R.id.tag_accessibility_actions);
        if (r02 != null) goto L5;
        r02 = Collections.emptyList();
    L5:
        boolean r12 = false;
        int r22 = 0;
    L7:
        if (r22 >= r02.size()) goto L12;
        if (((AccessibilityNodeInfo.AccessibilityAction) ((C1678d) r02.get(r22)).f15440a).getId() == r6) goto L12;
        r22 = r22 + 1;
    L12:
        boolean r03 = this.f15293a.performAccessibilityAction(r52, r6, r7);
        if (r03 == false) goto L15;
        return r03;
    L15:
        if (r6 != R.id.accessibility_action_clickable_span) goto L43;
        if (r7 == null) goto L44;
        int r62 = r7.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray r72 = (SparseArray) r52.getTag(R.id.tag_accessibility_clickable_spans);
        if (r72 == null) goto L36;
        WeakReference r63 = (WeakReference) r72.get(r62);
        if (r63 == null) goto L36;
        ClickableSpan r64 = (ClickableSpan) r63.get();
        if (r64 == null) goto L36;
        CharSequence r73 = r52.createAccessibilityNodeInfo().getText();
        if ((r73 instanceof Spanned) == false) goto L26;
        ClickableSpan[] r74 = (ClickableSpan[]) ((Spanned) r73).getSpans(0, r73.length(), ClickableSpan.class);
    L27:
        int r04 = 0;
    L28:
        if (r74 == null) goto L36;
        if (r04 >= r74.length) goto L36;
        if (r64.equals(r74[r04]) == true) goto L33;
        r04 = r04 + 1;
        goto L28
    L33:
        r64.onClick(r52);
        r12 = true;
        goto L36
    L26:
        r74 = null;
    L36:
        return r12;
    L44:
        return r03;
    L43:
        return r03;
    }

    public C1644b(View.AccessibilityDelegate r12) {
        this.f15293a = r12;
        this.f15294b = new C1643a(this);
    }
}
