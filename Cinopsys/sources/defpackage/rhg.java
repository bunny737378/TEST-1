package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rhg {
    public final fm3 a;

    public rhg() {
        float[] fArr = shg.a;
        this.a = new fm3(new qhg(1.0f, 0.0f, 0.0f));
    }

    public final int a(float f, float f2, float f3, int i) {
        fm3 fm3Var = this.a;
        double[] dArr = fm3Var.d;
        fm3Var.b = f;
        fm3Var.c = f2;
        double d = f3;
        float[] fArr = (float[]) ((List) hm3.c.getValue()).get(i);
        if (fArr.length != 0) {
            int length = fArr.length / 2;
            double d2 = 0.0d;
            double d3 = 0.0d;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 << 1;
                d2 += (double) fArr[i3];
                d3 += (double) fArr[i3 + 1];
            }
            fm3Var.d(i, d2 / ((double) (fArr.length / 2)), d3 / ((double) (fArr.length / 2)), d, dArr, false);
        }
        float[] fArr2 = shg.a;
        return shg.e(dArr, 1.8f);
    }
}
