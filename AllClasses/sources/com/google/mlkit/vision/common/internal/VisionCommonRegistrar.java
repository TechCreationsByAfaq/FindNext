package com.google.mlkit.vision.common.internal;

import com.google.android.gms.internal.mlkit_vision_common.zzp;
import com.google.firebase.components.ComponentRegistrar;
import d4.AbstractC0984a;
import d4.C0985b;
import java.util.List;
import k3.C1266a;
import k3.b;
import k3.i;

/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    public VisionCommonRegistrar() {
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        C1266a r02 = b.a(C0985b.class);
        r02.a(new i(2, 0, AbstractC0984a.class));
        r02.f12920f = C0985b.f11126a;
        return zzp.zzi(r02.b());
    }
}
