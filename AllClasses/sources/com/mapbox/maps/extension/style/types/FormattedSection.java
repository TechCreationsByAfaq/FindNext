package com.mapbox.maps.extension.style.types;

import A.AbstractC0028w;
import android.graphics.Color;
import android.util.Log;
import com.mapbox.bindgen.Value;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import p5.AbstractC1546l;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class FormattedSection {
    private Double fontScale;
    private List<String> fontStack;
    private final String text;
    private String textColor;

    public FormattedSection(String r9) {
        l.g(r9, "text");
        Double r32 = null;
        List r42 = null;
        String r52 = null;
        this(r9, r32, r42, r52, 14, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FormattedSection copy$default(FormattedSection r02, String r12, Double r22, List r32, String r42, int r52, Object r6) {
        if ((r52 & 1) == 0) goto L6;
        r12 = r02.text;
    L6:
        if ((r52 & 2) == 0) goto L9;
        r22 = r02.fontScale;
    L9:
        if ((r52 & 4) == 0) goto L12;
        r32 = r02.fontStack;
    L12:
        if ((r52 & 8) == 0) goto L15;
        r42 = r02.textColor;
    L15:
        return r02.copy(r12, r22, r32, r42);
    }

    public final String component1() {
        return this.text;
    }

    public final Double component2() {
        return this.fontScale;
    }

    public final List<String> component3() {
        return this.fontStack;
    }

    public final String component4() {
        return this.textColor;
    }

    public final FormattedSection copy(String r22, Double r32, List<String> r42, String r52) {
        l.g(r22, "text");
        return new FormattedSection(r22, r32, r42, r52);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof FormattedSection) == true) goto L8;
        return false;
    L8:
        FormattedSection r53 = (FormattedSection) r52;
        if (l.c(this.text, r53.text) == true) goto L12;
        return false;
    L12:
        if (l.c(this.fontScale, r53.fontScale) == true) goto L15;
        return false;
    L15:
        if (l.c(this.fontStack, r53.fontStack) == true) goto L18;
        return false;
    L18:
        if (l.c(this.textColor, r53.textColor) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final Double getFontScale() {
        return this.fontScale;
    }

    public final List<String> getFontStack() {
        return this.fontStack;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final int getTextColorAsInt() {
        String r02 = this.textColor;
        if (r02 == null) goto L18;
        Matcher r03 = Pattern.compile("rgba?\\s*\\(\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,?\\s*(\\d+\\.?\\d*)?\\s*\\)").matcher(r02);
        l.f(r03, "m");
        if (r03.matches() == true) goto L7;
    L13:
        Log.e("ColorUtils", "Not a valid rgb/rgba value");
        Integer r04 = null;
    L14:
        if (r04 == null) goto L18;
        return r04.intValue();
    L7:
        if (r03.groupCount() != 4) goto L13;
        String r12 = r03.group(4);
        if (r12 == null) goto L11;
        float r13 = Float.parseFloat(r12);
    L12:
        String r22 = r03.group(1);
        l.d(r22);
        int r23 = (int) Float.parseFloat(r22);
        String r32 = r03.group(2);
        l.d(r32);
        int r33 = (int) Float.parseFloat(r32);
        String r05 = r03.group(3);
        l.d(r05);
        r04 = Integer.valueOf(Color.argb((int) ((r13 * 255.0f) + 0.5f), r23, r33, (int) Float.parseFloat(r05)));
        goto L14
    L11:
        r13 = 1.0f;
    L18:
        throw new IllegalStateException("Property textColor is not set.");
    }

    public int hashCode() {
        int r02 = this.text.hashCode() * 31;
        Double r12 = this.fontScale;
        int r22 = 0;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r03 = (r02 + r13) * 31;
        List<String> r14 = this.fontStack;
        if (r14 != null) goto L9;
        int r15 = 0;
    L10:
        int r04 = (r03 + r15) * 31;
        String r16 = this.textColor;
        if (r16 == null) goto L15;
        r22 = r16.hashCode();
    L15:
        return r04 + r22;
    L9:
        r15 = r14.hashCode();
        goto L10
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final void setFontScale(Double r12) {
        this.fontScale = r12;
    }

    public final void setFontStack(List<String> r12) {
        this.fontStack = r12;
    }

    public final void setTextColor(String r12) {
        this.textColor = r12;
    }

    public final void setTextColorAsInt(int r8) {
        NumberFormat r52 = NumberFormat.getNumberInstance(Locale.US);
        l.e(r52, "null cannot be cast to non-null type java.text.DecimalFormat");
        DecimalFormat r53 = (DecimalFormat) r52;
        r53.applyPattern("#.########");
        String r12 = r53.format(((r8 >> 24) & 255) / 255.0d);
        l.f(r12, "decimalFormat.format(alpha)");
        this.textColor = String.format(Locale.US, "rgba(%d, %d, %d, %s)", Arrays.copyOf(new Object[]{Integer.valueOf((r8 >> 16) & 255), Integer.valueOf((r8 >> 8) & 255), Integer.valueOf(r8 & 255), r12}, 4));
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("FormattedSection(text=");
        r02.append(this.text);
        r02.append(", fontScale=");
        r02.append(this.fontScale);
        r02.append(", fontStack=");
        r02.append(this.fontStack);
        r02.append(", textColor=");
        return AbstractC0028w.q(r02, this.textColor, ')');
    }

    public final Value toValue$extension_style_release() {
        HashMap r02 = new HashMap();
        Double r12 = this.fontScale;
        if (r12 == null) goto L5;
        r02.put("font-scale", new Value(r12.doubleValue()));
    L5:
        List<String> r13 = this.fontStack;
        if (r13 == null) goto L12;
        ArrayList r22 = new ArrayList(AbstractC1547m.i0(r13));
        Iterator<T> r14 = r13.iterator();
    L9:
        if (r14.hasNext() == false) goto L11;
        r22.add(new Value((String) r14.next()));
        goto L9
    L11:
        r02.put("text-font", new Value(r22));
    L12:
        String r15 = this.textColor;
        if (r15 == null) goto L16;
        r02.put("text-color", new Value(r15));
    L16:
        return new Value(AbstractC1546l.e0(new Value[]{new Value(this.text), new Value(r02)}));
    }

    public FormattedSection(String r9, Double r10) {
        l.g(r9, "text");
        List r42 = null;
        String r52 = null;
        this(r9, r10, r42, r52, 12, null);
    }

    public FormattedSection(String r9, Double r10, List<String> r11) {
        l.g(r9, "text");
        String r52 = null;
        this(r9, r10, r11, r52, 8, null);
    }

    public FormattedSection(String r22, Double r32, List<String> r42, String r52) {
        l.g(r22, "text");
        this.text = r22;
        this.fontScale = r32;
        this.fontStack = r42;
        this.textColor = r52;
    }

    public /* synthetic */ FormattedSection(String r22, Double r32, List r42, String r52, int r6, f r7) {
        if ((r6 & 2) == 0) goto L6;
        r32 = null;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r42 = null;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r52 = null;
    L11:
        this(r22, r32, r42, r52);
    }
}
