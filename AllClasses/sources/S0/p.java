package S0;

import B.C0045n;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public class p implements InputConnection {

    /* renamed from: a, reason: collision with root package name */
    public final C0045n f6699a;

    /* renamed from: b, reason: collision with root package name */
    public I.D f6700b;

    public p(I.D r12, C0045n r22) {
        this.f6699a = r22;
        this.f6700b = r12;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.beginBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int r22) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.clearMetaKeyStates(r22);
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        I.D r02 = this.f6700b;
        if (r02 == null) goto L8;
        if (r02 == null) goto L6;
        a(r02);
        this.f6700b = null;
    L6:
        this.f6699a.invoke(this);
        return;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo r22) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.commitCompletion(r22);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo r12, int r22, Bundle r32) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo r22) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.commitCorrection(r22);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence r22, int r32) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.commitText(r22, r32);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int r22, int r32) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.deleteSurroundingText(r22, r32);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int r12, int r22) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.finishComposingText();
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int r22) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return 0;
    L7:
        return r02.getCursorCapsMode(r22);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest r22, int r32) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.getExtractedText(r22, r32);
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int r22) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.getSelectedText(r22);
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int r22, int r32) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.getTextAfterCursor(r22, r32);
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int r22, int r32) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return null;
    L7:
        return r02.getTextBeforeCursor(r22, r32);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int r22) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.performContextMenuAction(r22);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int r22) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.performEditorAction(r22);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String r22, Bundle r32) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.performPrivateCommand(r22, r32);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean r12) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int r22) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.requestCursorUpdates(r22);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent r22) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.sendKeyEvent(r22);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int r22, int r32) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.setComposingRegion(r22, r32);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence r22, int r32) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.setComposingText(r22, r32);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int r22, int r32) {
        I.D r02 = this.f6700b;
        if (r02 != null) goto L7;
        return false;
    L7:
        return r02.setSelection(r22, r32);
    }

    public void a(I.D r12) {
    }
}
