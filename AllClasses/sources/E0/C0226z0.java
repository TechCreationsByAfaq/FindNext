package E0;

import A.C0016j;
import S.C0464d;
import S.C0467e0;
import S.C0481l0;
import S.C0488p;
import com.findnext.app.MainActivity;

/* renamed from: E0.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0226z0 extends AbstractC0169a {

    /* renamed from: n, reason: collision with root package name */
    public final C0467e0 f2157n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f2158o;

    public C0226z0(MainActivity r22) {
        super(r22);
        this.f2157n = C0464d.M(null, S.Q.f6396f);
    }

    @Override // E0.AbstractC0169a
    public final void a(int r42, C0488p r52) {
        r52.U(420213850);
        if (r52.h(this) == false) goto L5;
        int r02 = 4;
    L7:
        if (((r02 | r42) & 3) == 2) goto L9;
    L12:
        B5.e r03 = (B5.e) this.f2157n.getValue();
        if (r03 != null) goto L16;
        r52.T(358373017);
    L15:
        r52.p(false);
    L17:
        C0481l0 r53 = r52.s();
        if (r53 == null) goto L21;
        r53.f6460d = new C0016j(this, r42, 7);
        return;
    L21:
        return;
    L16:
        r52.T(150107752);
        r03.invoke(r52, 0);
        goto L15
    L9:
        if (r52.z() == false) goto L12;
        r52.N();
        goto L17
    L5:
        r02 = 2;
        goto L7
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C0226z0.class.getName();
    }

    @Override // E0.AbstractC0169a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f2158o;
    }

    public final void setContent(B5.e r22) {
        this.f2158o = true;
        this.f2157n.setValue(r22);
        if (isAttachedToWindow() == true) goto L5;
        return;
    L5:
        if (this.f2000d == null) goto L7;
    L11:
        c();
        return;
    L7:
        if (isAttachedToWindow() == true) goto L11;
        throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
