package S0;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p5.AbstractC1545k;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class x implements InputConnection {

    /* renamed from: a, reason: collision with root package name */
    public final C2.f f6702a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6703b;

    /* renamed from: c, reason: collision with root package name */
    public int f6704c;

    /* renamed from: d, reason: collision with root package name */
    public B f6705d;

    /* renamed from: e, reason: collision with root package name */
    public int f6706e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6707f;
    public final ArrayList g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6708h;

    public x(B r12, C2.f r22, boolean r32) {
        this.f6702a = r22;
        this.f6703b = r32;
        this.f6705d = r12;
        this.g = new ArrayList();
        this.f6708h = true;
    }

    public final void a(InterfaceC0512i r22) {
        this.f6704c++;
        this.g.add(r22);     // Catch: Throwable -> L6
        b();
        return;
    L6:
        th = move-exception;
        b();
        throw th;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [B5.c, kotlin.jvm.internal.m] */
    public final boolean b() {
        int r02 = this.f6704c - 1;
        this.f6704c = r02;
        if (r02 != 0) goto L8;
        ArrayList r03 = this.g;
        if (r03.isEmpty() == true) goto L8;
        ((F) this.f6702a.f898b).f6641e.invoke(AbstractC1545k.L0(r03));
        r03.clear();
    L8:
        if (this.f6704c <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean r02 = this.f6708h;
        if (r02 == false) goto L6;
        this.f6704c++;
        return true;
    L6:
        return r02;
    }

    public final void c(int r32) {
        sendKeyEvent(new KeyEvent(0, r32));
        sendKeyEvent(new KeyEvent(1, r32));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int r12) {
        boolean r13 = this.f6708h;
        if (r13 == false) goto L6;
        return false;
    L6:
        return r13;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.g.clear();
        int r02 = 0;
        this.f6704c = 0;
        this.f6708h = false;
        F r12 = (F) this.f6702a.f898b;
        int r22 = r12.f6644i.size();
    L3:
        if (r02 >= r22) goto L11;
        ArrayList r32 = r12.f6644i;
        if (kotlin.jvm.internal.l.c(((WeakReference) r32.get(r02)).get(), this) == true) goto L6;
        r02 = r02 + 1;
        goto L3
    L6:
        r32.remove(r02);
        return;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo r12) {
        boolean r13 = this.f6708h;
        if (r13 == false) goto L6;
        return false;
    L6:
        return r13;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo r12, int r22, Bundle r32) {
        boolean r13 = this.f6708h;
        if (r13 == false) goto L6;
        return false;
    L6:
        return r13;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo r12) {
        boolean r13 = this.f6708h;
        if (r13 == true) goto L5;
        return r13;
    L5:
        return this.f6703b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence r32, int r42) {
        boolean r02 = this.f6708h;
        if (r02 == false) goto L5;
        a(new C0504a(String.valueOf(r32), r42));
    L5:
        return r02;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int r22, int r32) {
        boolean r02 = this.f6708h;
        if (r02 == false) goto L6;
        a(new C0510g(r22, r32));
        return true;
    L6:
        return r02;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int r22, int r32) {
        boolean r02 = this.f6708h;
        if (r02 == false) goto L6;
        a(new C0511h(r22, r32));
        return true;
    L6:
        return r02;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean r02 = this.f6708h;
        if (r02 == false) goto L6;
        a(new C0514k());
        return true;
    L6:
        return r02;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int r52) {
        B r02 = this.f6705d;
        return TextUtils.getCapsMode(r02.f6625a.f3739a, M0.I.e(r02.f6626b), r52);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest r32, int r42) {
        boolean r02 = true;
        int r12 = 0;
        if ((r42 & 1) != 0) goto L6;
        r02 = false;
    L6:
        this.f6707f = r02;
        if (r02 == false) goto L12;
        if (r32 == null) goto L10;
        r12 = r32.token;
    L10:
        this.f6706e = r12;
    L12:
        return AbstractC1693g.S(this.f6705d);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int r32) {
        if (M0.I.b(this.f6705d.f6626b) == false) goto L6;
        return null;
    L6:
        return v0.c.Q(this.f6705d).f3739a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int r12, int r22) {
        return v0.c.R(this.f6705d, r12).f3739a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int r12, int r22) {
        return v0.c.S(this.f6705d, r12).f3739a;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int r32) {
        boolean r02 = this.f6708h;
        if (r02 == false) goto L11;
        r02 = false;
        switch(r32) {
            case 16908319: goto L10;
            case 16908320: goto L9;
            case 16908321: goto L8;
            case 16908322: goto L7;
            default: goto L11;
        };
    L7:
        c(279);
        goto L11
    L8:
        c(278);
        goto L11
    L9:
        c(277);
        goto L11
    L10:
        a(new A(0, this.f6705d.f6625a.f3739a.length()));
    L11:
        return r02;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int r42) {
        boolean r02 = this.f6708h;
        if (r02 == false) goto L16;
        r02 = true;
        if (r42 == 0) goto L8;
        switch(r42) {
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            case 7: goto L9;
            default: goto L7;
        };
    L7:
        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + r42);
        goto L8
    L9:
        int r43 = 5;
    L15:
        ((F) this.f6702a.f898b).f6642f.invoke(new l(r43));
        goto L16
    L10:
        r43 = 7;
        goto L15
    L11:
        r43 = 6;
        goto L15
    L12:
        r43 = 4;
        goto L15
    L13:
        r43 = 3;
        goto L15
    L14:
        r43 = 2;
    L8:
        r43 = 1;
    L16:
        return r02;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String r12, Bundle r22) {
        boolean r13 = this.f6708h;
        if (r13 == false) goto L6;
        return true;
    L6:
        return r13;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean r12) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int r10) {
        boolean r02 = this.f6708h;
        if (r02 == false) goto L54;
        boolean r22 = false;
        if ((r10 & 1) == 0) goto L7;
        boolean r03 = true;
    L9:
        if ((r10 & 2) == 0) goto L11;
        boolean r32 = true;
    L12:
        int r42 = Build.VERSION.SDK_INT;
        if (r42 >= 33) goto L15;
        boolean r52 = true;
        boolean r6 = true;
        boolean r102 = false;
    L40:
        C0508e r43 = ((F) this.f6702a.f898b).f6646l;
        Object r7 = r43.f6668c;
        monitor-enter(r7);
        r43.f6671f = r52;     // Catch: Throwable -> L47
        r43.g = r6;     // Catch: Throwable -> L47
        r43.f6672h = r22;     // Catch: Throwable -> L47
        r43.f6673i = r102;     // Catch: Throwable -> L47
        if (r03 == false) goto L49;
        r43.f6670e = true;     // Catch: Throwable -> L47
        if (r43.j == null) goto L49;
        r43.a();     // Catch: Throwable -> L47
    L49:
        r43.f6669d = r32;     // Catch: Throwable -> L47
        monitor-exit(r7);
        return true;
    L47:
        th = move-exception;
        throw th;
    L15:
        if ((r10 & 16) == 0) goto L17;
        r52 = true;
    L19:
        if ((r10 & 8) == 0) goto L21;
        r6 = true;
    L23:
        if ((r10 & 4) == 0) goto L25;
        boolean r72 = true;
    L27:
        if (r42 >= 34) goto L29;
    L31:
        if (r52 == true) goto L38;
        if (r6 == true) goto L38;
        if (r72 == true) goto L38;
        if (r22 == true) goto L38;
        if (r42 < 34) goto L37;
        r102 = true;
        r22 = true;
        r52 = true;
        r6 = true;
        goto L40
    L37:
        r52 = true;
        r6 = true;
        r102 = r22;
        r22 = true;
    L38:
        r102 = r22;
        r22 = r72;
        goto L40
    L29:
        if ((r10 & 32) == 0) goto L31;
        r22 = true;
        goto L31
    L25:
        r72 = false;
        goto L27
    L21:
        r6 = false;
        goto L23
    L17:
        r52 = false;
        goto L19
    L11:
        r32 = false;
        goto L12
    L7:
        r03 = false;
        goto L9
    L54:
        return r02;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, o5.e] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent r22) {
        boolean r02 = this.f6708h;
        if (r02 == false) goto L6;
        ((BaseInputConnection) ((F) this.f6702a.f898b).j.getValue()).sendKeyEvent(r22);
        return true;
    L6:
        return r02;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int r32, int r42) {
        boolean r02 = this.f6708h;
        if (r02 == false) goto L5;
        a(new y(r32, r42));
    L5:
        return r02;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence r32, int r42) {
        boolean r02 = this.f6708h;
        if (r02 == false) goto L5;
        a(new z(String.valueOf(r32), r42));
    L5:
        return r02;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int r22, int r32) {
        boolean r02 = this.f6708h;
        if (r02 == false) goto L6;
        a(new A(r22, r32));
        return true;
    L6:
        return r02;
    }
}
