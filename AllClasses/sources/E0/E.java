package E0;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.EnumC0699o;
import androidx.lifecycle.InterfaceC0703t;
import com.neartrack.familygps.R;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class E implements View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1803a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1804b;

    public /* synthetic */ E(Object r12, int r22) {
        this.f1803a = r22;
        this.f1804b = r12;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r32) {
        switch(this.f1803a) {
            case 0: goto L7;
            case 1: goto L9;
            case 2: goto L9;
            case 3: goto L5;
            case 4: goto L4;
            default: goto L4;
        };
    L4:
        return;
    L5:
        kotlin.jvm.internal.l.g(r32, "view");
        ((P4.d) this.f1804b).c(r32);
        return;
    L7:
        O r33 = (O) this.f1804b;
        AccessibilityManager r02 = r33.g;
        r02.addAccessibilityStateChangeListener(r33.f1900i);
        r02.addTouchExplorationStateChangeListener(r33.j);
        return;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r7) {
        switch(this.f1803a) {
            case 0: goto L52;
            case 1: goto L33;
            case 2: goto L31;
            case 3: goto L20;
            case 4: goto L12;
            default: goto L4;
        };
    L4:
        n.D r02 = (n.D) this.f1804b;
        ViewTreeObserver r12 = r02.f13451t;
        if (r12 != null) goto L7;
    L10:
        r7.removeOnAttachStateChangeListener(this);
        return;
    L7:
        if (r12.isAlive() == true) goto L9;
        r02.f13451t = r7.getViewTreeObserver();
    L9:
        r02.f13451t.removeGlobalOnLayoutListener(r02.f13445n);
        goto L10
    L12:
        n.f r03 = (n.f) this.f1804b;
        ViewTreeObserver r13 = r03.f13482C;
        if (r13 != null) goto L15;
    L18:
        r7.removeOnAttachStateChangeListener(this);
        return;
    L15:
        if (r13.isAlive() == true) goto L17;
        r03.f13482C = r7.getViewTreeObserver();
    L17:
        r03.f13482C.removeGlobalOnLayoutListener(r03.f13492n);
        goto L18
    L20:
        kotlin.jvm.internal.l.g(r7, "view");
        P4.d r72 = (P4.d) this.f1804b;
        if (r72.f5598c == false) goto L61;
        r72.f5598c = false;
        InterfaceC0703t r04 = r72.f5599d;
        if (r04 == null) goto L30;
        EnumC0699o r05 = r04.h().f9412c;
        EnumC0699o r14 = EnumC0699o.f9403c;
        if (r05.compareTo(r14) < 0) goto L60;
        r72.f5597b.g(r14);
        return;
    L60:
        return;
    L30:
        throw new IllegalStateException("Required value was null.");
    L61:
        return;
    L31:
        r7.removeOnAttachStateChangeListener(this);
        ((L5.D0) this.f1804b).cancel(null);
        return;
    L33:
        AbstractC0169a r73 = (AbstractC0169a) this.f1804b;
        kotlin.jvm.internal.l.g(r73, "<this>");
        Iterator r15 = J5.k.Z(r1.T.f15280a, r73.getParent()).iterator();
    L34:
        boolean r42 = false;
        if (r15.hasNext() == false) goto L46;
        Object r22 = (ViewParent) r15.next();
        if ((r22 instanceof View) == false) goto L34;
        View r23 = (View) r22;
        kotlin.jvm.internal.l.g(r23, "<this>");
        Object r24 = r23.getTag(R.id.is_pooling_container_tag);
        if ((r24 instanceof Boolean) == false) goto L41;
        Boolean r25 = (Boolean) r24;
    L42:
        if (r25 == null) goto L44;
        r42 = r25.booleanValue();
    L44:
        if (r42 == false) goto L34;
        r42 = true;
        goto L46
    L41:
        r25 = null;
    L46:
        if (r42 == true) goto L62;
        E1 r06 = r73.f1999c;
        if (r06 == null) goto L50;
        r06.a();
    L50:
        r73.f1999c = null;
        r73.requestLayout();
        return;
    L62:
        return;
    L52:
        O r74 = (O) this.f1804b;
        r74.f1902l.removeCallbacks(r74.f1895K);
        AccessibilityManager r07 = r74.g;
        r07.removeAccessibilityStateChangeListener(r74.f1900i);
        r07.removeTouchExplorationStateChangeListener(r74.j);
    }

    private final void a(View r12) {
    }

    private final void b(View r12) {
    }

    private final void c(View r12) {
    }

    private final void d(View r12) {
    }
}
