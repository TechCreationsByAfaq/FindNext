package K1;

import B.O;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;

/* loaded from: classes.dex */
public final class e implements KeyListener {

    /* renamed from: a, reason: collision with root package name */
    public final KeyListener f3441a;

    /* renamed from: b, reason: collision with root package name */
    public final D3.f f3442b;

    public e(KeyListener r32) {
        D3.f r02 = new D3.f(3);
        this.f3441a = r32;
        this.f3442b = r02;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View r22, Editable r32, int r42) {
        this.f3441a.clearMetaKeyState(r22, r32, r42);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f3441a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View r42, Editable r52, int r6, KeyEvent r7) {
        this.f3442b.getClass();
        if (r6 != 67) goto L5;
        boolean r02 = O.n(r52, r7, false);
    L9:
        if (r02 == false) goto L11;
        MetaKeyKeyListener.adjustMetaAfterKeypress(r52);
        boolean r03 = true;
    L12:
        if (r03 == true) goto L16;
        if (this.f3441a.onKeyDown(r42, r52, r6, r7) == true) goto L16;
        return false;
    L16:
        return true;
    L11:
        r03 = false;
        goto L12
    L5:
        if (r6 == 112) goto L7;
        r02 = false;
        goto L9
    L7:
        r02 = O.n(r52, r7, true);
        goto L9
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View r22, Editable r32, KeyEvent r42) {
        return this.f3441a.onKeyOther(r22, r32, r42);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View r22, Editable r32, int r42, KeyEvent r52) {
        return this.f3441a.onKeyUp(r22, r32, r42, r52);
    }
}
