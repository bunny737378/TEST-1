package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.LineHeightSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zv {
    public final dw a;
    public final int b;
    public final long c;
    public final s4h d;
    public final CharSequence e;
    public final float f;
    public final boolean g;
    public final float h;
    public final List i;

    /* JADX WARN: Code duplicated, block: B:213:0x0322  */
    /* JADX WARN: Code duplicated, block: B:216:0x035d  */
    /* JADX WARN: Code duplicated, block: B:218:0x0377  */
    /* JADX WARN: Code duplicated, block: B:219:0x0390  */
    /* JADX WARN: Code duplicated, block: B:221:0x0394  */
    /* JADX WARN: Code duplicated, block: B:223:0x0398 A[LOOP:1: B:222:0x0396->B:223:0x0398, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:226:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:227:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:229:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:231:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:232:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:238:0x0415  */
    /* JADX WARN: Code duplicated, block: B:241:0x041e  */
    /* JADX WARN: Code duplicated, block: B:242:0x0420  */
    /* JADX WARN: Code duplicated, block: B:268:0x0482  */
    /* JADX WARN: Code duplicated, block: B:270:0x0498  */
    /* JADX WARN: Code duplicated, block: B:272:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:273:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:274:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:275:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:276:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:278:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:286:0x047c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x013c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0155  */
    /* JADX WARN: Instruction removed from duplicated block: B:221:0x0394, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:227:0x03c5, please report this as an issue */
    public zv(dw dwVar, int i, int i2, long j) {
        boolean z;
        f2g f2gVar;
        t5h t5hVar;
        char c;
        int i3;
        int i4;
        int i5;
        TextUtils.TruncateAt truncateAt;
        TextUtils.TruncateAt truncateAt2;
        int i6;
        zv zvVar;
        int i7;
        int i8;
        int i9;
        Layout layout;
        rie[] rieVarArr;
        CharSequence charSequence;
        Spanned spanned;
        ArrayList arrayList;
        int i10;
        List list;
        int spanEnd;
        int iF;
        boolean z2;
        boolean z3;
        boolean z4;
        b1d b1dVar;
        boolean z5;
        float fI;
        int iC;
        float fH;
        int iC2;
        float fC;
        int iB;
        float f;
        float fB;
        float fC2;
        int i11;
        Spanned spanned2;
        yu7 yu7Var;
        int i12;
        Paint.FontMetricsInt fontMetricsInt;
        int i13;
        py pyVar = dwVar.A;
        CharSequence charSequence2 = dwVar.B;
        this.a = dwVar;
        this.b = i;
        this.c = j;
        if (g63.i(j) != 0 || g63.j(j) != 0) {
            k17.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i < 1) {
            k17.a("maxLines should be greater than 0");
        }
        Spanned spanned3 = charSequence2 instanceof Spanned ? (Spanned) charSequence2 : null;
        boolean z6 = (spanned3 == null || spanned3.nextSpanTransition(-1, spanned3.length(), LineHeightSpan.class) == spanned3.length()) ? false : true;
        t5h t5hVar2 = dwVar.t;
        t3b t3bVar = t5hVar2.b;
        t3b t3bVar2 = t5hVar2.b;
        f2g f2gVar2 = t5hVar2.a;
        boolean z7 = ((t3bVar.d & 1095216660480L) == 0 || z6) ? false : true;
        this.g = z7;
        if (i2 == 2) {
            f2gVar = f2gVar2;
            t5hVar = t5hVar2;
            if (e6h.a(f2gVar.i, qt.D(0))) {
                z = z7;
            } else {
                z = z7;
                if (!e6h.a(f2gVar.i, qt.M(Float.NaN, 0L)) && (i13 = t3bVar2.b) != 0 && i13 != 5 && i13 != 4 && charSequence2.length() != 0) {
                    Spannable spannableString = charSequence2 instanceof Spannable ? (Spannable) charSequence2 : null;
                    spannableString = spannableString == null ? new SpannableString(charSequence2) : spannableString;
                    if (!v7h.a0(spannableString, hz6.class)) {
                        spannableString.setSpan(new hz6(), spannableString.length() - 1, spannableString.length() - 1, 33);
                    }
                    charSequence2 = spannableString;
                }
            }
        } else {
            z = z7;
            f2gVar = f2gVar2;
            t5hVar = t5hVar2;
        }
        this.e = charSequence2;
        if (z) {
            this.f = leg.Q0(t3bVar2.d, pyVar.getTextSize(), dwVar.y);
        }
        int i14 = t3bVar2.b;
        int i15 = i14 == 1 ? 3 : i14 == 2 ? 4 : i14 == 3 ? 2 : (i14 == 5 || i14 != 6) ? 0 : 1;
        int i16 = i14 == 4 ? 1 : 0;
        char c2 = t3bVar2.i == 2 ? Build.VERSION.SDK_INT <= 32 ? (char) 2 : (char) 4 : (char) 0;
        int i17 = t3bVar2.h;
        int i18 = i17 & 255;
        if (i18 == 1) {
            c = 0;
        } else if (i18 == 2) {
            c = 1;
        } else if (i18 == 3) {
            c = 2;
        } else {
            c = 0;
        }
        int i19 = (i17 >> 8) & 255;
        if (i19 == 1) {
            i3 = 0;
        } else if (i19 == 2) {
            i3 = 1;
        } else if (i19 == 3) {
            i3 = 2;
        } else if (i19 == 4) {
            i3 = 3;
        } else {
            i3 = 0;
        }
        int i20 = (i17 >> 16) & 255;
        if (i20 == 1) {
            i5 = 0;
            i4 = 2;
        } else {
            i4 = 2;
            i5 = i20 == 2 ? 1 : 0;
        }
        if (i2 == i4) {
            truncateAt = TextUtils.TruncateAt.END;
        } else {
            if (i2 == 5) {
                truncateAt2 = TextUtils.TruncateAt.MIDDLE;
            } else if (i2 == 4) {
                truncateAt2 = TextUtils.TruncateAt.START;
            } else {
                truncateAt = null;
            }
            truncateAt = truncateAt2;
        }
        s4h s4hVarA = a(i15, i16, truncateAt, i, c2, c, i3, i5, charSequence2);
        int i21 = i15;
        CharSequence charSequence3 = charSequence2;
        Layout layout2 = s4hVarA.f;
        if (Build.VERSION.SDK_INT >= 35 || pyVar.getLetterSpacing() == 0.0f || (!(i2 == 4 || i2 == 5) || layout2.getEllipsisCount(0) <= 0)) {
            i6 = 2;
            zvVar = this;
            i7 = i;
            i8 = i21;
        } else {
            int ellipsisStart = layout2.getEllipsisStart(0);
            CharSequence charSequenceConcat = TextUtils.concat(charSequence3.subSequence(0, ellipsisStart), "…", charSequence3.subSequence(layout2.getEllipsisCount(0) + ellipsisStart, charSequence3.length()));
            zvVar = this;
            i7 = i;
            i8 = i21;
            s4hVarA = zvVar.a(i8, i16, truncateAt, i7, c2, c, i3, i5, charSequenceConcat);
            i6 = 2;
        }
        int i22 = s4hVarA.g;
        if (i2 == i6) {
            if (s4hVarA.a() <= g63.g(j) || i7 <= 1) {
                i9 = 2;
            } else {
                int iG = g63.g(j);
                for (int i23 = 0; i23 < i22; i23++) {
                    if (s4hVarA.d(i23) > iG) {
                        i22 = i23;
                        break;
                    }
                }
                if (i22 < 0 || i22 == zvVar.b) {
                    i9 = 2;
                } else {
                    i9 = 2;
                    s4hVarA = zvVar.a(i8, i16, truncateAt, i22 < 1 ? 1 : i22, c2, c, i3, i5, zvVar.e);
                }
                zvVar.d = s4hVarA;
            }
            layout = s4hVarA.f;
            boolean z8 = s4hVarA.d;
            if (zvVar.g || Float.isNaN(zvVar.f)) {
                zvVar.f = s4hVarA.a();
            } else {
                float fA = zvVar.f - s4hVarA.a();
                yu7 yu7Var2 = t3bVar2.g;
                if (yu7Var2 != null) {
                    i12 = yu7Var2.c;
                    yu7Var = yu7Var2;
                } else {
                    yu7 yu7Var3 = yu7.d;
                    yu7Var = yu7Var3;
                    i12 = yu7Var3.c;
                }
                int i24 = yu7Var.b;
                boolean z9 = (i24 & 1) != 0;
                boolean z10 = (z8 || (i24 & 16) == 0) ? false : true;
                float fAbs = yu7Var2 != null ? yu7Var2.a : yu7.d.a;
                fAbs = fAbs == -1.0f ? s4hVarA.a() != 0 ? Math.abs((s4hVarA.g + (-1) != 0 || (fontMetricsInt = s4hVarA.l) == null) ? layout.getLineAscent(0) : fontMetricsInt.ascent) / s4hVarA.a() : 0.5f : fAbs;
                float fCeil = (float) Math.ceil(fA);
                float fCeil2 = (float) (fA <= 0.0f ? Math.ceil(fAbs * fCeil) : Math.ceil((1.0f - fAbs) * fCeil));
                if (!(z9 && z10 && i12 != i9) && ((i12 != 1 || fA > 0.0f) && (i12 == i9 || fA >= 0.0f))) {
                    float f2 = 0.0f;
                    if (fA >= 0.0f || i12 != i9) {
                        float f3 = z9 ? 0.0f : fCeil - fCeil2;
                        f2 = z10 ? f2 : fCeil2;
                        zvVar.h = f3;
                        zvVar.f = s4hVarA.a() + f3 + f2;
                    } else {
                        float f4 = z9 ? fCeil - fCeil2 : 0.0f;
                        f2 = (z8 || (i24 & 16) != 0) ? fCeil2 : f2;
                        zvVar.h = f4;
                        zvVar.f = s4hVarA.a() + f4 + f2;
                    }
                } else {
                    zvVar.f = s4hVarA.a();
                    zvVar.h = 0.0f;
                }
            }
            zvVar.a.A.c(t5hVar.b(), (((long) Float.floatToRawIntBits(zvVar.h())) << 32) | (((long) Float.floatToRawIntBits(zvVar.f)) & 4294967295L), f2gVar.b.a());
            if (layout.getText() instanceof Spanned) {
                CharSequence text = layout.getText();
                text.getClass();
                spanned2 = (Spanned) text;
                if (spanned2.nextSpanTransition(-1, spanned2.length(), rie.class) != spanned2.length()) {
                    CharSequence text2 = layout.getText();
                    text2.getClass();
                    rieVarArr = (rie[]) ((Spanned) text2).getSpans(0, layout.getText().length(), rie.class);
                } else {
                    rieVarArr = null;
                }
            } else {
                rieVarArr = null;
            }
            if (rieVarArr != null) {
                for (rie rieVar : rieVarArr) {
                    rieVar.u.setValue(new ysf((((long) Float.floatToRawIntBits(zvVar.h())) << 32) | (((long) Float.floatToRawIntBits(zvVar.f)) & 4294967295L)));
                }
            }
            charSequence = zvVar.e;
            if (charSequence instanceof Spanned) {
                spanned = (Spanned) charSequence;
                Object[] spans = spanned.getSpans(0, charSequence.length(), pib.class);
                arrayList = new ArrayList(spans.length);
                for (Object obj : spans) {
                    pib pibVar = (pib) obj;
                    int spanStart = spanned.getSpanStart(pibVar);
                    spanEnd = spanned.getSpanEnd(pibVar);
                    iF = zvVar.d.f(spanStart);
                    if (iF >= zvVar.b) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (zvVar.d.f.getEllipsisCount(iF) > 0 || spanEnd <= zvVar.d.f.getEllipsisStart(iF) + zvVar.d.f.getLineStart(iF)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (spanEnd > zvVar.d.e(iF)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z3 || z4 || z2) {
                        b1dVar = null;
                    } else {
                        boolean z11 = zvVar.d.f.getParagraphDirection(iF) == 1;
                        boolean zIsRtlCharAt = zvVar.d.f.isRtlCharAt(spanStart);
                        if (z11) {
                            if (zIsRtlCharAt) {
                                z5 = false;
                                if (zIsRtlCharAt) {
                                    fH = zvVar.d.i(spanStart, false);
                                    iC2 = pibVar.c();
                                }
                                fI = fH - iC2;
                                switch (pibVar.y) {
                                    case 0:
                                        fC = zvVar.c(iF);
                                        iB = pibVar.b();
                                        f = fC - iB;
                                        b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                        break;
                                    case 1:
                                        f = zvVar.f(iF);
                                        b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                        break;
                                    case 2:
                                        fC = zvVar.d(iF);
                                        iB = pibVar.b();
                                        f = fC - iB;
                                        b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                        break;
                                    case 3:
                                        f = ((zvVar.d(iF) + zvVar.f(iF)) - pibVar.b()) / 2.0f;
                                        b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                        break;
                                    case 4:
                                        fB = pibVar.a().ascent;
                                        fC2 = zvVar.c(iF);
                                        f = fC2 + fB;
                                        b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                        break;
                                    case 5:
                                        fC = zvVar.c(iF) + pibVar.a().descent;
                                        iB = pibVar.b();
                                        f = fC - iB;
                                        b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                        break;
                                    case 6:
                                        Paint.FontMetricsInt fontMetricsIntA = pibVar.a();
                                        fB = ((fontMetricsIntA.ascent + fontMetricsIntA.descent) - pibVar.b()) / i9;
                                        fC2 = zvVar.c(iF);
                                        f = fC2 + fB;
                                        b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                        break;
                                    default:
                                        ds.r("unexpected verticalAlignment");
                                        throw null;
                                }
                            } else {
                                fI = zvVar.d.h(spanStart, false);
                                iC = pibVar.c();
                            }
                            fH = iC + fI;
                            switch (pibVar.y) {
                                case 0:
                                    fC = zvVar.c(iF);
                                    iB = pibVar.b();
                                    f = fC - iB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 1:
                                    f = zvVar.f(iF);
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 2:
                                    fC = zvVar.d(iF);
                                    iB = pibVar.b();
                                    f = fC - iB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 3:
                                    f = ((zvVar.d(iF) + zvVar.f(iF)) - pibVar.b()) / 2.0f;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 4:
                                    fB = pibVar.a().ascent;
                                    fC2 = zvVar.c(iF);
                                    f = fC2 + fB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 5:
                                    fC = zvVar.c(iF) + pibVar.a().descent;
                                    iB = pibVar.b();
                                    f = fC - iB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 6:
                                    Paint.FontMetricsInt fontMetricsIntA2 = pibVar.a();
                                    fB = ((fontMetricsIntA2.ascent + fontMetricsIntA2.descent) - pibVar.b()) / i9;
                                    fC2 = zvVar.c(iF);
                                    f = fC2 + fB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                default:
                                    ds.r("unexpected verticalAlignment");
                                    throw null;
                            }
                        } else {
                            z5 = false;
                        }
                        s4h s4hVar = zvVar.d;
                        if (zIsRtlCharAt) {
                            fH = s4hVar.h(spanStart, z5);
                            iC2 = pibVar.c();
                            fI = fH - iC2;
                            switch (pibVar.y) {
                                case 0:
                                    fC = zvVar.c(iF);
                                    iB = pibVar.b();
                                    f = fC - iB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 1:
                                    f = zvVar.f(iF);
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 2:
                                    fC = zvVar.d(iF);
                                    iB = pibVar.b();
                                    f = fC - iB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 3:
                                    f = ((zvVar.d(iF) + zvVar.f(iF)) - pibVar.b()) / 2.0f;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 4:
                                    fB = pibVar.a().ascent;
                                    fC2 = zvVar.c(iF);
                                    f = fC2 + fB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 5:
                                    fC = zvVar.c(iF) + pibVar.a().descent;
                                    iB = pibVar.b();
                                    f = fC - iB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 6:
                                    Paint.FontMetricsInt fontMetricsIntA3 = pibVar.a();
                                    fB = ((fontMetricsIntA3.ascent + fontMetricsIntA3.descent) - pibVar.b()) / i9;
                                    fC2 = zvVar.c(iF);
                                    f = fC2 + fB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                default:
                                    ds.r("unexpected verticalAlignment");
                                    throw null;
                            }
                        } else {
                            fI = s4hVar.i(spanStart, z5);
                            iC = pibVar.c();
                            fH = iC + fI;
                            switch (pibVar.y) {
                                case 0:
                                    fC = zvVar.c(iF);
                                    iB = pibVar.b();
                                    f = fC - iB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 1:
                                    f = zvVar.f(iF);
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 2:
                                    fC = zvVar.d(iF);
                                    iB = pibVar.b();
                                    f = fC - iB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 3:
                                    f = ((zvVar.d(iF) + zvVar.f(iF)) - pibVar.b()) / 2.0f;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 4:
                                    fB = pibVar.a().ascent;
                                    fC2 = zvVar.c(iF);
                                    f = fC2 + fB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 5:
                                    fC = zvVar.c(iF) + pibVar.a().descent;
                                    iB = pibVar.b();
                                    f = fC - iB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                case 6:
                                    Paint.FontMetricsInt fontMetricsIntA4 = pibVar.a();
                                    fB = ((fontMetricsIntA4.ascent + fontMetricsIntA4.descent) - pibVar.b()) / i9;
                                    fC2 = zvVar.c(iF);
                                    f = fC2 + fB;
                                    b1dVar = new b1d(fI, f, fH, pibVar.b() + f);
                                    break;
                                default:
                                    ds.r("unexpected verticalAlignment");
                                    throw null;
                            }
                        }
                    }
                    arrayList.add(b1dVar);
                }
                list = arrayList;
            } else {
                list = mp4.q;
            }
            zvVar.i = list;
        }
        i9 = i6;
        zvVar.d = s4hVarA;
        layout = s4hVarA.f;
        boolean z12 = s4hVarA.d;
        if (zvVar.g) {
            zvVar.f = s4hVarA.a();
        } else {
            zvVar.f = s4hVarA.a();
        }
        zvVar.a.A.c(t5hVar.b(), (((long) Float.floatToRawIntBits(zvVar.h())) << 32) | (((long) Float.floatToRawIntBits(zvVar.f)) & 4294967295L), f2gVar.b.a());
        if (layout.getText() instanceof Spanned) {
            CharSequence text3 = layout.getText();
            text3.getClass();
            spanned2 = (Spanned) text3;
            if (spanned2.nextSpanTransition(-1, spanned2.length(), rie.class) != spanned2.length()) {
                CharSequence text4 = layout.getText();
                text4.getClass();
                rieVarArr = (rie[]) ((Spanned) text4).getSpans(0, layout.getText().length(), rie.class);
            } else {
                rieVarArr = null;
            }
        } else {
            rieVarArr = null;
        }
        if (rieVarArr != null) {
            while (i11 < r2) {
                rieVar.u.setValue(new ysf((((long) Float.floatToRawIntBits(zvVar.h())) << 32) | (((long) Float.floatToRawIntBits(zvVar.f)) & 4294967295L)));
            }
        }
        charSequence = zvVar.e;
        if (charSequence instanceof Spanned) {
            list = mp4.q;
        } else {
            spanned = (Spanned) charSequence;
            Object[] spans2 = spanned.getSpans(0, charSequence.length(), pib.class);
            arrayList = new ArrayList(spans2.length);
            while (i10 < r4) {
                pib pibVar2 = (pib) obj;
                int spanStart2 = spanned.getSpanStart(pibVar2);
                spanEnd = spanned.getSpanEnd(pibVar2);
                iF = zvVar.d.f(spanStart2);
                if (iF >= zvVar.b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (zvVar.d.f.getEllipsisCount(iF) > 0) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (spanEnd > zvVar.d.e(iF)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3) {
                    b1dVar = null;
                } else {
                    b1dVar = null;
                }
                arrayList.add(b1dVar);
            }
            list = arrayList;
        }
        zvVar.i = list;
    }

    public final s4h a(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        pjb pjbVar;
        float fH = h();
        dw dwVar = this.a;
        py pyVar = dwVar.A;
        int i8 = dwVar.F;
        lh7 lh7Var = dwVar.C;
        t5h t5hVar = dwVar.t;
        aw awVar = bw.a;
        kkb kkbVar = t5hVar.c;
        return new s4h(charSequence, fH, pyVar, i, truncateAt, i8, (kkbVar == null || (pjbVar = kkbVar.b) == null) ? false : pjbVar.a, i3, i5, i6, i7, i4, i2, lh7Var);
    }

    public final b1d b(int i) {
        CharSequence charSequence = this.e;
        if (i < 0 || i > charSequence.length()) {
            k17.a("offset(" + i + ") is out of bounds [0," + charSequence.length() + "]");
        }
        s4h s4hVar = this.d;
        float fH = s4hVar.h(i, false);
        int iF = s4hVar.f(i);
        return new b1d(fH, f(iF), fH, d(iF));
    }

    public final float c(int i) {
        s4h s4hVar = this.d;
        Paint.FontMetricsInt fontMetricsInt = s4hVar.l;
        return s4hVar.h + ((i != s4hVar.g + (-1) || fontMetricsInt == null) ? s4hVar.f.getLineBaseline(i) : s4hVar.g(i) - fontMetricsInt.ascent) + this.h;
    }

    public final float d(int i) {
        return this.g ? this.f : this.d.d(i);
    }

    public final float e(int i) {
        if (this.g) {
            return this.f;
        }
        s4h s4hVar = this.d;
        return s4hVar.d(i) - s4hVar.g(i);
    }

    public final float f(int i) {
        if (this.g) {
            return 0.0f;
        }
        return this.d.g(i);
    }

    public final long g(b1d b1dVar, int i, vm4 vm4Var) {
        int[] iArrH0;
        RectF rectFE0 = n7b.e0(b1dVar);
        int i2 = (s6e.B(i, 0) || !s6e.B(i, 1)) ? 0 : 1;
        f6 f6Var = new f6(vm4Var, (byte) 4);
        int i3 = Build.VERSION.SDK_INT;
        s4h s4hVar = this.d;
        if (i3 >= 34) {
            s4hVar.getClass();
            iArrH0 = o4.f(s4hVar, rectFE0, i2, f6Var);
        } else {
            iArrH0 = c6e.h0(s4hVar, s4hVar.f, s4hVar.c(), rectFE0, i2, f6Var);
        }
        return iArrH0 == null ? h5h.b : ual.c(iArrH0[0], iArrH0[1]);
    }

    public final float h() {
        return g63.h(this.c);
    }

    public final void i(float f, my1 my1Var) {
        my1 my1Var2;
        s4h s4hVar = this.d;
        if (!s4hVar.d && f == 0.0f) {
            s4hVar.k(gs.c(my1Var));
            return;
        }
        my1Var.j();
        if (s4hVar.d) {
            my1Var2 = my1Var;
            my1Var2.o(0.0f, 0.0f, h(), this.f, 1);
        } else {
            my1Var2 = my1Var;
        }
        if (f != 0.0f) {
            my1Var2.p(0.0f, f);
        }
        Canvas canvas = gs.a;
        s4hVar.k(((fs) my1Var2).a);
        my1Var2.q();
    }

    public final void j(my1 my1Var, long j, wie wieVar, j0h j0hVar, qh4 qh4Var) {
        py pyVar = this.a.A;
        byte b = pyVar.c;
        pyVar.d(j);
        pyVar.f(wieVar);
        pyVar.g(j0hVar);
        pyVar.e(qh4Var);
        pyVar.b(3);
        i(this.h, my1Var);
        pyVar.b(b);
    }

    public final void k(my1 my1Var, xo1 xo1Var, float f, wie wieVar, j0h j0hVar, qh4 qh4Var) {
        py pyVar = this.a.A;
        byte b = pyVar.c;
        pyVar.c(xo1Var, (((long) Float.floatToRawIntBits(h())) << 32) | (((long) Float.floatToRawIntBits(this.f)) & 4294967295L), f);
        pyVar.f(wieVar);
        pyVar.g(j0hVar);
        pyVar.e(qh4Var);
        pyVar.b(3);
        i(this.h, my1Var);
        pyVar.b(b);
    }
}
