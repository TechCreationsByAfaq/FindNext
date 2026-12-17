package S4;

import C4.s;
import android.content.res.TypedArray;
import android.graphics.Color;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class a extends m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TypedArray f6739a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f6740b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f6741c;

    public a(TypedArray r12, float r22, boolean r32) {
        this.f6739a = r12;
        this.f6740b = r22;
        this.f6741c = r32;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r6) {
        b r62 = (b) r6;
        l.g(r62, "$this$LocationComponentSettings");
        TypedArray r02 = this.f6739a;
        r62.f6742a = r02.getBoolean(51, false);
        r62.f6743b = r02.getBoolean(93, false);
        r62.f6744c = r02.getColor(92, Color.parseColor("#4A90E2"));
        r62.f6745d = r02.getDimension(94, this.f6740b * 10.0f);
        r62.f6746e = r02.getBoolean(95, false);
        r62.f6747f = r02.getColor(50, Color.parseColor("#4d89cff0"));
        r62.g = r02.getColor(49, Color.parseColor("#4d89cff0"));
        r62.f6748h = r02.getString(52);
        r62.f6749i = r02.getString(53);
        r62.j = this.f6741c;
        s r12 = s.values()[r02.getInt(90, 0)];
        l.g(r12, "<set-?>");
        r62.f6750k = r12;
        r62.f6751l = r02.getString(96);
        return C1514n.f14137a;
    }
}
