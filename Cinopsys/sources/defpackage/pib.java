package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes.dex */
public final class pib extends ReplacementSpan {
    public int A;
    public int B;
    public boolean C;
    public final float q;
    public final int t;
    public final float u;
    public final int v;
    public final float w;
    public final float x;
    public final byte y;
    public Paint.FontMetricsInt z;

    /* JADX WARN: Multi-variable type inference failed */
    public pib(float f, int i, float f2, int i2, w04 w04Var, int i3) {
        float fW0 = i == 0 ? w04Var.W0(qt.M(f, 4294967296L)) : 0.0f;
        float fW1 = i2 == 0 ? w04Var.W0(qt.M(f2, 4294967296L)) : 0.0f;
        this.q = f;
        this.t = i;
        this.u = f2;
        this.v = i2;
        this.w = fW0;
        this.x = fW1;
        this.y = i3;
    }

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.z;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        e77.X("fontMetrics");
        throw null;
    }

    public final int b() {
        if (!this.C) {
            k17.c("PlaceholderSpan is not laid out yet.");
        }
        return this.B;
    }

    public final int c() {
        if (!this.C) {
            k17.c("PlaceholderSpan is not laid out yet.");
        }
        return this.A;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float f;
        float f2;
        this.C = true;
        float textSize = paint.getTextSize();
        this.z = paint.getFontMetricsInt();
        if (a().descent <= a().ascent) {
            k17.a("Invalid fontMetrics: line height can not be negative.");
        }
        int i3 = this.t;
        if (i3 == 0) {
            f = this.w;
        } else {
            if (i3 != 1) {
                k17.b("Unsupported unit.");
                qp3.j();
                return 0;
            }
            f = this.q * textSize;
        }
        this.A = aab.S(f);
        int i4 = this.v;
        if (i4 == 0) {
            f2 = this.x;
        } else {
            if (i4 != 1) {
                k17.b("Unsupported unit.");
                qp3.j();
                return 0;
            }
            f2 = this.u * textSize;
        }
        this.B = aab.S(f2);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            switch (this.y) {
                case 0:
                    if (fontMetricsInt.ascent > (-b())) {
                        fontMetricsInt.ascent = -b();
                    }
                    break;
                case 1:
                case 4:
                    if (b() + fontMetricsInt.ascent > fontMetricsInt.descent) {
                        fontMetricsInt.descent = b() + fontMetricsInt.ascent;
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - b()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - b();
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < b()) {
                        int iB = fontMetricsInt.ascent - ((b() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = iB;
                        fontMetricsInt.descent = b() + iB;
                    }
                    break;
                default:
                    k17.a("Unknown verticalAlign.");
                    break;
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        return c();
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }
}
