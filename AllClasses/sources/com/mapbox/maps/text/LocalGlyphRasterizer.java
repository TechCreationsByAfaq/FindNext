package com.mapbox.maps.text;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;

/* loaded from: classes.dex */
class LocalGlyphRasterizer {
    private final int borderSize;
    private final Rect bounds;
    private final Canvas canvas;
    private final FontMetrics fontMetrics;
    private final GlyphMetrics glyphMetrics;
    private final Paint paint;
    private final float sdfScale;
    private boolean useSystemFont;

    /* renamed from: com.mapbox.maps.text.LocalGlyphRasterizer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public class FontMetrics {
        float ascender;
        float descender;
        int fontID;
        final /* synthetic */ LocalGlyphRasterizer this$0;

        private FontMetrics(LocalGlyphRasterizer r12) {
            this.this$0 = r12;
        }

        public /* synthetic */ FontMetrics(LocalGlyphRasterizer r12, AnonymousClass1 r22) {
            this(r12);
        }
    }

    public class GlyphMetrics {
        float advance;
        float ascender;
        float descender;
        Bitmap glyphBitmap;
        float height;
        float left;
        final /* synthetic */ LocalGlyphRasterizer this$0;
        float top;
        float width;

        private GlyphMetrics(LocalGlyphRasterizer r12) {
            this.this$0 = r12;
        }

        public /* synthetic */ GlyphMetrics(LocalGlyphRasterizer r12, AnonymousClass1 r22) {
            this(r12);
        }
    }

    public LocalGlyphRasterizer() {
        this.sdfScale = 2.0f;
        this.borderSize = Math.round(6.0f);
        AnonymousClass1 r12 = null;
        this.glyphMetrics = new GlyphMetrics(this, r12);
        this.fontMetrics = new FontMetrics(this, r12);
        this.bounds = new Rect();
        Paint r02 = new Paint();
        this.paint = r02;
        r02.setAntiAlias(true);
        r02.setTextSize(48.0f);
        this.canvas = new Canvas();
        this.useSystemFont = false;
    }

    public FontMetrics getFontMetrics(String r32, boolean r42) {
        if (this.useSystemFont == false) goto L9;
        Paint r33 = this.paint;
        if (r42 == false) goto L7;
        Typeface r43 = Typeface.DEFAULT_BOLD;
    L8:
        r33.setTypeface(r43);
    L10:
        Paint.FontMetrics r34 = this.paint.getFontMetrics();
        FontMetrics r44 = this.fontMetrics;
        r44.ascender = Math.abs(r34.top) / 2.0f;
        FontMetrics r45 = this.fontMetrics;
        r45.descender = Math.abs(r34.bottom) / 2.0f;
        FontMetrics r35 = this.fontMetrics;
        r35.fontID = this.paint.getTypeface().hashCode();
        return this.fontMetrics;
    L7:
        r43 = Typeface.DEFAULT;
        goto L8
    L9:
        this.paint.setTypeface(Typeface.create(r32, r42 ? 1 : 0));
        goto L10
    }

    public GlyphMetrics getGlyphMetrics(String r52, boolean r6, char r7) {
        String r72 = String.valueOf(r7);
        if (this.useSystemFont == false) goto L9;
        Paint r53 = this.paint;
        if (r6 == false) goto L7;
        Typeface r62 = Typeface.DEFAULT_BOLD;
    L8:
        r53.setTypeface(r62);
    L10:
        this.paint.getTextBounds(r72, 0, 1, this.bounds);
        GlyphMetrics r54 = this.glyphMetrics;
        Rect r63 = this.bounds;
        r54.left = r63.left / 2.0f;
        r54.width = r63.width() / 2.0f;
        this.glyphMetrics.height = this.bounds.height() / 2.0f;
        this.glyphMetrics.top = Math.abs(this.bounds.top) / 2.0f;
        this.glyphMetrics.advance = this.paint.measureText(r72, 0, 1) / 2.0f;
        if (this.bounds.width() <= 0) goto L16;
        if (this.bounds.height() <= 0) goto L16;
        this.glyphMetrics.glyphBitmap = Bitmap.createBitmap((this.borderSize * 2) + this.bounds.width(), (this.borderSize * 2) + this.bounds.height(), Bitmap.Config.ARGB_8888);
        this.canvas.setBitmap(this.glyphMetrics.glyphBitmap);
        int r55 = this.borderSize;
        Rect r64 = this.bounds;
        float r02 = r55 - r64.left;
        float r56 = r55 - r64.top;
        this.canvas.drawColor(-1);
        this.canvas.drawText(r72, r02, r56, this.paint);
    L16:
        return this.glyphMetrics;
    L7:
        r62 = Typeface.DEFAULT;
        goto L8
    L9:
        this.paint.setTypeface(Typeface.create(r52, r6 ? 1 : 0));
        goto L10
    }

    public void useSystemFont() {
        this.useSystemFont = true;
    }
}
