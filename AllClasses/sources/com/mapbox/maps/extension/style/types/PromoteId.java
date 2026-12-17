package com.mapbox.maps.extension.style.types;

import A.AbstractC0028w;
import K2.h;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o5.C1507g;
import p5.AbstractC1557w;
import s4.C1686c;
import y1.C1958c;
import z4.C1990a;

/* loaded from: classes.dex */
public final class PromoteId {
    public static final C1990a Companion = null;
    private final C1686c expression;
    private final String propertyName;
    private final String sourceId;

    static {
        Companion = new C1990a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PromoteId(String r32) {
        l.g(r32, "propertyName");
        this(r32, null, 2, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Value a(PromoteId r02, String r12) {
        return toValue$lambda$0(r02, r12);
    }

    public static /* synthetic */ PromoteId copy$default(PromoteId r02, String r12, String r22, int r32, Object r42) {
        if ((r32 & 1) == 0) goto L6;
        r12 = r02.propertyName;
    L6:
        if ((r32 & 2) == 0) goto L9;
        r22 = r02.sourceId;
    L9:
        return r02.copy(r12, r22);
    }

    private static final Value toValue$lambda$0(PromoteId r12, String r22) {
        l.g(r12, "this$0");
        l.g(r22, "it");
        return Value.valueOf(r12.propertyName);
    }

    public final String component1() {
        return this.propertyName;
    }

    public final String component2() {
        return this.sourceId;
    }

    public final PromoteId copy(String r22, String r32) {
        l.g(r22, "propertyName");
        return new PromoteId(r22, r32);
    }

    public boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof PromoteId) == true) goto L8;
        return false;
    L8:
        PromoteId r53 = (PromoteId) r52;
        if (l.c(this.propertyName, r53.propertyName) == true) goto L12;
        return false;
    L12:
        if (l.c(this.sourceId, r53.sourceId) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final C1686c getExpression() {
        return this.expression;
    }

    public final String getPropertyName() {
        return this.propertyName;
    }

    public final String getSourceId() {
        return this.sourceId;
    }

    public int hashCode() {
        int r02 = this.propertyName.hashCode() * 31;
        String r12 = this.sourceId;
        if (r12 != null) goto L5;
        int r13 = 0;
    L7:
        return r02 + r13;
    L5:
        r13 = r12.hashCode();
        goto L7
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("PromoteId(propertyName=");
        r02.append(this.propertyName);
        r02.append(", sourceId=");
        return AbstractC0028w.q(r02, this.sourceId, ')');
    }

    public final Value toValue$extension_style_release() {
        Value r02 = Value.fromJson(this.propertyName).getValueOrElse(new C1958c(this, 2));
        l.f(r02, "fromJson(propertyName).g…e.valueOf(propertyName) }");
        Value r03 = r02;
        String r12 = this.sourceId;
        if (r12 != null) goto L5;
        return r03;
    L5:
        return new Value(AbstractC1557w.W(new C1507g[]{new C1507g(r12, r03)}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PromoteId(C1686c r32) {
        l.g(r32, "expression");
        this(r32, null, 2, 0 == true ? 1 : 0);
    }

    public PromoteId(String r22, String r32) {
        l.g(r22, "propertyName");
        this.propertyName = r22;
        this.sourceId = r32;
        C1686c r33 = null;
        Value r23 = Value.fromJson(r22).getValue();     // Catch: Throwable -> L8
        if (r23 == null) goto L6;
        r33 = h.U(r23);     // Catch: Throwable -> L8
    L6:
        this.expression = r33;
    }

    public /* synthetic */ PromoteId(String r12, String r22, int r32, f r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = null;
    L5:
        this(r12, r22);
    }

    public /* synthetic */ PromoteId(C1686c r12, String r22, int r32, f r42) {
        if ((r32 & 2) == 0) goto L5;
        r22 = null;
    L5:
        this(r12, r22);
    }

    public PromoteId(C1686c r22, String r32) {
        l.g(r22, "expression");
        String r23 = r22.toJson();
        l.f(r23, "expression.toJson()");
        this(r23, r32);
    }
}
