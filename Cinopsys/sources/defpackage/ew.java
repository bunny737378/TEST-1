package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class ew {
    public final Path a;
    public RectF b;
    public float[] c;
    public Matrix d;

    public ew(Path path) {
        this.a = path;
    }

    public static void a(ew ewVar, b1d b1dVar) {
        RectF rectF = ewVar.b;
        if (rectF == null) {
            rectF = new RectF();
            ewVar.b = rectF;
        }
        rectF.set(b1dVar.a, b1dVar.b, b1dVar.c, b1dVar.d);
        Path path = ewVar.a;
        RectF rectF2 = ewVar.b;
        rectF2.getClass();
        path.addOval(rectF2, Path.Direction.CCW);
    }

    public static void b(ew ewVar, ew ewVar2) {
        Path path = ewVar.a;
        if (ewVar2 == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path.addPath(ewVar2.a, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
    }

    public static void c(ew ewVar, b1d b1dVar) {
        float f = b1dVar.a;
        float f2 = b1dVar.d;
        float f3 = b1dVar.c;
        float f4 = b1dVar.b;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f3) || Float.isNaN(f2)) {
            hw.b("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = ewVar.b;
        if (rectF == null) {
            rectF = new RectF();
            ewVar.b = rectF;
        }
        rectF.set(f, f4, f3, f2);
        Path path = ewVar.a;
        RectF rectF2 = ewVar.b;
        rectF2.getClass();
        path.addRect(rectF2, Path.Direction.CCW);
    }

    public static void d(ew ewVar, ghd ghdVar) {
        RectF rectF = ewVar.b;
        if (rectF == null) {
            rectF = new RectF();
            ewVar.b = rectF;
        }
        float f = ghdVar.a;
        long j = ghdVar.h;
        long j2 = ghdVar.g;
        long j3 = ghdVar.f;
        long j4 = ghdVar.e;
        rectF.set(f, ghdVar.b, ghdVar.c, ghdVar.d);
        float[] fArr = ewVar.c;
        if (fArr == null) {
            fArr = new float[8];
            ewVar.c = fArr;
        }
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = ewVar.a;
        RectF rectF2 = ewVar.b;
        rectF2.getClass();
        float[] fArr2 = ewVar.c;
        fArr2.getClass();
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    public final void e(b1d b1dVar, float f, float f2) {
        float f3 = b1dVar.a;
        float f4 = b1dVar.b;
        float f5 = b1dVar.c;
        float f6 = b1dVar.d;
        RectF rectF = this.b;
        if (rectF == null) {
            rectF = new RectF();
            this.b = rectF;
        }
        rectF.set(f3, f4, f5, f6);
        RectF rectF2 = this.b;
        rectF2.getClass();
        this.a.arcTo(rectF2, f, f2, false);
    }

    public final void f() {
        this.a.close();
    }

    public final void g(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.cubicTo(f, f2, f3, f4, f5, f6);
    }

    public final b1d h() {
        RectF rectF = this.b;
        if (rectF == null) {
            rectF = new RectF();
            this.b = rectF;
        }
        this.a.computeBounds(rectF, true);
        return new b1d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void i(float f, float f2) {
        this.a.lineTo(f, f2);
    }

    public final void j(float f, float f2) {
        this.a.moveTo(f, f2);
    }

    public final boolean k(ew ewVar, ew ewVar2, int i) {
        Path.Op op;
        if (gk7.q(i, 0)) {
            op = Path.Op.DIFFERENCE;
        } else if (gk7.q(i, 1)) {
            op = Path.Op.INTERSECT;
        } else if (gk7.q(i, 4)) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = gk7.q(i, 2) ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(ewVar instanceof ew)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ewVar.a;
        if (ewVar2 instanceof ew) {
            return this.a.op(path, ewVar2.a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void l() {
        this.a.reset();
    }

    public final void m() {
        this.a.rewind();
    }

    public final void n(int i) {
        this.a.setFillType(i == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    public final void o(long j) {
        Matrix matrix = this.d;
        if (matrix == null) {
            this.d = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.d;
        matrix2.getClass();
        matrix2.setTranslate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        Matrix matrix3 = this.d;
        matrix3.getClass();
        this.a.transform(matrix3);
    }
}
