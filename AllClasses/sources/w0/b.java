package W0;

import S.C;
import S.C0464d;
import S.C0467e0;
import S.Q;
import S0.E;
import U0.i;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import k0.C1246f;
import l0.P;

/* loaded from: classes.dex */
public final class b extends CharacterStyle implements UpdateAppearance {

    /* renamed from: a, reason: collision with root package name */
    public final P f7169a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7170b;

    /* renamed from: c, reason: collision with root package name */
    public final C0467e0 f7171c;

    /* renamed from: d, reason: collision with root package name */
    public final C f7172d;

    public b(P r32, float r42) {
        this.f7169a = r32;
        this.f7170b = r42;
        this.f7171c = C0464d.M(new C1246f(9205357640488583168L), Q.f6396f);
        this.f7172d = C0464d.E(new E(this, 1));
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint r22) {
        i.b(r22, this.f7170b);
        r22.setShader((Shader) this.f7172d.getValue());
    }
}
