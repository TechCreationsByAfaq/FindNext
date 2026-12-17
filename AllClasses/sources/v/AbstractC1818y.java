package v;

import android.graphics.Paint;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.widget.TextView;
import o.C1439d0;
import t5.EnumC1740a;
import u.AbstractC1756i;
import u5.AbstractC1781a;
import w.C1834b;
import x.EnumC1865P;
import x0.C1918g;
import x0.C1927p;
import y3.C1965d;

/* renamed from: v.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1818y {
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003c -> B:18:0x003f). Please report as a decompilation issue!!! */
    public static final Object a(x0.y r8, AbstractC1781a r9) {
        if ((r9 instanceof C1834b) == false) goto L7;
        C1834b r02 = (C1834b) r9;
        int r12 = r02.f16284c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16284c = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.f16283b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f16284c;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        r8 = r02.f16282a;
        K2.h.R(r92);
    L18:
        C1918g r93 = (C1918g) r92;
        if ((r93.f16736c & 66) != 0) goto L20;
    L15:
        r02.f16282a = r8;
        r02.f16284c = 1;
        r92 = f5.f.d(r8, r02);
        if (r92 != r13) goto L18;
        return r13;
    L20:
        ?? r94 = r93.f16734a;
        int r23 = r94.size();
        int r52 = 0;
    L21:
        if (r52 >= r23) goto L30;
        C1927p r6 = (C1927p) r94.get(r52);
        if (r6.b() == true) goto L15;
        if (r6.f16754h == true) goto L15;
        if (r6.f16751d == false) goto L15;
        r52 = r52 + 1;
        goto L21
    L30:
        return r94.get(0);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r92);
    L7:
        r02 = new C1834b(r9);
        goto L8
    }

    public static final void b(long r22, EnumC1865P r42) {
        if (r42 != EnumC1865P.f16471a) goto L10;
        if (Y0.a.g(r22) == Integer.MAX_VALUE) goto L8;
        return;
    L8:
        throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
    L10:
        if (Y0.a.h(r22) == Integer.MAX_VALUE) goto L13;
        return;
    L13:
        throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
    }

    public static p1.d c(C1439d0 r8) {
        int r02 = Build.VERSION.SDK_INT;
        if (r02 >= 28) goto L5;
        TextPaint r22 = new TextPaint(r8.getPaint());
        TextDirectionHeuristic r32 = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int r42 = x1.m.a(r8);
        int r52 = x1.m.d(r8);
        if ((r8.getTransformationMethod() instanceof PasswordTransformationMethod) == false) goto L9;
        r32 = TextDirectionHeuristics.LTR;
    L34:
        return new p1.d(r22, r32, r42, r52);
    L9:
        boolean r6 = true;
        if (r02 < 28) goto L21;
        if ((r8.getInputType() & 15) != 3) goto L21;
        byte r82 = Character.getDirectionality(x1.o.b(x1.n.a(r8.getTextLocale()))[0].codePointAt(0));
        if (r82 != 1) goto L16;
    L19:
        r32 = TextDirectionHeuristics.RTL;
        goto L34
    L16:
        if (r82 == 2) goto L19;
        r32 = TextDirectionHeuristics.LTR;
    L21:
        if (r8.getLayoutDirection() == 1) goto L25;
        r6 = false;
    L25:
        switch(r8.getTextDirection()) {
            case 2: goto L32;
            case 3: goto L31;
            case 4: goto L30;
            case 5: goto L29;
            case 6: goto L34;
            case 7: goto L28;
            default: goto L26;
        };
    L26:
        if (r6 == false) goto L34;
        r32 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        goto L34
    L28:
        r32 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        goto L34
    L29:
        r32 = TextDirectionHeuristics.LOCALE;
        goto L34
    L30:
        r32 = TextDirectionHeuristics.RTL;
        goto L34
    L31:
        r32 = TextDirectionHeuristics.LTR;
        goto L34
    L32:
        r32 = TextDirectionHeuristics.ANYRTL_LTR;
        goto L34
    L5:
        return new p1.d(x1.o.c(r8));
    }

    public static boolean d(v3.j r32, C1965d r42) {
        if (r32 != null) goto L5;
        return false;
    L5:
        if (r32.f16211c.equals(r42.f17064a) == false) goto L20;
        v3.i r12 = v3.i.f16203m;
        v3.i r33 = r32.f16209a;
        if (r33.equals(r12) == false) goto L10;
    L13:
        boolean r34 = true;
    L15:
        if (AbstractC1756i.c(r42.f17065b, 3) == r34) goto L17;
        return false;
    L17:
        return true;
    L10:
        if (r33.equals(v3.i.f16204n) == true) goto L13;
        r34 = false;
        goto L15
    L20:
        return false;
    }

    public static boolean e(v3.t r32, C1965d r42) {
        if (r32.f16238b.equals(r42.f17064a) == true) goto L5;
        return false;
    L5:
        int r43 = r42.f17065b;
        boolean r22 = AbstractC1756i.c(r43, 1);
        int r33 = r32.f16237a;
        if (r22 == false) goto L10;
        if (AbstractC1756i.c(r33, 1) == false) goto L10;
    L14:
        return true;
    L10:
        if (AbstractC1756i.c(r43, 2) == true) goto L12;
        return false;
    L12:
        if (AbstractC1756i.c(r33, 2) == true) goto L14;
        return false;
    }

    public static void f(TextView r32, int r42) {
        if (r42 < 0) goto L16;
        if (Build.VERSION.SDK_INT < 28) goto L7;
        x1.o.d(r32, r42);
        return;
    L7:
        Paint.FontMetricsInt r02 = r32.getPaint().getFontMetricsInt();
        if (r32.getIncludeFontPadding() == false) goto L10;
        int r03 = r02.top;
    L12:
        if (r42 <= Math.abs(r03)) goto L17;
        int r43 = r42 + r03;
        r32.setPadding(r32.getPaddingLeft(), r43, r32.getPaddingRight(), r32.getPaddingBottom());
        return;
    L17:
        return;
    L10:
        r03 = r02.ascent;
        goto L12
    L16:
        throw new IllegalArgumentException();
    }

    public static void g(TextView r32, int r42) {
        if (r42 < 0) goto L12;
        Paint.FontMetricsInt r02 = r32.getPaint().getFontMetricsInt();
        if (r32.getIncludeFontPadding() == false) goto L6;
        int r03 = r02.bottom;
    L8:
        if (r42 <= Math.abs(r03)) goto L13;
        int r43 = r42 - r03;
        r32.setPadding(r32.getPaddingLeft(), r32.getPaddingTop(), r32.getPaddingRight(), r43);
        return;
    L13:
        return;
    L6:
        r03 = r02.descent;
        goto L8
    L12:
        throw new IllegalArgumentException();
    }

    public static ActionMode.Callback h(ActionMode.Callback r22) {
        if ((r22 instanceof x1.p) == true) goto L5;
        return r22;
    L5:
        if (Build.VERSION.SDK_INT >= 26) goto L7;
        return r22;
    L7:
        return ((x1.p) r22).f16820a;
    }

    public static ActionMode.Callback i(ActionMode.Callback r22, TextView r32) {
        int r02 = Build.VERSION.SDK_INT;
        if (r02 >= 26) goto L5;
    L12:
        return r22;
    L5:
        if (r02 > 27) goto L12;
        if ((r22 instanceof x1.p) == true) goto L12;
        if (r22 == null) goto L12;
        return new x1.p(r22, r32);
    }
}
