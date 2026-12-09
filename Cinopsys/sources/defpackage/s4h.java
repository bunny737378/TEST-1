package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class s4h {
    public final TextPaint a;
    public final TextUtils.TruncateAt b;
    public final boolean c;
    public final boolean d;
    public u80 e;
    public final Layout f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final float k;
    public final Paint.FontMetricsInt l;
    public final int m;
    public final zu7[] n;
    public final Rect o = new Rect();
    public qv4 p;

    /* JADX WARN: Code duplicated, block: B:116:0x0209  */
    /* JADX WARN: Code duplicated, block: B:117:0x020b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0210  */
    /* JADX WARN: Code duplicated, block: B:120:0x0212  */
    /* JADX WARN: Code duplicated, block: B:51:0x011d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0154  */
    /* JADX WARN: Code duplicated, block: B:80:0x016b  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a7 A[PHI: r6
      0x01a7: PHI (r6v7 int) = (r6v6 int), (r6v9 int) binds: [B:94:0x01a3, B:88:0x018c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r25v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    public s4h(CharSequence charSequence, float f, TextPaint textPaint, int i, TextUtils.TruncateAt truncateAt, int i2, boolean z, int i3, int i4, int i5, int i6, int i7, int i8, lh7 lh7Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        int i9;
        Layout layoutG;
        boolean z2;
        zu7[] zu7VarArr;
        int i10;
        int i11;
        int i12;
        int i13;
        long jA;
        int i14;
        long j;
        char c;
        int i15;
        long jA2;
        int i16;
        int i17;
        long jA3;
        ?? I;
        int i18;
        Paint.FontMetricsInt fontMetricsInt;
        boolean z3;
        ?? r12;
        int i19;
        this.a = textPaint;
        this.b = truncateAt;
        this.c = z;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicB = x4h.b(i2);
        Layout.Alignment alignment = yyg.a;
        Layout.Alignment alignment2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? Layout.Alignment.ALIGN_NORMAL : yyg.b : yyg.a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z4 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, he1.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        boolean z5 = z4;
        try {
            BoringLayout.Metrics metricsA = lh7Var.a();
            double d = f;
            int iCeil = (int) Math.ceil(d);
            if (metricsA == null || lh7Var.c() > f || z5) {
                textDirectionHeuristic = textDirectionHeuristicB;
                i9 = i3;
                layoutG = ick.G(charSequence, textPaint, iCeil, charSequence.length(), textDirectionHeuristic, alignment2, i9, truncateAt, (int) Math.ceil(d), i8, z, i4, i5, i6, i7);
                z2 = false;
            } else {
                if (iCeil < 0) {
                    k17.a("negative width");
                    k17.a("negative ellipsized width");
                }
                layoutG = Build.VERSION.SDK_INT >= 33 ? n81.b(charSequence, textPaint, iCeil, alignment2, metricsA, z, truncateAt, iCeil) : hoe.A(charSequence, textPaint, iCeil, alignment2, metricsA, z, truncateAt, iCeil);
                textDirectionHeuristic = textDirectionHeuristicB;
                i9 = i3;
                z2 = true;
            }
            this.f = layoutG;
            Trace.endSection();
            int iMin = Math.min(layoutG.getLineCount(), i9);
            this.g = iMin;
            int i20 = iMin - 1;
            this.d = iMin >= i9 && (layoutG.getEllipsisCount(i20) > 0 || layoutG.getLineEnd(i20) != charSequence.length());
            if (layoutG.getText() instanceof Spanned) {
                CharSequence text = layoutG.getText();
                text.getClass();
                if (v7h.a0((Spanned) text, zu7.class) || layoutG.getText().length() <= 0) {
                    CharSequence text2 = layoutG.getText();
                    text2.getClass();
                    i10 = 0;
                    zu7VarArr = (zu7[]) ((Spanned) text2).getSpans(0, layoutG.getText().length(), zu7.class);
                } else {
                    zu7VarArr = null;
                    i10 = 0;
                }
            } else {
                zu7VarArr = null;
                i10 = 0;
            }
            this.n = zu7VarArr;
            if (zu7VarArr == null) {
                i11 = 2;
                i12 = i10;
            } else {
                zu7 zu7Var = zu7VarArr.length == 0 ? null : zu7VarArr[i10];
                if (zu7Var != null) {
                    if (zu7Var.u) {
                        i11 = 2;
                        i19 = zu7Var.x == 2 ? 1 : i19;
                        i12 = i19;
                    } else {
                        i11 = 2;
                    }
                    i19 = i10;
                    i12 = i19;
                } else {
                    i11 = 2;
                    i12 = i10;
                }
            }
            if (zu7VarArr == null) {
                i13 = i10;
            } else {
                zu7 zu7Var2 = zu7VarArr.length == 0 ? null : zu7VarArr[i10];
                if (zu7Var2 != null && zu7Var2.v && zu7Var2.x == i11) {
                    i13 = 1;
                } else {
                    i13 = i10;
                }
            }
            if (i12 == 0 || i13 == 0) {
                jA = x4h.b;
                if (z) {
                    i14 = 33;
                } else {
                    if (z2) {
                        BoringLayout boringLayout = (BoringLayout) layoutG;
                        i14 = 33;
                        if (Build.VERSION.SDK_INT >= 33) {
                            I = i70.h(boringLayout);
                        } else {
                            I = i10;
                        }
                    } else {
                        i14 = 33;
                        StaticLayout staticLayout = (StaticLayout) layoutG;
                        int i21 = Build.VERSION.SDK_INT;
                        if (i21 >= 33) {
                            I = i70.i(staticLayout);
                        } else if (i21 >= 28) {
                            I = 1;
                        } else {
                            I = i10;
                        }
                    }
                    if (I == 0) {
                        TextPaint paint = layoutG.getPaint();
                        CharSequence text3 = layoutG.getText();
                        c = ' ';
                        j = 4294967295L;
                        Rect rectN = uh7.N(paint, text3, layoutG.getLineStart(i10), layoutG.getLineEnd(i10));
                        int lineAscent = layoutG.getLineAscent(i10);
                        int i22 = rectN.top;
                        int topPadding = i22 < lineAscent ? lineAscent - i22 : layoutG.getTopPadding();
                        i15 = 1;
                        rectN = iMin != 1 ? uh7.N(paint, text3, layoutG.getLineStart(i20), layoutG.getLineEnd(i20)) : rectN;
                        int lineDescent = layoutG.getLineDescent(i20);
                        int i23 = rectN.bottom;
                        int bottomPadding = i23 > lineDescent ? i23 - lineDescent : layoutG.getBottomPadding();
                        jA2 = (topPadding == 0 && bottomPadding == 0) ? jA2 : x4h.a(topPadding, bottomPadding);
                        if (i12 != 0) {
                            i16 = i10;
                        } else {
                            i16 = (int) (jA2 >> c);
                        }
                        if (i13 != 0) {
                            i17 = i10;
                        } else {
                            i17 = (int) (jA2 & j);
                        }
                        jA3 = x4h.a(i16, i17);
                    }
                    jA2 = jA;
                    if (i12 != 0) {
                        i16 = i10;
                    } else {
                        i16 = (int) (jA2 >> c);
                    }
                    if (i13 != 0) {
                        i17 = i10;
                    } else {
                        i17 = (int) (jA2 & j);
                    }
                    jA3 = x4h.a(i16, i17);
                }
                c = ' ';
                j = 4294967295L;
                i15 = 1;
                jA2 = jA;
                if (i12 != 0) {
                    i16 = i10;
                } else {
                    i16 = (int) (jA2 >> c);
                }
                if (i13 != 0) {
                    i17 = i10;
                } else {
                    i17 = (int) (jA2 & j);
                }
                jA3 = x4h.a(i16, i17);
            } else {
                jA3 = x4h.b;
                jA = jA3;
                c = ' ';
                j = 4294967295L;
                i14 = 33;
                i15 = 1;
            }
            if (zu7VarArr != null) {
                int length2 = zu7VarArr.length;
                int iMax = i10;
                int iMax2 = iMax;
                for (int i24 = iMax2; i24 < length2; i24++) {
                    zu7 zu7Var3 = zu7VarArr[i24];
                    int i25 = zu7Var3.C;
                    iMax = i25 < 0 ? Math.max(iMax, Math.abs(i25)) : iMax;
                    int i26 = zu7Var3.D;
                    if (i26 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i26));
                    }
                }
                jA = (iMax == 0 && iMax2 == 0) ? x4h.b : x4h.a(iMax, iMax2);
            }
            this.h = Math.max((int) (jA3 >> c), (int) (jA >> c));
            this.i = Math.max((int) (jA3 & j), (int) (jA & j));
            TextPaint textPaint2 = this.a;
            zu7[] zu7VarArr2 = this.n;
            int i27 = this.g - i15;
            Layout layout = this.f;
            if (layout.getLineStart(i27) != layout.getLineEnd(i27) || zu7VarArr2 == null || zu7VarArr2.length == 0) {
                i18 = i10;
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                zu7 zu7Var4 = (zu7) ze0.N0(zu7VarArr2);
                int length3 = spannableString.length();
                if (i27 == 0 || !(z3 = zu7Var4.v)) {
                    boolean z6 = zu7Var4.v;
                    z3 = z6 ? 1 : 0;
                    r12 = z6;
                } else {
                    r12 = i10;
                }
                spannableString.setSpan(new zu7(zu7Var4.q, length3, r12, z3, zu7Var4.w, zu7Var4.x), i10, spannableString.length(), i14);
                i18 = i10;
                StaticLayout staticLayoutG = ick.G(spannableString, textPaint2, Integer.MAX_VALUE, spannableString.length(), textDirectionHeuristic, ah7.a(), Integer.MAX_VALUE, null, Integer.MAX_VALUE, 0, this.c, 0, 0, 0, 0);
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutG.getLineAscent(i18);
                fontMetricsInt.descent = staticLayoutG.getLineDescent(i18);
                fontMetricsInt.top = staticLayoutG.getLineTop(i18);
                fontMetricsInt.bottom = staticLayoutG.getLineBottom(i18);
            }
            this.m = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (d(i20) - g(i20))) : i18;
            this.l = fontMetricsInt;
            Layout layout2 = this.f;
            this.j = qt.x(layout2, i20, layout2.getPaint());
            Layout layout3 = this.f;
            this.k = qt.y(layout3, i20, layout3.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z = this.d;
        Layout layout = this.f;
        return (z ? layout.getLineBottom(this.g - 1) : layout.getHeight()) + this.h + this.i + this.m;
    }

    public final float b(int i) {
        if (i == this.g - 1) {
            return this.j + this.k;
        }
        return 0.0f;
    }

    public final qv4 c() {
        qv4 qv4Var = this.p;
        if (qv4Var != null) {
            return qv4Var;
        }
        qv4 qv4Var2 = new qv4(this.f);
        this.p = qv4Var2;
        return qv4Var2;
    }

    public final float d(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.g;
        int i3 = i2 - 1;
        Layout layout = this.f;
        if (i != i3 || (fontMetricsInt = this.l) == null) {
            return this.h + layout.getLineBottom(i) + (i == i2 + (-1) ? this.i : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    public final int e(int i) {
        ThreadLocal threadLocal = x4h.a;
        Layout layout = this.f;
        return (layout.getEllipsisCount(i) <= 0 || this.b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i) : layout.getText().length();
    }

    public final int f(int i) {
        int i2 = this.g;
        if (i2 <= 0) {
            return 0;
        }
        Layout layout = this.f;
        if (i >= layout.getText().length()) {
            return i2 - 1;
        }
        if (i <= 0) {
            return 0;
        }
        int lineForOffset = layout.getLineForOffset(i);
        int i3 = i2 - 1;
        return lineForOffset > i3 ? i3 : lineForOffset;
    }

    public final float g(int i) {
        return this.f.getLineTop(i) + (i == 0 ? 0 : this.h);
    }

    public final float h(int i, boolean z) {
        return b(f(i)) + c().f(i, true, z);
    }

    public final float i(int i, boolean z) {
        return b(f(i)) + c().f(i, false, z);
    }

    public final u80 j() {
        u80 u80Var = this.e;
        if (u80Var != null) {
            return u80Var;
        }
        Layout layout = this.f;
        u80 u80Var2 = new u80(layout.getText(), layout.getText().length(), this.a.getTextLocale());
        this.e = u80Var2;
        return u80Var2;
    }

    public final void k(Canvas canvas) {
        if (canvas.getClipBounds(this.o)) {
            int i = this.h;
            if (i != 0) {
                canvas.translate(0.0f, i);
            }
            ThreadLocal threadLocal = x4h.a;
            Object zygVar = threadLocal.get();
            if (zygVar == null) {
                zygVar = new zyg();
                threadLocal.set(zygVar);
            }
            zyg zygVar2 = (zyg) zygVar;
            zygVar2.a = canvas;
            try {
                this.f.draw(zygVar2);
                zygVar2.a = null;
                if (i != 0) {
                    canvas.translate(0.0f, (-1.0f) * i);
                }
            } catch (Throwable th) {
                zygVar2.a = null;
                throw th;
            }
        }
    }
}
