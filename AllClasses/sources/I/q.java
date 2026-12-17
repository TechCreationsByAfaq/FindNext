package I;

import android.graphics.PointF;
import android.graphics.RectF;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.text.SegmentFinder;
import android.text.TextPaint;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;

/* loaded from: classes.dex */
public abstract /* synthetic */ class q {
    public static /* bridge */ /* synthetic */ int a(DeleteRangeGesture r02) {
        return r02.getGranularity();
    }

    public static /* bridge */ /* synthetic */ int b(SelectRangeGesture r02) {
        return r02.getGranularity();
    }

    public static /* bridge */ /* synthetic */ PointF c(InsertGesture r02) {
        return r02.getInsertionPoint();
    }

    public static /* bridge */ /* synthetic */ PointF d(JoinOrSplitGesture r02) {
        return r02.getJoinOrSplitPoint();
    }

    public static /* bridge */ /* synthetic */ PointF e(RemoveSpaceGesture r02) {
        return r02.getStartPoint();
    }

    public static /* bridge */ /* synthetic */ RectF f(DeleteRangeGesture r02) {
        return r02.getDeletionStartArea();
    }

    public static /* synthetic */ GraphemeClusterSegmentFinder g(CharSequence r12, TextPaint r22) {
        return new GraphemeClusterSegmentFinder(r12, r22);
    }

    public static /* bridge */ /* synthetic */ SegmentFinder h(Object r02) {
        return (SegmentFinder) r02;
    }

    public static /* bridge */ /* synthetic */ HandwritingGesture i(Object r02) {
        return (HandwritingGesture) r02;
    }

    public static /* bridge */ /* synthetic */ SelectGesture j(Object r02) {
        return (SelectGesture) r02;
    }

    public static /* bridge */ /* synthetic */ String k(HandwritingGesture r02) {
        return r02.getFallbackText();
    }

    public static /* bridge */ /* synthetic */ String l(InsertGesture r02) {
        return r02.getTextToInsert();
    }

    public static /* synthetic */ void m() {
    }

    public static /* bridge */ /* synthetic */ boolean n(Object r02) {
        return r02 instanceof SelectGesture;
    }

    public static /* bridge */ /* synthetic */ int[] o(Layout r02, RectF r12, SegmentFinder r22, N0.a r32) {
        return r02.getRangeForRect(r12, r22, r32);
    }

    public static /* bridge */ /* synthetic */ PointF p(RemoveSpaceGesture r02) {
        return r02.getEndPoint();
    }

    public static /* bridge */ /* synthetic */ RectF q(DeleteRangeGesture r02) {
        return r02.getDeletionEndArea();
    }
}
