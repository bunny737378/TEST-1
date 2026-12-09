package defpackage;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: loaded from: classes2.dex */
public final class rh4 extends CharacterStyle implements UpdateAppearance {
    public final qh4 q;

    public rh4(qh4 qh4Var) {
        this.q = qh4Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            zb5 zb5Var = zb5.a;
            qh4 qh4Var = this.q;
            if (e77.i(qh4Var, zb5Var)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(qh4Var instanceof gdg)) {
                qp3.c();
                return;
            }
            textPaint.setStyle(Paint.Style.STROKE);
            gdg gdgVar = (gdg) qh4Var;
            textPaint.setStrokeWidth(gdgVar.a);
            textPaint.setStrokeMiter(gdgVar.b);
            int i = gdgVar.d;
            if (i == 0) {
                join = Paint.Join.MITER;
            } else if (i == 1) {
                join = Paint.Join.ROUND;
            } else {
                join = i == 2 ? Paint.Join.BEVEL : Paint.Join.MITER;
            }
            textPaint.setStrokeJoin(join);
            int i2 = gdgVar.c;
            if (i2 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i2 == 1) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = i2 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
            }
            textPaint.setStrokeCap(cap);
            fw fwVar = gdgVar.e;
            textPaint.setPathEffect(fwVar != null ? fwVar.a : null);
        }
    }
}
