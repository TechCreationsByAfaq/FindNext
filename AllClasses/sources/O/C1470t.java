package o;

import B3.C0091p;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import com.neartrack.familygps.R;
import d4.AbstractC0984a;
import r1.C1646d;
import r1.C1649g;
import r1.InterfaceC1645c;
import v.AbstractC1818y;
import w1.AbstractC1845a;

/* renamed from: o.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1470t extends EditText implements r1.r, x1.r {

    /* renamed from: a, reason: collision with root package name */
    public final C1458n f13917a;

    /* renamed from: b, reason: collision with root package name */
    public final C1433a0 f13918b;

    /* renamed from: c, reason: collision with root package name */
    public final C1425T f13919c;

    /* renamed from: d, reason: collision with root package name */
    public final x1.q f13920d;

    /* renamed from: e, reason: collision with root package name */
    public final C1482z f13921e;

    /* renamed from: f, reason: collision with root package name */
    public C1468s f13922f;

    public C1470t(Context r52, AttributeSet r6) {
        i1.a(r52);
        super(r52, r6, R.attr.editTextStyle);
        h1.a(this, getContext());
        C1458n r53 = new C1458n(this);
        this.f13917a = r53;
        r53.d(r6, R.attr.editTextStyle);
        C1433a0 r54 = new C1433a0(this);
        this.f13918b = r54;
        r54.f(r6, R.attr.editTextStyle);
        r54.b();
        C1425T r55 = new C1425T();
        r55.f13748a = this;
        this.f13919c = r55;
        this.f13920d = new x1.q();
        C1482z r56 = new C1482z(this);
        this.f13921e = r56;
        r56.b(r6, R.attr.editTextStyle);
        KeyListener r62 = getKeyListener();
        if ((r62 instanceof NumberKeyListener) == true) goto L9;
        boolean r02 = isFocusable();
        boolean r12 = isClickable();
        boolean r22 = isLongClickable();
        int r32 = getInputType();
        KeyListener r57 = r56.a(r62);
        if (r57 == r62) goto L10;
        super.setKeyListener(r57);
        setRawInputType(r32);
        setFocusable(r02);
        setClickable(r12);
        setLongClickable(r22);
        return;
    L10:
        return;
    }

    private C1468s getSuperCaller() {
        if (this.f13922f != null) goto L6;
        this.f13922f = new C1468s(this);
    L6:
        return this.f13922f;
    }

    @Override // r1.r
    public final C1649g a(C1649g r22) {
        return this.f13920d.a(this, r22);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1458n r02 = this.f13917a;
        if (r02 == null) goto L5;
        r02.a();
    L5:
        C1433a0 r03 = this.f13918b;
        if (r03 == null) goto L9;
        r03.b();
        return;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC1818y.h(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1458n r02 = this.f13917a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.b();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1458n r02 = this.f13917a;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.c();
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f13918b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f13918b.e();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public /* bridge */ /* synthetic */ CharSequence getText() {
        return getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        if (Build.VERSION.SDK_INT >= 28) goto L12;
        C1425T r02 = this.f13919c;
        if (r02 == null) goto L12;
        TextClassifier r12 = r02.f13749b;
        if (r12 == null) goto L10;
        return r12;
    L10:
        return AbstractC1424S.a(r02.f13748a);
    L12:
        return super.getTextClassifier();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo r8) {
        InputConnection r02 = super.onCreateInputConnection(r8);
        this.f13918b.getClass();
        int r12 = Build.VERSION.SDK_INT;
        if (r12 >= 30) goto L6;
        if (r02 == null) goto L6;
        w1.c.a(r8, getText());
    L6:
        AbstractC0984a.L(r02, r8, this);
        if (r02 == null) goto L40;
        if (r12 > 30) goto L40;
        String[] r22 = r1.N.d(this);
        if (r22 == null) goto L40;
        if (r12 < 25) goto L15;
        AbstractC1845a.a(r8, r22);
    L18:
        C0091p r23 = new C0091p(this, 25);
        if (r12 < 25) goto L22;
        InputConnection r13 = new w1.d(r02, r23);
    L21:
        r02 = r13;
        goto L40
    L22:
        String[] r6 = w1.c.f16338a;
        if (r12 < 25) goto L27;
        String[] r14 = AbstractC1845a.b(r8);
        if (r14 == null) goto L36;
    L26:
        r6 = r14;
    L36:
        if (r6.length == 0) goto L40;
        r13 = new w1.e(r02, r23);
        goto L21
    L27:
        Bundle r15 = r8.extras;
        if (r15 == null) goto L36;
        r14 = r15.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        if (r14 != null) goto L33;
        r14 = r8.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
    L33:
        if (r14 == null) goto L36;
    L15:
        if (r8.extras != null) goto L17;
        r8.extras = new Bundle();
    L17:
        r8.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", r22);
        r8.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", r22);
    L40:
        return this.f13921e.c(r02, r8);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent r6) {
        int r02 = Build.VERSION.SDK_INT;
        boolean r32 = false;
        if (r02 < 31) goto L5;
    L27:
        if (r32 == false) goto L30;
        return true;
    L30:
        return super.onDragEvent(r6);
    L5:
        if (r02 < 24) goto L27;
        if (r6.getLocalState() != null) goto L27;
        if (r1.N.d(this) == null) goto L27;
        Context r03 = getContext();
    L13:
        if ((r03 instanceof ContextWrapper) == false) goto L18;
        if ((r03 instanceof Activity) == true) goto L16;
        r03 = ((ContextWrapper) r03).getBaseContext();
        goto L13
    L16:
        Activity r04 = (Activity) r03;
    L19:
        if (r04 != null) goto L22;
        Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
        goto L27
    L22:
        if (r6.getAction() == 1) goto L27;
        if (r6.getAction() != 3) goto L27;
        r32 = AbstractC1409C.a(r6, this, r04);
        goto L27
    L18:
        r04 = null;
        goto L19
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int r7) {
        int r02 = Build.VERSION.SDK_INT;
        if (r02 >= 31) goto L28;
        if (r1.N.d(this) == null) goto L28;
        if (r7 != 16908322) goto L9;
    L11:
        ClipboardManager r32 = (ClipboardManager) getContext().getSystemService("clipboard");
        if (r32 != null) goto L14;
        ClipData r33 = null;
    L16:
        if (r33 != null) goto L18;
    L26:
        return true;
    L18:
        if (r33.getItemCount() <= 0) goto L26;
        if (r02 < 31) goto L21;
        InterfaceC1645c r03 = new x2.i(r33, 1);
    L22:
        if (r7 != 16908322) goto L24;
        int r72 = 0;
    L25:
        r03.u(r72);
        r1.N.f(this, r03.a());
        goto L26
    L24:
        r72 = 1;
        goto L25
    L21:
        C1646d r04 = new C1646d();
        r04.f15303b = r33;
        r04.f15304c = 1;
        r03 = r04;
        goto L22
    L14:
        r33 = r32.getPrimaryClip();
        goto L16
    L9:
        if (r7 == 16908337) goto L11;
    L28:
        return super.onTextContextMenuItem(r7);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable r12) {
        super.setBackgroundDrawable(r12);
        C1458n r13 = this.f13917a;
        if (r13 == null) goto L6;
        r13.e();
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(int r22) {
        super.setBackgroundResource(r22);
        C1458n r02 = this.f13917a;
        if (r02 == null) goto L6;
        r02.f(r22);
        return;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawables(r12, r22, r32, r42);
        C1433a0 r13 = this.f13918b;
        if (r13 == null) goto L6;
        r13.b();
        return;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable r12, Drawable r22, Drawable r32, Drawable r42) {
        super.setCompoundDrawablesRelative(r12, r22, r32, r42);
        C1433a0 r13 = this.f13918b;
        if (r13 == null) goto L6;
        r13.b();
        return;
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback r12) {
        super.setCustomSelectionActionModeCallback(AbstractC1818y.i(r12, this));
    }

    public void setEmojiCompatEnabled(boolean r22) {
        this.f13921e.d(r22);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener r22) {
        super.setKeyListener(this.f13921e.a(r22));
    }

    public void setSupportBackgroundTintList(ColorStateList r22) {
        C1458n r02 = this.f13917a;
        if (r02 == null) goto L6;
        r02.h(r22);
        return;
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode r22) {
        C1458n r02 = this.f13917a;
        if (r02 == null) goto L6;
        r02.i(r22);
        return;
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintList(ColorStateList r22) {
        C1433a0 r02 = this.f13918b;
        r02.k(r22);
        r02.b();
    }

    @Override // x1.r
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode r22) {
        C1433a0 r02 = this.f13918b;
        r02.l(r22);
        r02.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context r22, int r32) {
        super.setTextAppearance(r22, r32);
        C1433a0 r02 = this.f13918b;
        if (r02 == null) goto L6;
        r02.g(r22, r32);
        return;
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier r32) {
        if (Build.VERSION.SDK_INT >= 28) goto L9;
        C1425T r02 = this.f13919c;
        if (r02 == null) goto L9;
        r02.f13749b = r32;
        return;
    L9:
        super.setTextClassifier(r32);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return super.getText();
    L7:
        return getEditableText();
    }
}
