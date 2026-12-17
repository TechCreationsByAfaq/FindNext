package r1;

import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.neartrack.familygps.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import s1.AbstractC1676b;
import s1.AbstractC1679e;
import s1.C1678d;

/* renamed from: r1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1643a extends View.AccessibilityDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final C1644b f15289a;

    public C1643a(C1644b r12) {
        this.f15289a = r12;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean dispatchPopulateAccessibilityEvent(View r22, AccessibilityEvent r32) {
        return this.f15289a.f15293a.dispatchPopulateAccessibilityEvent(r22, r32);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View r22) {
        C.y r23 = this.f15289a.a(r22);
        if (r23 != null) goto L7;
        return null;
    L7:
        return (AccessibilityNodeProvider) r23.f877b;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityEvent(View r22, AccessibilityEvent r32) {
        this.f15289a.b(r22, r32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View r18, AccessibilityNodeInfo r19) {
        int r22 = 1;
        s1.i r32 = new s1.i(r19);
        WeakHashMap r42 = N.f15274a;
        if (Build.VERSION.SDK_INT < 28) goto L5;
        Object r43 = Boolean.valueOf(G.d(r18));
    L9:
        Boolean r44 = (Boolean) r43;
        int r8 = 0;
        if (r44 != null) goto L12;
    L14:
        boolean r45 = 0;
    L15:
        int r9 = Build.VERSION.SDK_INT;
        if (r9 < 28) goto L18;
        G2.d.u(r19, r45);
    L22:
        if (Build.VERSION.SDK_INT < 28) goto L24;
        Object r46 = Boolean.valueOf(G.c(r18));
    L28:
        Boolean r47 = (Boolean) r46;
        if (r47 != null) goto L31;
    L33:
        boolean r48 = false;
    L34:
        if (r9 < 28) goto L36;
        AbstractC1676b.c(r19, r48);
    L44:
        if (r9 < 28) goto L46;
        Object r52 = G.b(r18);
    L50:
        CharSequence r53 = (CharSequence) r52;
        if (r9 < 28) goto L53;
        G2.d.t(r19, r53);
    L55:
        if (r9 < 30) goto L57;
        Object r49 = I.b(r18);
    L61:
        CharSequence r410 = (CharSequence) r49;
        if (r9 < 30) goto L65;
        AbstractC1679e.c(r19, r410);
    L66:
        this.f15289a.c(r18, r32);
        CharSequence r54 = r19.getText();
        if (r9 >= 26) goto L103;
        r19.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        r19.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        r19.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        r19.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SparseArray r13 = (SparseArray) r18.getTag(R.id.tag_accessibility_clickable_spans);
        if (r13 == null) goto L82;
        ArrayList r14 = new ArrayList();
        int r15 = 0;
    L72:
        if (r15 >= r13.size()) goto L77;
        if (((WeakReference) r13.valueAt(r15)).get() != null) goto L76;
        r14.add(Integer.valueOf(r15));
    L76:
        r15 = r15 + 1;
        goto L72
    L77:
        int r6 = 0;
    L79:
        if (r6 >= r14.size()) goto L82;
        r13.remove(((Integer) r14.get(r6)).intValue());
        r6 = r6 + 1;
    L82:
        if ((r54 instanceof Spanned) == false) goto L84;
        ClickableSpan[] r62 = (ClickableSpan[]) ((Spanned) r54).getSpans(0, r54.length(), ClickableSpan.class);
    L85:
        if (r62 == null) goto L103;
        if (r62.length <= 0) goto L103;
        r19.getExtras().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", R.id.accessibility_action_clickable_span);
        SparseArray r12 = (SparseArray) r18.getTag(R.id.tag_accessibility_clickable_spans);
        if (r12 != null) goto L91;
        r12 = new SparseArray();
        r18.setTag(R.id.tag_accessibility_clickable_spans, r12);
    L91:
        int r7 = 0;
    L93:
        if (r7 >= r62.length) goto L103;
        ClickableSpan r132 = r62[r7];
        int r142 = r8;
    L96:
        if (r142 >= r12.size()) goto L101;
        if (r132.equals((ClickableSpan) ((WeakReference) r12.valueAt(r142)).get()) == true) goto L99;
        r142 = r142 + r22;
        goto L96
    L99:
        int r133 = r12.keyAt(r142);
    L102:
        r12.put(r133, new WeakReference(r62[r7]));
        ClickableSpan r143 = r62[r7];
        Spanned r152 = (Spanned) r54;
        r32.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(r152.getSpanStart(r143)));
        r32.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(r152.getSpanEnd(r143)));
        r32.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(r152.getSpanFlags(r143)));
        r32.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(r133));
        r22 = 1;
        r7 = r7 + 1;
        r8 = 0;
        goto L93
    L101:
        r133 = s1.i.f15442d;
        s1.i.f15442d = r133 + 1;
        goto L102
    L84:
        r62 = null;
    L103:
        List r02 = (List) r18.getTag(R.id.tag_accessibility_actions);
        if (r02 != null) goto L106;
        r02 = Collections.emptyList();
    L106:
        int r82 = 0;
    L108:
        if (r82 >= r02.size()) goto L110;
        r32.a((C1678d) r02.get(r82));
        r82 = r82 + 1;
        goto L108
    L110:
        return;
    L65:
        r19.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", r410);
        goto L66
    L57:
        Object r72 = r18.getTag(R.id.tag_state_description);
        if (CharSequence.class.isInstance(r72) == false) goto L60;
        r49 = r72;
        goto L61
    L60:
        r49 = null;
        goto L61
    L53:
        r19.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", r53);
        goto L55
    L46:
        r52 = r18.getTag(R.id.tag_accessibility_pane_title);
        if (CharSequence.class.isInstance(r52) == true) goto L50;
        r52 = null;
        goto L50
    L36:
        Bundle r55 = r19.getExtras();
        if (r55 == null) goto L44;
        int r11 = r55.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-3);
        if (r48 == false) goto L41;
        int r411 = 2;
    L42:
        r55.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", r411 | r11);
        goto L44
    L41:
        r411 = 0;
        goto L42
    L31:
        if (r47.booleanValue() == false) goto L33;
        r48 = true;
        goto L34
    L24:
        r46 = r18.getTag(R.id.tag_accessibility_heading);
        if (Boolean.class.isInstance(r46) == true) goto L28;
        r46 = null;
        goto L28
    L18:
        Bundle r112 = r19.getExtras();
        if (r112 == null) goto L22;
        r112.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", r45 | (r112.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
        goto L22
    L12:
        if (r44.booleanValue() == false) goto L14;
        r45 = 1;
        goto L15
    L5:
        r43 = r18.getTag(R.id.tag_screen_reader_focusable);
        if (Boolean.class.isInstance(r43) == true) goto L9;
        r43 = null;
        goto L9
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View r22, AccessibilityEvent r32) {
        this.f15289a.f15293a.onPopulateAccessibilityEvent(r22, r32);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean onRequestSendAccessibilityEvent(ViewGroup r22, View r32, AccessibilityEvent r42) {
        return this.f15289a.f15293a.onRequestSendAccessibilityEvent(r22, r32, r42);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View r22, int r32, Bundle r42) {
        return this.f15289a.d(r22, r32, r42);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEvent(View r22, int r32) {
        this.f15289a.f15293a.sendAccessibilityEvent(r22, r32);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEventUnchecked(View r22, AccessibilityEvent r32) {
        this.f15289a.f15293a.sendAccessibilityEventUnchecked(r22, r32);
    }
}
