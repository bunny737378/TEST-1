package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
public final class fb9 {
    public final float a;
    public final float b;
    public final vua c;
    public final boolean d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final ew j;
    public final ew k;
    public final ew l;
    public final float m;
    public final ew n;
    public final ew o;
    public final long p;
    public final float q;
    public final cvg r;
    public final cvg s;
    public final pw7 t;
    public final sji u;
    public final Matrix v;
    public final RectF w;
    public final Path x;
    public final Paint y;
    public final Paint z;

    public fb9(float f, float f2, vua vuaVar, boolean z, int i) {
        vua vuaVar2 = (i & 4) != 0 ? vua.e : vuaVar;
        boolean z2 = (i & 8) != 0 ? false : z;
        vuaVar2.getClass();
        this.a = f;
        this.b = f2;
        this.c = vuaVar2;
        this.d = z2;
        float f3 = f / vuaVar2.b;
        this.e = f3;
        float f4 = f / 2.0f;
        this.f = f4;
        this.g = 0.72654253f / f4;
        this.h = (-0.4877326f) / f4;
        float f5 = (f2 * 12.0f) + f4;
        this.i = f5;
        ew ewVarL = whg.l(vuaVar2, f3);
        this.j = ewVarL;
        float f6 = shg.d * f3;
        ew ewVarL2 = whg.l(vuaVar2, f6);
        this.k = ewVarL2;
        this.l = whg.d(f3);
        this.m = 0.18f * f3;
        ew ewVarA = hw.a();
        float f7 = -f5;
        if (Float.isNaN(f7) || Float.isNaN(f7) || Float.isNaN(f5) || Float.isNaN(f5)) {
            hw.b("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = ewVarA.b;
        if (rectF == null) {
            rectF = new RectF();
            ewVarA.b = rectF;
        }
        rectF.set(f7, f7, f5, f5);
        Path path = ewVarA.a;
        RectF rectF2 = ewVarA.b;
        rectF2.getClass();
        path.addRect(rectF2, Path.Direction.CCW);
        ew.b(ewVarA, ewVarL2);
        ewVarA.n(1);
        this.n = ewVarA;
        ew ewVarA2 = hw.a();
        ew.b(ewVarA2, ewVarL);
        ew.b(ewVarA2, ewVarL2);
        ewVarA2.n(1);
        this.o = ewVarA2;
        this.p = z2 ? -63857230159544320L : -55404322204155904L;
        this.q = f6 / 0.62f;
        this.r = new cvg(new ok5((Object) this, (byte) 12));
        this.s = new cvg(new d79((byte) 18));
        pw7 pw7VarW = bn1.w();
        float[] fArr = shg.c;
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = i2 << 1;
            float f8 = fArr[i3];
            float f9 = fArr[i3 + 2];
            float f10 = fArr[i3 + 3] - fArr[i3 + 1];
            if (Math.abs(f10) >= 0.05f) {
                pw7VarW.add(new lfd(whg.l(this.c, ((f8 + f9) * this.e) / 2.0f), Math.max(this.b * 0.8f, (f8 - f9) * this.f), Math.min(1.0f, Math.abs(f10) * 1.3f), f10 < 0.0f));
            }
        }
        pw7VarW.add(new lfd(whg.l(this.c, (fArr[16] - 0.004f) * this.e), this.b, Math.min(1.0f, (fArr[17] * 1.4f) + 0.3f), true));
        this.t = bn1.n(pw7VarW);
        this.u = new sji(this.c);
        this.v = new Matrix();
        this.w = new RectF();
        this.x = new Path();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(this.b * 0.8f);
        this.y = paint;
        this.z = new Paint(1);
    }

    public final void a(ph4 ph4Var, float f, float f2, boolean z) {
        float[] fArr = z ? shg.k : whg.a;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        int iY = rn3.Y(wl2.c(f3, -72057594037927936L));
        float f6 = this.b;
        float f7 = (-f) * f5 * f6;
        float f8 = (-f2) * f5 * f6;
        Paint paint = this.z;
        paint.setShadowLayer(f4 * 0.875f * f6, f7, f8, iY);
        Canvas canvasC = gs.c(ph4Var.E0().H());
        ew ewVar = this.n;
        if (ewVar == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvasC.drawPath(ewVar.a, paint);
    }

    public final void b() {
        sji sjiVar = this.u;
        float f = sjiVar.e;
        float[] fArr = sjiVar.w;
        float f2 = f + (sjiVar.i ? sjiVar.k : sjiVar.j);
        float f3 = sjiVar.f;
        float f4 = sjiVar.o / sjiVar.d;
        float f5 = (f2 * f4) + sjiVar.n;
        float[] fArr2 = sjiVar.v;
        boolean z = false;
        fArr2[0] = f5;
        fArr2[1] = 0.0f;
        fArr2[2] = f2 - (f5 * 0.0f);
        fArr2[3] = f3 * f4;
        int i = 4;
        fArr2[4] = 1.0f;
        float f6 = (f3 - 0.0f) - ((f3 * 0.0f) * f4);
        char c = 5;
        fArr2[5] = f6;
        fArr2[6] = f4;
        fArr2[7] = 0.0f;
        fArr2[8] = 1.0f - (0.0f * f4);
        this.v.setValues(fArr2);
        float f7 = sjiVar.e + (sjiVar.i ? sjiVar.k : sjiVar.j);
        float[] fArr3 = sjiVar.x;
        int i2 = 0;
        while (i2 < i) {
            float f8 = this.i;
            float f9 = (i2 == 1 || i2 == 2) ? f8 : -f8;
            int i3 = i;
            float f10 = sjiVar.d;
            char c2 = c;
            float f11 = f10 / ((sjiVar.o * f9) + f10);
            int i4 = i2 << 1;
            boolean z2 = z;
            fArr3[i4] = b3.b(f9, sjiVar.n, f11, f7);
            int i5 = i4 + 1;
            if (i2 < 2) {
                f8 = -f8;
            }
            fArr3[i5] = (f8 * f11) + sjiVar.f;
            i2++;
            i = i3;
            c = c2;
            z = z2;
        }
        int i6 = i;
        char c3 = c;
        boolean z3 = z;
        fArr[z3 ? 1 : 0] = Math.min(Math.min(fArr3[z3 ? 1 : 0], fArr3[2]), Math.min(fArr3[i6], fArr3[6]));
        fArr[1] = Math.min(Math.min(fArr3[1], fArr3[3]), Math.min(fArr3[c3], fArr3[7]));
        fArr[2] = Math.max(Math.max(fArr3[z3 ? 1 : 0], fArr3[2]), Math.max(fArr3[i6], fArr3[6]));
        fArr[3] = Math.max(Math.max(fArr3[1], fArr3[3]), Math.max(fArr3[c3], fArr3[7]));
        this.w.set(fArr[z3 ? 1 : 0], fArr[1], fArr[2], fArr[3]);
    }
}
