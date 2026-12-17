package A;

import B0.C0060j;
import B0.C0065o;
import B0.InterfaceC0063m;
import D0.InterfaceC0142y;
import S.C0464d;
import a.AbstractC0552a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.MapboxStyleManager;
import d4.AbstractC0984a;
import e0.InterfaceC1006q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import s4.C1686c;
import v4.C1831a;
import w4.C1848a;

/* renamed from: A.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0028w {
    public static int a(B0.r r32, D0.Q r42, B0.E r52, int r6) {
        int r12 = 2;
        C0060j r02 = new C0060j(r52, r12, r12, 1);
        long r53 = AbstractC0552a.l(r6, 0, 13);
        return r32.g(new C0065o(r42, r42.getLayoutDirection()), r02, r53).g();
    }

    public static int b(B0.F r8, InterfaceC0063m r9, List r10, int r11) {
        ArrayList r02 = new ArrayList(r10.size());
        int r12 = r10.size();
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L6;
        int r6 = 2;
        r02.add(new C0060j((B0.E) r10.get(r32), r6, r6, 0));
        r32 = r32 + 1;
        goto L3
    L6:
        return r8.i(new C0065o(r9, r9.getLayoutDirection()), r02, AbstractC0552a.l(r11, 0, 13)).g();
    }

    public static int c(InterfaceC0142y r32, InterfaceC0063m r42, B0.E r52, int r6) {
        int r12 = 2;
        C0060j r02 = new C0060j(r52, r12, r12, 2);
        long r53 = AbstractC0552a.l(r6, 0, 13);
        return r32.g(new C0065o(r42, r42.getLayoutDirection()), r02, r53).g();
    }

    public static int d(B0.r r42, D0.Q r52, B0.E r6, int r7) {
        C0060j r02 = new C0060j(r6, 2, 1, 1);
        long r62 = AbstractC0552a.l(0, r7, 7);
        return r42.g(new C0065o(r52, r52.getLayoutDirection()), r02, r62).o();
    }

    public static int e(B0.F r9, InterfaceC0063m r10, List r11, int r12) {
        ArrayList r02 = new ArrayList(r11.size());
        int r13 = r11.size();
        int r32 = 0;
    L3:
        if (r32 >= r13) goto L6;
        r02.add(new C0060j((B0.E) r11.get(r32), 2, 1, 0));
        r32 = r32 + 1;
        goto L3
    L6:
        return r9.i(new C0065o(r10, r10.getLayoutDirection()), r02, AbstractC0552a.l(0, r12, 7)).o();
    }

    public static int f(InterfaceC0142y r42, InterfaceC0063m r52, B0.E r6, int r7) {
        C0060j r02 = new C0060j(r6, 2, 1, 2);
        long r62 = AbstractC0552a.l(0, r7, 7);
        return r42.g(new C0065o(r52, r52.getLayoutDirection()), r02, r62).o();
    }

    public static int g(B0.r r42, D0.Q r52, B0.E r6, int r7) {
        C0060j r02 = new C0060j(r6, 1, 2, 1);
        long r62 = AbstractC0552a.l(r7, 0, 13);
        return r42.g(new C0065o(r52, r52.getLayoutDirection()), r02, r62).g();
    }

    public static int h(B0.F r9, InterfaceC0063m r10, List r11, int r12) {
        ArrayList r02 = new ArrayList(r11.size());
        int r13 = r11.size();
        int r32 = 0;
    L3:
        if (r32 >= r13) goto L6;
        r02.add(new C0060j((B0.E) r11.get(r32), 1, 2, 0));
        r32 = r32 + 1;
        goto L3
    L6:
        return r9.i(new C0065o(r10, r10.getLayoutDirection()), r02, AbstractC0552a.l(r12, 0, 13)).g();
    }

    public static int i(InterfaceC0142y r42, InterfaceC0063m r52, B0.E r6, int r7) {
        C0060j r02 = new C0060j(r6, 1, 2, 2);
        long r62 = AbstractC0552a.l(r7, 0, 13);
        return r42.g(new C0065o(r52, r52.getLayoutDirection()), r02, r62).g();
    }

    public static int j(B0.r r32, D0.Q r42, B0.E r52, int r6) {
        int r12 = 1;
        C0060j r02 = new C0060j(r52, r12, r12, 1);
        long r53 = AbstractC0552a.l(0, r6, 7);
        return r32.g(new C0065o(r42, r42.getLayoutDirection()), r02, r53).o();
    }

    public static int k(B0.F r8, InterfaceC0063m r9, List r10, int r11) {
        ArrayList r02 = new ArrayList(r10.size());
        int r12 = r10.size();
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L6;
        int r6 = 1;
        r02.add(new C0060j((B0.E) r10.get(r32), r6, r6, 0));
        r32 = r32 + 1;
        goto L3
    L6:
        return r8.i(new C0065o(r9, r9.getLayoutDirection()), r02, AbstractC0552a.l(0, r11, 7)).o();
    }

    public static int l(InterfaceC0142y r32, InterfaceC0063m r42, B0.E r52, int r6) {
        int r12 = 1;
        C0060j r02 = new C0060j(r52, r12, r12, 2);
        long r53 = AbstractC0552a.l(0, r6, 7);
        return r32.g(new C0065o(r42, r42.getLayoutDirection()), r02, r53).o();
    }

    public static int m(int r02, int r12, String r22) {
        return (r22.hashCode() + r02) * r12;
    }

    public static String n(String r12, int r22, int r32, String r42) {
        return r12 + r22 + r42 + r32;
    }

    public static String o(String r12, int r22, String r32) {
        return r12 + r22 + r32;
    }

    public static String p(StringBuilder r02, int r12, String r22) {
        r02.append(r12);
        r02.append(r22);
        return r02.toString();
    }

    public static String q(StringBuilder r02, String r12, char r22) {
        r02.append(r12);
        r02.append(r22);
        return r02.toString();
    }

    public static StringBuilder r(String r02, String r12) {
        kotlin.jvm.internal.l.f(r02, r12);
        return new StringBuilder();
    }

    public static /* synthetic */ void s(Object r02) {
        if (r02 != null) goto L5;
        return;
    L5:
        throw new ClassCastException();
    }

    public static void t(StringBuilder r02, int r12, String r22, String r32, String r42) {
        r02.append(r12);
        r02.append(r22);
        r02.append(r32);
        r02.append(r42);
    }

    public static void u(C1831a r32, String r42, C1686c r52) {
        r32.getClass();
        C1848a r02 = new C1848a(r42, r52);
        HashMap r43 = (HashMap) r32.f15878c.getValue();
        String r53 = r02.f16367a;
        r43.put(r53, r02);
        MapboxStyleManager r44 = r32.f15877b;
        if (r44 == null) goto L9;
        String r33 = r32.b();
        Value r03 = r02.f16369c;
        String r34 = r44.setStyleLayerProperty(r33, r53, r03).getError();
        if (r34 != null) goto L8;
        return;
    L8:
        throw new MapboxStyleException("Set layer property \"" + r53 + "\" failed:\n" + r34 + '\n' + r03);
    }

    public static void v(StringBuilder r02, int r12, String r22, String r32, String r42) {
        r02.append(r12);
        r02.append(r22);
        r02.append(r32);
        r02.append(r42);
        C0464d.V(r02.toString());
        throw null;
    }

    public static /* synthetic */ String w(int r12) {
        if (r12 != 1) goto L5;
        return "Measuring";
    L5:
        if (r12 != 2) goto L7;
        return "LookaheadMeasuring";
    L7:
        if (r12 != 3) goto L9;
        return "LayingOut";
    L9:
        if (r12 != 4) goto L11;
        return "LookaheadLayingOut";
    L11:
        if (r12 == 5) goto L14;
        return "null";
    L14:
        return "Idle";
    }

    public static InterfaceC1006q x(float r42) {
        if (r42 <= 0.0d) goto L7;
        return new LayoutWeightElement(AbstractC0984a.s(r42, Float.MAX_VALUE), true);
    L7:
        throw new IllegalArgumentException(("invalid weight " + r42 + "; must be greater than zero").toString());
    }

    public static InterfaceC1006q y(C0029x r42, InterfaceC1006q r52, float r6) {
        r42.getClass();
        if (r6 <= 0.0d) goto L7;
        return r52.e(new LayoutWeightElement(AbstractC0984a.s(r6, Float.MAX_VALUE), true));
    L7:
        throw new IllegalArgumentException(("invalid weight " + r6 + "; must be greater than zero").toString());
    }
}
