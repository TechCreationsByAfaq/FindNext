package com.mapbox.maps;

import com.mapbox.bindgen.Expected;
import com.mapbox.maps.MapboxMap;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Expected.Transformer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10979a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f10980b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CameraOptions f10981c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EdgeInsets f10982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Double f10983e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ScreenCoordinate f10984f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ MapboxMap f10985l;

    public /* synthetic */ k(List r12, CameraOptions r22, EdgeInsets r32, Double r42, ScreenCoordinate r52, MapboxMap r6, int r7) {
        this.f10979a = r7;
        this.f10980b = r12;
        this.f10981c = r22;
        this.f10982d = r32;
        this.f10983e = r42;
        this.f10984f = r52;
        this.f10985l = r6;
    }

    @Override // com.mapbox.bindgen.Expected.Transformer
    public final Object invoke(Object r9) {
        switch(this.f10979a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        List r12 = this.f10980b;
        CameraOptions r22 = this.f10981c;
        Double r42 = this.f10983e;
        ScreenCoordinate r52 = this.f10984f;
        EdgeInsets r32 = this.f10982d;
        return MapboxMap.e(r12, r22, r32, r42, r52, this.f10985l, (String) r9);
    L6:
        Double r33 = this.f10983e;
        ScreenCoordinate r43 = this.f10984f;
        List r02 = this.f10980b;
        CameraOptions r13 = this.f10981c;
        EdgeInsets r23 = this.f10982d;
        MapboxMap r53 = this.f10985l;
        return MapboxMap.AnonymousClass3.b(r02, r13, r23, r33, r43, r53, (String) r9);
    }
}
