package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: loaded from: classes2.dex */
public final class hi3 implements LeadingMarginSpan {
    public final int A;
    public final fje q;
    public final float t;
    public final float u;
    public final xo1 v;
    public final float w;
    public final qh4 x;
    public final w04 y;
    public final int z;

    public hi3(fje fjeVar, float f, float f2, float f3, xo1 xo1Var, float f4, qh4 qh4Var, w04 w04Var, float f5) {
        this.q = fjeVar;
        this.t = f;
        this.u = f2;
        this.v = xo1Var;
        this.w = f4;
        this.x = qh4Var;
        this.y = w04Var;
        int iR = ul8.R(f + f3);
        this.z = iR;
        this.A = ul8.R(f5) - iR;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(final Canvas canvas, final Paint paint, int i, final int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        Paint.Cap cap;
        Paint.Join join;
        if (canvas != null) {
            final float f = (i3 + i5) / 2.0f;
            int i8 = i - this.z;
            if (i8 < 0) {
                i8 = 0;
            }
            final int i9 = i8;
            charSequence.getClass();
            if (((Spanned) charSequence).getSpanStart(this) != i6 || paint == null) {
                return;
            }
            Paint.Style style = paint.getStyle();
            zb5 zb5Var = zb5.a;
            qh4 qh4Var = this.x;
            Integer numValueOf = null;
            if (e77.i(qh4Var, zb5Var)) {
                paint.setStyle(Paint.Style.FILL);
            } else {
                if (!(qh4Var instanceof gdg)) {
                    qp3.c();
                    return;
                }
                paint.setStyle(Paint.Style.STROKE);
                gdg gdgVar = (gdg) qh4Var;
                paint.setStrokeWidth(gdgVar.a);
                paint.setStrokeMiter(gdgVar.b);
                int i10 = gdgVar.c;
                if (i10 == 0) {
                    cap = Paint.Cap.BUTT;
                } else if (i10 == 1) {
                    cap = Paint.Cap.ROUND;
                } else {
                    cap = i10 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
                }
                paint.setStrokeCap(cap);
                int i11 = gdgVar.d;
                if (i11 == 0) {
                    join = Paint.Join.MITER;
                } else if (i11 == 1) {
                    join = Paint.Join.ROUND;
                } else {
                    join = i11 == 2 ? Paint.Join.BEVEL : Paint.Join.MITER;
                }
                paint.setStrokeJoin(join);
                fw fwVar = gdgVar.e;
                paint.setPathEffect(fwVar != null ? fwVar.a : null);
            }
            final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.t)) << 32) | (((long) Float.floatToRawIntBits(this.u)) & 4294967295L);
            et5 et5Var = new et5() { // from class: gi3
                @Override // defpackage.et5
                public final Object b() {
                    hi3 hi3Var = this.q;
                    fje fjeVar = hi3Var.q;
                    int i12 = i2;
                    uua uuaVarA = fjeVar.a(jFloatToRawIntBits, i12 > 0 ? eh7.q : eh7.t, hi3Var.y);
                    float f2 = i9;
                    boolean z2 = uuaVarA instanceof rua;
                    Canvas canvas2 = canvas;
                    Paint paint2 = paint;
                    float f3 = f;
                    if (z2) {
                        canvas2.save();
                        ew ewVar = ((rua) uuaVarA).a;
                        b1d b1dVarH = ewVar.h();
                        canvas2.translate(f2, f3 - ((b1dVarH.d - b1dVarH.b) / 2.0f));
                        if (ewVar == null) {
                            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                        }
                        canvas2.drawPath(ewVar.a, paint2);
                        canvas2.restore();
                    } else if (uuaVarA instanceof tua) {
                        ghd ghdVar = ((tua) uuaVarA).a;
                        if (ayc.N(ghdVar)) {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (ghdVar.e >> 32));
                            canvas2.drawRoundRect(f2, f3 - (ghdVar.a() / 2.0f), (ghdVar.b() * i12) + f2, (ghdVar.a() / 2.0f) + f3, fIntBitsToFloat, fIntBitsToFloat, paint2);
                        } else {
                            ew ewVarA = hw.a();
                            ew.d(ewVarA, ghdVar);
                            canvas2.save();
                            canvas2.translate(f2, f3 - (ghdVar.a() / 2.0f));
                            canvas2.drawPath(ewVarA.a, paint2);
                            canvas2.restore();
                        }
                    } else {
                        if (!(uuaVarA instanceof sua)) {
                            qp3.c();
                            return null;
                        }
                        b1d b1dVar = ((sua) uuaVarA).a;
                        float f4 = (b1dVar.d - b1dVar.b) / 2.0f;
                        canvas2.drawRect(f2, f3 - f4, lra.c(b1dVar.c, b1dVar.a, i12, f2), f4 + f3, paint2);
                    }
                    return woi.a;
                }
            };
            xo1 xo1Var = this.v;
            float f2 = this.w;
            if (xo1Var == null) {
                if (!Float.isNaN(f2)) {
                    numValueOf = Integer.valueOf(paint.getAlpha());
                    paint.setAlpha((int) Math.rint(f2 * 255.0f));
                }
                et5Var.b();
                if (numValueOf != null) {
                    paint.setAlpha(numValueOf.intValue());
                }
            } else if (xo1Var instanceof h1g) {
                int color = paint.getColor();
                if (!Float.isNaN(f2)) {
                    numValueOf = Integer.valueOf(paint.getAlpha());
                    paint.setAlpha((int) Math.rint(f2 * 255.0f));
                }
                paint.setColor(rn3.Y(((h1g) xo1Var).a));
                et5Var.b();
                paint.setColor(color);
                if (numValueOf != null) {
                    paint.setAlpha(numValueOf.intValue());
                }
            } else {
                if (!(xo1Var instanceof pie)) {
                    qp3.c();
                    return;
                }
                Shader shader = paint.getShader();
                if (!Float.isNaN(f2)) {
                    numValueOf = Integer.valueOf(paint.getAlpha());
                    paint.setAlpha((int) Math.rint(f2 * 255.0f));
                }
                paint.setShader(((pie) xo1Var).b(jFloatToRawIntBits));
                et5Var.b();
                paint.setShader(shader);
                if (numValueOf != null) {
                    paint.setAlpha(numValueOf.intValue());
                }
            }
            paint.setStyle(style);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        int i = this.A;
        if (i >= 0) {
            return 0;
        }
        return Math.abs(i);
    }
}
