package defpackage;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes.dex */
public final class zu7 implements LineHeightSpan {
    public int C;
    public int D;
    public final float q;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final float w;
    public final int x;
    public int y = Integer.MIN_VALUE;
    public int z = Integer.MIN_VALUE;
    public int A = Integer.MIN_VALUE;
    public int B = Integer.MIN_VALUE;

    public zu7(float f, int i, boolean z, boolean z2, float f2, int i2) {
        this.q = f;
        this.t = i;
        this.u = z;
        this.v = z2;
        this.w = f2;
        this.x = i2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            k17.c("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        float fAbs = this.w;
        float f = this.q;
        int i5 = this.t;
        boolean z = this.u;
        boolean z2 = this.v;
        int i6 = this.x;
        if (i6 == 3) {
            int i7 = fontMetricsInt.ascent;
            int i8 = fontMetricsInt.descent;
            int i9 = i8 - i7;
            if (i9 > 0) {
                boolean z3 = i == 0;
                boolean z4 = i2 == i5;
                if (z3 && z4 && z && z2) {
                    return;
                }
                int iCeil = (int) Math.ceil(f);
                int i10 = iCeil - i9;
                if (i10 <= 0) {
                    if (z3) {
                        this.C = 0;
                    }
                    if (z4) {
                        this.D = 0;
                        return;
                    }
                    return;
                }
                if (fAbs == -1.0f) {
                    fAbs = Math.abs(i7) / i9;
                }
                int iCeil2 = ((int) Math.ceil((1.0f - fAbs) * i10)) + i8;
                int iMin = (z3 && z) ? i7 : Math.min(i7, iCeil2 - iCeil);
                int iMax = (z4 && z2) ? i8 : Math.max(i8, iCeil2);
                if (z3) {
                    this.C = i7 - iMin;
                }
                if (z4) {
                    this.D = iMax - i8;
                }
                fontMetricsInt.ascent = iMin;
                fontMetricsInt.descent = iMax;
                return;
            }
            return;
        }
        int i11 = fontMetricsInt.descent;
        int i12 = fontMetricsInt.ascent;
        if (i11 - i12 > 0) {
            boolean z5 = i == 0;
            boolean z6 = i2 == i5;
            if (z5 && z6 && z && z2 && i6 != 2) {
                return;
            }
            if (this.y == Integer.MIN_VALUE) {
                int iCeil3 = (int) Math.ceil(f);
                int i13 = iCeil3 - (i11 - i12);
                if (i6 != 1 || i13 > 0) {
                    if (fAbs == -1.0f) {
                        fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                    }
                    float f2 = i13;
                    int iCeil4 = (int) (i13 <= 0 ? Math.ceil(f2 * fAbs) : Math.ceil((1.0f - fAbs) * f2));
                    int i14 = fontMetricsInt.descent;
                    int i15 = iCeil4 + i14;
                    this.A = i15;
                    int i16 = i15 - iCeil3;
                    this.z = i16;
                    if (i6 == 0 || i13 >= 0) {
                        if (z) {
                            i16 = fontMetricsInt.ascent;
                        }
                        this.y = i16;
                        if (z2) {
                            i15 = i14;
                        }
                        this.B = i15;
                        this.C = fontMetricsInt.ascent - i16;
                        this.D = i15 - i14;
                    } else if (i6 == 2) {
                        int i17 = fontMetricsInt.ascent;
                        this.y = z ? Math.max(i17, i16) : Math.min(i17, i16);
                        int i18 = fontMetricsInt.descent;
                        int i19 = this.A;
                        this.B = z2 ? Math.min(i18, i19) : Math.max(i18, i19);
                        this.C = 0;
                        this.D = 0;
                    }
                } else {
                    int i20 = fontMetricsInt.ascent;
                    this.z = i20;
                    int i21 = fontMetricsInt.descent;
                    this.A = i21;
                    this.y = i20;
                    this.B = i21;
                    this.C = 0;
                    this.D = 0;
                }
            }
            fontMetricsInt.ascent = z5 ? this.y : this.z;
            fontMetricsInt.descent = z6 ? this.B : this.A;
        }
    }
}
