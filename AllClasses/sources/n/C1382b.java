package n;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import o.AbstractViewOnTouchListenerC1481y0;
import o.C1440e;
import o.C1442f;
import o.C1446h;
import o.C1448i;

/* renamed from: n.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1382b extends AbstractViewOnTouchListenerC1481y0 {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f13473o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ View f13474p;

    public C1382b(ActionMenuItemView r22) {
        this.f13473o = 0;
        this.f13474p = r22;
        super(r22);
    }

    @Override // o.AbstractViewOnTouchListenerC1481y0
    public final C b() {
        switch(this.f13473o) {
            case 0: goto L9;
            default: goto L4;
        };
    L4:
        C1440e r02 = ((C1446h) this.f13474p).f13811d.f13838x;
        if (r02 != null) goto L8;
        return null;
    L8:
        return r02.a();
    L9:
        AbstractC1383c r03 = ((ActionMenuItemView) this.f13474p).f8727f;
        if (r03 == null) goto L16;
        C1440e r04 = ((C1442f) r03).f13786a.f13839y;
        if (r04 != null) goto L14;
        return null;
    L14:
        return r04.a();
    L16:
        return null;
    }

    @Override // o.AbstractViewOnTouchListenerC1481y0
    public final boolean c() {
        switch(this.f13473o) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        ((C1446h) this.f13474p).f13811d.l();
        return true;
    L6:
        ActionMenuItemView r02 = (ActionMenuItemView) this.f13474p;
        k r12 = r02.f8725d;
        if (r12 != null) goto L9;
        return false;
    L9:
        if (r12.c(r02.f8722a) == false) goto L17;
        C r03 = b();
        if (r03 != null) goto L13;
        return false;
    L13:
        if (r03.c() == false) goto L19;
        return true;
    L19:
        return false;
    L17:
        return false;
    }

    @Override // o.AbstractViewOnTouchListenerC1481y0
    public boolean d() {
        switch(this.f13473o) {
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        C1448i r02 = ((C1446h) this.f13474p).f13811d;
        if (r02.f13840z == null) goto L9;
        return false;
    L9:
        r02.c();
        return true;
    L5:
        return super.d();
    }

    public C1382b(C1446h r22, C1446h r32) {
        this.f13473o = 1;
        this.f13474p = r22;
        super(r32);
    }
}
