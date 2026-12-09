package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class pki extends ReplacementSpan {
    public final oki t;
    public TextPaint w;
    public final Paint.FontMetricsInt q = new Paint.FontMetricsInt();
    public short u = -1;
    public float v = 1.0f;

    public pki(oki okiVar) {
        bn1.p("rasterizer cannot be null", okiVar);
        this.t = okiVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x0047  */
    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.w;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.w = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            characterStyle.updateDrawState(textPaint);
                        }
                    }
                } else if (paint instanceof TextPaint) {
                    textPaint = (TextPaint) paint;
                }
            } else if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f, i3, f + this.u, i5, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        io4.a().getClass();
        float f2 = i4;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        oki okiVar = this.t;
        sl9 sl9Var = okiVar.b;
        Typeface typeface = sl9Var.c;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText(sl9Var.b, okiVar.a << 1, 2, f, f2, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.q;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        oki okiVar = this.t;
        ml9 ml9VarA = okiVar.a();
        int iA = ml9VarA.a(14);
        this.v = fAbs / (iA != 0 ? ((ByteBuffer) ml9VarA.v).getShort(iA + ml9VarA.q) : (short) 0);
        ml9 ml9VarA2 = okiVar.a();
        int iA2 = ml9VarA2.a(14);
        if (iA2 != 0) {
            ((ByteBuffer) ml9VarA2.v).getShort(iA2 + ml9VarA2.q);
        }
        ml9 ml9VarA3 = okiVar.a();
        int iA3 = ml9VarA3.a(12);
        short s = (short) ((iA3 != 0 ? ((ByteBuffer) ml9VarA3.v).getShort(iA3 + ml9VarA3.q) : (short) 0) * this.v);
        this.u = s;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }
}
