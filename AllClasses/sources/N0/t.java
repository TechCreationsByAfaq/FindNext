package N0;

import A.C0016j;
import B3.G;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import java.text.Bidi;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final p f4090a = null;

    static {
        f4090a = new p();
    }

    public static final Rect a(TextPaint r16, CharSequence r17, int r18, int r19) {
        int r22 = r18;
        if ((r17 instanceof Spanned) == false) goto L20;
        Spanned r42 = (Spanned) r17;
        if (r42.nextSpanTransition(r22 - 1, r19, MetricAffectingSpan.class) == r19) goto L20;
        Rect r6 = new Rect();
        Rect r8 = new Rect();
        TextPaint r9 = new TextPaint();
    L7:
        if (r22 >= r19) goto L19;
        int r10 = r42.nextSpanTransition(r22, r19, MetricAffectingSpan.class);
        MetricAffectingSpan[] r11 = (MetricAffectingSpan[]) r42.getSpans(r22, r10, MetricAffectingSpan.class);
        r9.set(r16);
        int r12 = r11.length;
        int r13 = 0;
    L9:
        if (r13 >= r12) goto L15;
        MetricAffectingSpan r14 = r11[r13];
        if (r42.getSpanStart(r14) == r42.getSpanEnd(r14)) goto L13;
        r14.updateMeasureState(r9);
    L13:
        r13 = r13 + 1;
        goto L9
    L15:
        if (Build.VERSION.SDK_INT < 29) goto L17;
        o.a(r9, r17, r22, r10, r8);
    L18:
        r6.right = r8.width() + r6.right;
        r6.top = Math.min(r6.top, r8.top);
        r6.bottom = Math.max(r6.bottom, r8.bottom);
        r22 = r10;
        goto L7
    L17:
        r9.getTextBounds(r17.toString(), r22, r10, r8);
        goto L18
    L19:
        return r6;
    L20:
        Rect r43 = new Rect();
        if (Build.VERSION.SDK_INT < 29) goto L23;
        o.a(r16, r17, r22, r19, r43);
    L24:
        return r43;
    L23:
        r16.getTextBounds(r17.toString(), r22, r19, r43);
        goto L24
    }

    public static final float b(int r02, int r12, float[] r22) {
        return r22[((r02 - r12) * 2) + 1];
    }

    public static final int c(Layout r22, int r32, boolean r42) {
        if (r32 > 0) goto L6;
        return 0;
    L6:
        if (r32 >= r22.getText().length()) goto L8;
        int r02 = r22.getLineForOffset(r32);
        int r12 = r22.getLineStart(r02);
        int r23 = r22.getLineEnd(r02);
        if (r12 == r32) goto L13;
        if (r23 == r32) goto L13;
        return r02;
    L13:
        if (r12 != r32) goto L16;
        if (r42 == true) goto L21;
        return r02;
    L21:
        return r02 - 1;
    L16:
        if (r42 == false) goto L19;
        return r02;
    L19:
        return r02 + 1;
    L8:
        return r22.getLineCount() - 1;
    }

    public static final int d(y r19, Layout r20, G r21, int r22, RectF r23, O0.e r24, C0016j r25, boolean r26) {
        int r9 = r20.getLineTop(r22);
        int r10 = r20.getLineBottom(r22);
        int r11 = r20.getLineStart(r22);
        int r12 = r20.getLineEnd(r22);
        if (r11 != r12) goto L5;
        return -1;
    L5:
        int r13 = (r12 - r11) * 2;
        float[] r132 = new float[r13];
        Layout r14 = r19.f4111e;
        int r15 = r14.getLineStart(r22);
        int r122 = r19.f(r22);
        if (r13 < ((r122 - r15) * 2)) goto L186;
        J0.i r16 = new J0.i(r19);
        if (r14.getParagraphDirection(r22) != 1) goto L10;
        boolean r02 = true;
    L11:
        int r7 = 0;
    L12:
        if (r15 >= r122) goto L26;
        boolean r162 = r14.isRtlCharAt(r15);
        if (r02 == false) goto L17;
        if (r162 == true) goto L17;
        int r17 = r122;
        float r163 = r16.a(r15, false, false, true);
        float r123 = r16.a(r15 + 1, true, true, true);
        boolean r192 = r02;
    L25:
        r132[r7] = r163;
        r132[r7 + 1] = r123;
        r7 = r7 + 2;
        r15 = r15 + 1;
        r02 = r192;
        r122 = r17;
    L17:
        r17 = r122;
        if (r02 == false) goto L21;
        if (r162 == false) goto L21;
        r192 = r02;
        r123 = r16.a(r15, false, false, false);
        r163 = r16.a(r15 + 1, true, true, false);
    L21:
        r192 = r02;
        if (r162 == false) goto L24;
        float r03 = r16.a(r15, false, false, true);
        r163 = r16.a(r15 + 1, true, true, true);
        r123 = r03;
        goto L25
    L24:
        r163 = r16.a(r15, false, false, false);
        r123 = r16.a(r15 + 1, true, true, false);
        goto L25
    L26:
        Layout r04 = (Layout) r21.f537b;
        int r18 = r04.getLineStart(r22);
        int r32 = r04.getLineEnd(r22);
        int r124 = r21.o(r18, false);
        int r72 = r21.p(r124);
        int r142 = r18 - r72;
        int r73 = r32 - r72;
        Bidi r27 = r21.l(r124);
        if (r27 == null) goto L39;
        Bidi r28 = r27.createLineBidi(r142, r73);
        if (r28 == null) goto L39;
        int r05 = r28.getRunCount();
        m[] r33 = new m[r05];
        int r125 = 0;
    L32:
        if (r125 >= r05) goto L38;
        int r143 = r28.getRunStart(r125) + r18;
        int r152 = r28.getRunLimit(r125) + r18;
        int r193 = r05;
        if ((r28.getRunLevel(r125) % 2) != 1) goto L36;
        boolean r06 = true;
    L37:
        r33[r125] = new m(r143, r152, r06);
        r125 = r125 + 1;
        r05 = r193;
        goto L32
    L36:
        r06 = false;
        goto L37
    L38:
        int r07 = 0;
    L40:
        if (r26 == false) goto L42;
        H5.e r110 = new H5.g(r07, r33.length - 1, 1);
    L43:
        int r08 = r110.f2831a;
        int r29 = r110.f2832b;
        int r111 = r110.f2833c;
        if (r111 <= 0) goto L46;
        if (r08 > r29) goto L46;
    L48:
        m r74 = r33[r08];
        boolean r126 = r74.f4083c;
        int r144 = r74.f4081a;
        int r153 = r74.f4082b;
        if (r126 == false) goto L51;
        float r164 = r132[((r153 - 1) - r11) * 2];
    L52:
        if (r126 == false) goto L54;
        float r127 = b(r144, r11, r132);
    L55:
        boolean r75 = r74.f4083c;
        if (r26 == false) goto L116;
        float r8 = r23.left;
        if (r127 < r8) goto L114;
        m[] r172 = r33;
        float r34 = r23.right;
        if (r164 > r34) goto L113;
        if (r75 == false) goto L63;
    L64:
        if (r75 == true) goto L66;
    L68:
        int r82 = r144;
        int r35 = r153;
    L69:
        int r182 = r111;
        if ((r35 - r82) <= 1) goto L81;
        int r112 = (r35 + r82) / 2;
        float r128 = r132[(r112 - r11) * 2];
        if (r75 == false) goto L74;
    L75:
        if (r75 == true) goto L77;
    L80:
        r82 = r112;
    L79:
        r111 = r182;
        goto L69
    L77:
        if (r128 >= r23.right) goto L80;
    L78:
        r35 = r112;
        goto L79
    L74:
        if (r128 > r23.left) goto L78;
    L81:
        if (r75 == true) goto L84;
        r35 = r82;
    L84:
        int r113 = r24.d(r35);
        if (r113 != (-1)) goto L87;
    L86:
        r144 = -1;
    L115:
        boolean r114 = true;
    L179:
        if (r144 >= 0) goto L180;
        if (r08 == r29) goto L217;
        r08 = r08 + r182;
        r33 = r172;
        r111 = r182;
        goto L48
    L217:
        return -1;
    L180:
        return r144;
    L87:
        int r36 = r24.c(r113);
        if (r36 >= r153) goto L86;
        if (r36 < r144) goto L93;
        r144 = r36;
    L93:
        if (r113 <= r153) goto L95;
        r113 = r153;
    L95:
        RectF r37 = new RectF(0.0f, r9, 0.0f, r10);
        int r115 = r113;
    L96:
        if (r75 == false) goto L98;
        float r83 = r132[((r115 - 1) - r11) * 2];
    L99:
        r37.left = r83;
        if (r75 == false) goto L102;
        float r116 = b(r144, r11, r132);
    L103:
        r37.right = r116;
        if (((Boolean) r25.invoke(r37, r23)).booleanValue() == true) goto L115;
        r144 = r24.i(r144);
        if (r144 == (-1)) goto L86;
        if (r144 >= r153) goto L86;
        r115 = r24.d(r144);
        if (r115 <= r153) goto L96;
        r115 = r153;
        goto L96
    L102:
        r116 = b(r115 - 1, r11, r132);
        goto L103
    L98:
        r83 = r132[(r144 - r11) * 2];
        goto L99
    L66:
        if (r34 < r127) goto L68;
    L67:
        r182 = r111;
        r35 = r144;
        goto L84
    L63:
        if (r8 <= r164) goto L67;
    L113:
        r182 = r111;
        goto L86
    L114:
        r182 = r111;
        r172 = r33;
        goto L86
    L116:
        r182 = r111;
        r172 = r33;
        float r117 = r23.left;
        if (r127 < r117) goto L149;
        float r38 = r23.right;
        if (r164 > r38) goto L149;
        if (r75 == false) goto L122;
    L125:
        if (r75 == true) goto L127;
    L130:
        int r118 = 1;
        int r84 = r144;
        int r39 = r153;
    L132:
        if ((r39 - r84) <= r118) goto L143;
        int r119 = (r39 + r84) / 2;
        float r129 = r132[(r119 - r11) * 2];
        if (r75 == false) goto L136;
    L137:
        if (r75 == true) goto L139;
    L142:
        r84 = r119;
    L141:
        r118 = 1;
        goto L132
    L139:
        if (r129 >= r23.left) goto L142;
    L140:
        r39 = r119;
        goto L141
    L136:
        if (r129 > r23.right) goto L140;
    L143:
        if (r75 == true) goto L146;
        r39 = r84;
    L146:
        int r120 = 1;
    L147:
        int r121 = r24.c(r39 + r120);
        if (r121 == (-1)) goto L149;
        int r310 = r24.d(r121);
        if (r310 <= r144) goto L149;
        if (r121 >= r144) goto L156;
        r121 = r144;
    L156:
        if (r310 > r153) goto L159;
        r153 = r310;
    L159:
        RectF r311 = new RectF(0.0f, r9, 0.0f, r10);
        int r130 = r121;
    L160:
        if (r75 == false) goto L162;
        float r85 = r132[((r153 - 1) - r11) * 2];
    L163:
        r311.left = r85;
        if (r75 == false) goto L166;
        float r86 = b(r130, r11, r132);
        r114 = true;
    L167:
        r311.right = r86;
        if (((Boolean) r25.invoke(r311, r23)).booleanValue() == true) goto L169;
        r153 = r24.m(r153);
        if (r153 == (-1)) goto L150;
        if (r153 <= r144) goto L150;
        int r87 = r24.c(r153);
        if (r87 >= r144) goto L177;
        r87 = r144;
    L177:
        r130 = r87;
    L150:
        int r76 = -1;
    L178:
        r144 = r76;
        goto L179
    L169:
        r76 = r153;
        goto L178
    L166:
        r114 = true;
        r86 = b(r153 - 1, r11, r132);
        goto L167
    L162:
        r85 = r132[(r130 - r11) * 2];
        goto L163
    L127:
        if (r117 > r164) goto L130;
    L124:
        r120 = 1;
        r39 = r153 - 1;
        goto L147
    L122:
        if (r38 >= r127) goto L124;
    L149:
        r114 = true;
        goto L150
    L54:
        r127 = b(r153 - 1, r11, r132);
        goto L55
    L51:
        r164 = r132[(r144 - r11) * 2];
    L46:
        if (r111 >= 0) goto L183;
        if (r29 <= r08) goto L48;
        return -1;
    L183:
        return -1;
    L42:
        r110 = new H5.e(r33.length - 1, r07, -1);
    L39:
        m r210 = new m(r18, r32, r04.isRtlCharAt(r18));
        r07 = 0;
        r33 = new m[]{r210};
        goto L40
    L10:
        r02 = false;
        goto L11
    L186:
        throw new IllegalArgumentException("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
    }

    public static final boolean e(Spanned r22, Class r32) {
        if (r22.nextSpanTransition(-1, r22.length(), r32) == r22.length()) goto L5;
        return true;
    L5:
        return false;
    }
}
