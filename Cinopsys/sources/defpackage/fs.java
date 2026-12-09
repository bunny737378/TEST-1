package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: loaded from: classes.dex */
public final class fs implements my1 {
    public Canvas a = gs.a;
    public Rect b;
    public Rect c;

    @Override // defpackage.my1
    public final void a(float f, float f2) {
        this.a.scale(f, f2);
    }

    @Override // defpackage.my1
    public final void b(float f) {
        this.a.rotate(f);
    }

    @Override // defpackage.my1
    public final void c(float f, long j, xv xvVar) {
        this.a.drawCircle(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, xvVar.a);
    }

    @Override // defpackage.my1
    public final void d(ew ewVar, int i) {
        Canvas canvas = this.a;
        if (!(ewVar instanceof ew)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(ewVar.a, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.my1
    public final void e(float f, float f2, float f3, float f4, float f5, float f6, boolean z, xv xvVar) {
        this.a.drawArc(f, f2, f3, f4, f5, f6, z, xvVar.a);
    }

    @Override // defpackage.my1
    public final void f(ew ewVar, xv xvVar) {
        Canvas canvas = this.a;
        if (!(ewVar instanceof ew)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(ewVar.a, d26.z(xvVar));
    }

    @Override // defpackage.my1
    public final void g(rt6 rt6Var, long j, xv xvVar) {
        this.a.drawBitmap(p37.b(rt6Var), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), xvVar.a);
    }

    @Override // defpackage.my1
    public final void h(float f, float f2, float f3, float f4, xv xvVar) {
        this.a.drawOval(f, f2, f3, f4, xvVar.a);
    }

    @Override // defpackage.my1
    public final void i(float f, float f2, float f3, float f4, float f5, float f6, xv xvVar) {
        this.a.drawRoundRect(f, f2, f3, f4, f5, f6, xvVar.a);
    }

    @Override // defpackage.my1
    public final void j() {
        this.a.save();
    }

    @Override // defpackage.my1
    public final void k(long j, long j2, xv xvVar) {
        this.a.drawLine(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), xvVar.a);
    }

    @Override // defpackage.my1
    public final void l() {
        sy1.I(this.a, false);
    }

    @Override // defpackage.my1
    public final void m(float f, float f2, float f3, float f4, xv xvVar) {
        this.a.drawRect(f, f2, f3, f4, d26.z(xvVar));
    }

    @Override // defpackage.my1
    public final void n(float[] fArr) {
        if (ual.N(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        jn4.d0(matrix, fArr);
        this.a.concat(matrix);
    }

    @Override // defpackage.my1
    public final void o(float f, float f2, float f3, float f4, int i) {
        this.a.clipRect(f, f2, f3, f4, i == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // defpackage.my1
    public final void p(float f, float f2) {
        this.a.translate(f, f2);
    }

    @Override // defpackage.my1
    public final void q() {
        this.a.restore();
    }

    @Override // defpackage.my1
    public final void s(rt6 rt6Var, long j, long j2, long j3, xv xvVar) {
        if (this.b == null) {
            this.b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.a;
        Bitmap bitmapB = p37.b(rt6Var);
        Rect rect = this.b;
        rect.getClass();
        int i = (int) (j >> 32);
        rect.left = i;
        int i2 = (int) (j & 4294967295L);
        rect.top = i2;
        rect.right = i + ((int) (j2 >> 32));
        rect.bottom = i2 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        rect2.getClass();
        rect2.left = 0;
        rect2.top = 0;
        rect2.right = (int) (j3 >> 32);
        rect2.bottom = (int) (j3 & 4294967295L);
        canvas.drawBitmap(bitmapB, rect, rect2, xvVar.a);
    }

    @Override // defpackage.my1
    public final void t(b1d b1dVar, xv xvVar) {
        this.a.saveLayer(b1dVar.a, b1dVar.b, b1dVar.c, b1dVar.d, xvVar.a, 31);
    }

    @Override // defpackage.my1
    public final void u() {
        sy1.I(this.a, true);
    }
}
