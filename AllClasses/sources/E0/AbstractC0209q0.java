package E0;

import android.graphics.RectF;
import android.view.ViewConfiguration;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.util.List;
import java.util.Set;

/* renamed from: E0.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0209q0 {
    public static /* bridge */ /* synthetic */ boolean A(Object r02) {
        return r02 instanceof RemoveSpaceGesture;
    }

    public static /* bridge */ /* synthetic */ Class B() {
        return InsertGesture.class;
    }

    public static /* bridge */ /* synthetic */ boolean C(Object r02) {
        return r02 instanceof JoinOrSplitGesture;
    }

    public static /* bridge */ /* synthetic */ Class D() {
        return RemoveSpaceGesture.class;
    }

    public static /* bridge */ /* synthetic */ int a(ViewConfiguration r02) {
        return r02.getScaledHandwritingSlop();
    }

    public static /* bridge */ /* synthetic */ int b(DeleteGesture r02) {
        return r02.getGranularity();
    }

    public static /* bridge */ /* synthetic */ int c(SelectGesture r02) {
        return r02.getGranularity();
    }

    public static /* bridge */ /* synthetic */ RectF d(DeleteGesture r02) {
        return r02.getDeletionArea();
    }

    public static /* bridge */ /* synthetic */ RectF e(SelectGesture r02) {
        return r02.getSelectionArea();
    }

    public static /* bridge */ /* synthetic */ RectF f(SelectRangeGesture r02) {
        return r02.getSelectionStartArea();
    }

    public static /* bridge */ /* synthetic */ DeleteGesture g(Object r02) {
        return (DeleteGesture) r02;
    }

    public static /* bridge */ /* synthetic */ DeleteRangeGesture h(Object r02) {
        return (DeleteRangeGesture) r02;
    }

    public static /* bridge */ /* synthetic */ InsertGesture i(Object r02) {
        return (InsertGesture) r02;
    }

    public static /* bridge */ /* synthetic */ JoinOrSplitGesture j(Object r02) {
        return (JoinOrSplitGesture) r02;
    }

    public static /* bridge */ /* synthetic */ RemoveSpaceGesture k(Object r02) {
        return (RemoveSpaceGesture) r02;
    }

    public static /* bridge */ /* synthetic */ SelectRangeGesture l(Object r02) {
        return (SelectRangeGesture) r02;
    }

    public static /* bridge */ /* synthetic */ Class m() {
        return SelectGesture.class;
    }

    public static /* bridge */ /* synthetic */ void n(CursorAnchorInfo.Builder r02, float r12, float r22, float r32, float r42) {
        r02.addVisibleLineBounds(r12, r22, r32, r42);
    }

    public static /* bridge */ /* synthetic */ void o(EditorInfo r02, List r12) {
        r02.setSupportedHandwritingGestures(r12);
    }

    public static /* bridge */ /* synthetic */ void p(EditorInfo r02, Set r12) {
        r02.setSupportedHandwritingGesturePreviews(r12);
    }

    public static /* bridge */ /* synthetic */ boolean q(Object r02) {
        return r02 instanceof DeleteGesture;
    }

    public static /* bridge */ /* synthetic */ int r(ViewConfiguration r02) {
        return r02.getScaledHandwritingGestureLineMargin();
    }

    public static /* bridge */ /* synthetic */ RectF s(SelectRangeGesture r02) {
        return r02.getSelectionEndArea();
    }

    public static /* bridge */ /* synthetic */ Class t() {
        return SelectRangeGesture.class;
    }

    public static /* bridge */ /* synthetic */ boolean u(Object r02) {
        return r02 instanceof SelectRangeGesture;
    }

    public static /* bridge */ /* synthetic */ Class v() {
        return DeleteRangeGesture.class;
    }

    public static /* bridge */ /* synthetic */ boolean w(Object r02) {
        return r02 instanceof DeleteRangeGesture;
    }

    public static /* bridge */ /* synthetic */ Class x() {
        return DeleteGesture.class;
    }

    public static /* bridge */ /* synthetic */ boolean y(Object r02) {
        return r02 instanceof InsertGesture;
    }

    public static /* bridge */ /* synthetic */ Class z() {
        return JoinOrSplitGesture.class;
    }
}
