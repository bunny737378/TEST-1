package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ao5 {
    public static final float[] a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile j2g b = new j2g(0);
    public static final Object[] c;

    static {
        Object[] objArr = new Object[0];
        c = objArr;
        synchronized (objArr) {
            b.c(115, new bo5(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            b.c(130, new bo5(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            b.c(150, new bo5(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            b.c(180, new bo5(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            b.c(200, new bo5(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((b.b(0) / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        l17.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static zn5 a(float f) {
        float fB;
        zn5 bo5Var;
        float[] fArr = a;
        if (f < 1.03f) {
            return null;
        }
        j2g j2gVar = b;
        int i = (int) (f * 100.0f);
        j2gVar.getClass();
        zn5 zn5Var = (zn5) k2g.x(j2gVar, i);
        if (zn5Var != null) {
            return zn5Var;
        }
        j2g j2gVar2 = b;
        int iC = qt.c(j2gVar2.u, i, j2gVar2.q);
        j2g j2gVar3 = b;
        if (iC >= 0) {
            return (zn5) j2gVar3.d(iC);
        }
        int i2 = -(iC + 1);
        int i3 = i2 - 1;
        if (i2 >= j2gVar3.u) {
            bo5 bo5Var2 = new bo5(new float[]{1.0f}, new float[]{f});
            b(f, bo5Var2);
            return bo5Var2;
        }
        if (i3 < 0) {
            bo5Var = new bo5(fArr, fArr);
            fB = 1.0f;
        } else {
            fB = b.b(i3) / 100.0f;
            bo5Var = (zn5) b.d(i3);
        }
        float fO = gk7.o(0.0f, 1.0f, fB, b.b(i2) / 100.0f, f);
        zn5 zn5Var2 = (zn5) b.d(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f2 = fArr[i4];
            fArr2[i4] = gk7.E(bo5Var.b(f2), zn5Var2.b(f2), fO);
        }
        bo5 bo5Var3 = new bo5(fArr, fArr2);
        b(f, bo5Var3);
        return bo5Var3;
    }

    public static void b(float f, bo5 bo5Var) {
        synchronized (c) {
            j2g j2gVarA = b.clone();
            j2gVarA.c((int) (f * 100.0f), bo5Var);
            b = j2gVarA;
        }
    }
}
