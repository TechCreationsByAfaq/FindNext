package r1;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import com.neartrack.familygps.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import o.C1470t;

/* loaded from: classes.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public static WeakHashMap f15274a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Field f15275b = null;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f15276c = false;

    /* renamed from: d, reason: collision with root package name */
    public static final C1666y f15277d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final ViewTreeObserverOnGlobalLayoutListenerC1640A f15278e = null;

    static {
        f15277d = new C1666y();
        f15278e = new ViewTreeObserverOnGlobalLayoutListenerC1640A();
    }

    public static V a(View r22) {
        if (f15274a != null) goto L5;
        f15274a = new WeakHashMap();
    L5:
        V r02 = (V) f15274a.get(r22);
        if (r02 != null) goto L9;
        V r03 = new V(r22);
        f15274a.put(r22, r03);
        return r03;
    L9:
        return r02;
    }

    public static boolean b(View r9, KeyEvent r10) {
        if (Build.VERSION.SDK_INT < 28) goto L5;
        return false;
    L5:
        ArrayList r02 = M.f15270d;
        M r12 = (M) r9.getTag(R.id.tag_unhandled_key_event_manager);
        if (r12 != null) goto L9;
        r12 = new M();
        r12.f15271a = null;
        r12.f15272b = null;
        r12.f15273c = null;
        r9.setTag(R.id.tag_unhandled_key_event_manager, r12);
    L9:
        if (r10.getAction() != 0) goto L36;
        WeakHashMap r03 = r12.f15271a;
        if (r03 == null) goto L13;
        r03.clear();
    L13:
        ArrayList r04 = M.f15270d;
        if (r04.isEmpty() == true) goto L36;
        monitor-enter(r04);
    L20:
        th = move-exception;
        throw th;
    L18:
        if (r12.f15271a != null) goto L22;
        r12.f15271a = new WeakHashMap();     // Catch: Throwable -> L20
    L22:
        int r42 = r04.size() - 1;     // Catch: Throwable -> L20
    L23:
        if (r42 < 0) goto L32;
        ArrayList r52 = M.f15270d;     // Catch: Throwable -> L20
        View r6 = (View) ((WeakReference) r52.get(r42)).get();     // Catch: Throwable -> L20
        if (r6 != null) goto L27;
        r52.remove(r42);     // Catch: Throwable -> L20
    L31:
        r42 = r42 - 1;
        goto L23
    L27:
        r12.f15271a.put(r6, Boolean.TRUE);     // Catch: Throwable -> L20
        ViewParent r53 = r6.getParent();     // Catch: Throwable -> L20
    L29:
        if ((r53 instanceof View) == false) goto L31;
        r12.f15271a.put((View) r53, Boolean.TRUE);     // Catch: Throwable -> L20
        r53 = r53.getParent();     // Catch: Throwable -> L20
        goto L29
    L32:
        monitor-exit(r04);     // Catch: Throwable -> L20
    L36:
        View r92 = r12.a(r9);
        if (r10.getAction() != 0) goto L46;
        int r102 = r10.getKeyCode();
        if (r92 == null) goto L46;
        if (KeyEvent.isModifierKey(r102) == true) goto L46;
        if (r12.f15272b != null) goto L45;
        r12.f15272b = new SparseArray();
    L45:
        r12.f15272b.put(r102, new WeakReference(r92));
    L46:
        if (r92 != null) goto L48;
        return false;
    L48:
        return true;
    }

    public static View.AccessibilityDelegate c(View r42) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        return H.a(r42);
    L7:
        if (f15276c == false) goto L10;
        return null;
    L10:
        if (f15275b != null) goto L22;
        Field r02 = View.class.getDeclaredField("mAccessibilityDelegate");     // Catch: Throwable -> L13
        f15275b = r02;     // Catch: Throwable -> L13
        r02.setAccessible(true);     // Catch: Throwable -> L13
    L13:
        f15276c = true;
        return null;
    L22:
        Object r43 = f15275b.get(r42);     // Catch: Throwable -> L18
        if ((r43 instanceof View.AccessibilityDelegate) == false) goto L25;
        return (View.AccessibilityDelegate) r43;
    L25:
        return null;
    L18:
        f15276c = true;
        return null;
    }

    public static String[] d(C1470t r22) {
        if (Build.VERSION.SDK_INT < 31) goto L7;
        return J.a(r22);
    L7:
        return (String[]) r22.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void e(View r10, int r11) {
        AccessibilityManager r02 = (AccessibilityManager) r10.getContext().getSystemService("accessibility");
        if (r02.isEnabled() == true) goto L5;
        return;
    L5:
        int r12 = Build.VERSION.SDK_INT;
        CharSequence r22 = null;
        if (r12 < 28) goto L8;
        Object r6 = G.b(r10);
    L13:
        if (((CharSequence) r6) != null) goto L15;
    L19:
        boolean r62 = false;
    L20:
        int r9 = 32;
        if (r10.getAccessibilityLiveRegion() != 0) goto L39;
        if (r62 == true) goto L39;
        if (r11 != 32) goto L33;
        AccessibilityEvent r63 = AccessibilityEvent.obtain();
        r10.onInitializeAccessibilityEvent(r63);
        r63.setEventType(32);
        r63.setContentChangeTypes(r11);
        r63.setSource(r10);
        r10.onPopulateAccessibilityEvent(r63);
        List<CharSequence> r112 = r63.getText();
        if (r12 < 28) goto L28;
        r22 = G.b(r10);
    L31:
        r112.add(r22);
        r02.sendAccessibilityEvent(r63);
        return;
    L28:
        Object r102 = r10.getTag(R.id.tag_accessibility_pane_title);
        if (CharSequence.class.isInstance(r102) == false) goto L31;
        r22 = r102;
        goto L31
    L33:
        if (r10.getParent() != null) goto L56;
        return;
    L56:
        r10.getParent().notifySubtreeAccessibilityStateChanged(r10, r10, r11);     // Catch: AbstractMethodError -> L37
        return;
    L37:
        e = move-exception;
        Log.e("ViewCompat", r10.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e);
        return;
    L39:
        AccessibilityEvent r03 = AccessibilityEvent.obtain();
        if (r62 == true) goto L43;
        r9 = 2048;
    L43:
        r03.setEventType(r9);
        r03.setContentChangeTypes(r11);
        if (r62 == false) goto L54;
        List<CharSequence> r113 = r03.getText();
        if (r12 < 28) goto L48;
        r22 = G.b(r10);
    L51:
        r113.add(r22);
        if (r10.getImportantForAccessibility() != 0) goto L54;
        r10.setImportantForAccessibility(1);
        goto L54
    L48:
        Object r13 = r10.getTag(R.id.tag_accessibility_pane_title);
        if (CharSequence.class.isInstance(r13) == false) goto L51;
        r22 = r13;
    L54:
        r10.sendAccessibilityEventUnchecked(r03);
        return;
    L15:
        if (r10.isShown() == false) goto L19;
        if (r10.getWindowVisibility() != 0) goto L19;
        r62 = true;
        goto L20
    L8:
        r6 = r10.getTag(R.id.tag_accessibility_pane_title);
        if (CharSequence.class.isInstance(r6) == true) goto L13;
        r6 = null;
        goto L13
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C1649g f(View r32, C1649g r42) {
        if (Log.isLoggable("ViewCompat", 3) == false) goto L6;
        Log.d("ViewCompat", "performReceiveContent: " + r42 + ", view=" + r32.getClass().getSimpleName() + "[" + r32.getId() + "]");
    L6:
        if (Build.VERSION.SDK_INT >= 31) goto L8;
        InterfaceC1659q r02 = (InterfaceC1659q) r32.getTag(R.id.tag_on_receive_content_listener);
        r r12 = f15277d;
        if (r02 == null) goto L20;
        C1649g r43 = ((x1.q) r02).a(r32, r42);
        if (r43 != null) goto L15;
        return null;
    L15:
        if ((r32 instanceof r) == false) goto L18;
        r12 = (r) r32;
    L18:
        return r12.a(r43);
    L20:
        if ((r32 instanceof r) == false) goto L23;
        r12 = (r) r32;
    L23:
        return r12.a(r42);
    L8:
        return J.b(r32, r42);
    }

    public static void g(View r9, Context r10, int[] r11, AttributeSet r12, TypedArray r13, int r14) {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        H.d(r9, r10, r11, r12, r13, r14, 0);
        return;
    }

    public static void h(View r12, C1644b r22) {
        if (r22 != null) goto L7;
        if ((c(r12) instanceof C1643a) == false) goto L7;
        r22 = new C1644b();
    L7:
        if (r12.getImportantForAccessibility() != 0) goto L9;
        r12.setImportantForAccessibility(1);
    L9:
        if (r22 != null) goto L11;
        C1643a r23 = null;
    L12:
        r12.setAccessibilityDelegate(r23);
        return;
    L11:
        r23 = r22.f15294b;
        goto L12
    }

    public static void i(View r7, CharSequence r8) {
        new C1667z(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).d(r7, r8);
        ViewTreeObserverOnGlobalLayoutListenerC1640A r02 = f15278e;
        if (r8 == null) goto L13;
        WeakHashMap r82 = r02.f15265a;
        if (r7.isShown() == true) goto L7;
    L9:
        boolean r12 = false;
    L10:
        r82.put(r7, Boolean.valueOf(r12));
        r7.addOnAttachStateChangeListener(r02);
        if (r7.isAttachedToWindow() == false) goto L15;
        r7.getViewTreeObserver().addOnGlobalLayoutListener(r02);
        return;
    L15:
        return;
    L7:
        if (r7.getWindowVisibility() != 0) goto L9;
        r12 = true;
        goto L10
    L13:
        r02.f15265a.remove(r7);
        r7.removeOnAttachStateChangeListener(r02);
        r7.getViewTreeObserver().removeOnGlobalLayoutListener(r02);
    }

    public static void j(View r32, A.W r42) {
        c0 r22 = null;
        if (Build.VERSION.SDK_INT < 30) goto L7;
        if (r42 == null) goto L6;
        r22 = new c0(r42);
    L6:
        N0.h.n(r32, r22);
        return;
    L7:
        PathInterpolator r02 = b0.f15295d;
        Object r03 = r32.getTag(R.id.tag_on_apply_window_listener);
        if (r42 != null) goto L12;
        r32.setTag(R.id.tag_window_insets_animation_callback, null);
        if (r03 != null) goto L17;
        r32.setOnApplyWindowInsetsListener(null);
        return;
    L17:
        return;
    L12:
        View.OnApplyWindowInsetsListener r23 = new a0(r32, r42);
        r32.setTag(R.id.tag_window_insets_animation_callback, r23);
        if (r03 != null) goto L19;
        r32.setOnApplyWindowInsetsListener(r23);
        return;
    }
}
