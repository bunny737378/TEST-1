package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class soe {
    public static final mu5 a = new mu5("NO_VALUE", (byte) 2);

    public static roe a(int i, int i2, hp1 hp1Var) {
        int i3 = (i2 & 1) != 0 ? 0 : 1;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int i4 = i2 & 4;
        hp1 hp1Var2 = hp1.q;
        if (i4 != 0) {
            hp1Var = hp1Var2;
        }
        if (i < 0) {
            ds.g(bjb.C(i, "extraBufferCapacity cannot be negative, but was "));
            return null;
        }
        if (i3 <= 0 && i <= 0 && hp1Var != hp1Var2) {
            vbd.w("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ", hp1Var);
            return null;
        }
        int i5 = i + i3;
        if (i5 < 0) {
            i5 = Integer.MAX_VALUE;
        }
        return new roe(i3, i5, hp1Var);
    }

    public static final rg5 b(ooe ooeVar, yb3 yb3Var, int i, hp1 hp1Var) {
        return ((i == 0 || i == -3) && hp1Var == hp1.q) ? ooeVar : new b42(ooeVar, yb3Var, i, hp1Var);
    }

    public static final void c(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }
}
