package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class api {
    public static final api f = new api(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public api(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public final int a() {
        int iB;
        int iD;
        int iB2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        rt1 rt1Var = (rt1) this.c[i2];
                        int iB3 = ij2.b(i4);
                        int size = rt1Var.size();
                        iA = cg5.A(size, size, iB3, iA);
                    } else if (i5 == 3) {
                        iB = ij2.b(i4) << 1;
                        iD = ((api) this.c[i2]).a();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(o87.a());
                        }
                        ((Integer) this.c[i2]).getClass();
                        iB2 = ij2.b(i4) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).getClass();
                    iB2 = ij2.b(i4) + 8;
                }
                iA = iB2 + iA;
            } else {
                long jLongValue = ((Long) this.c[i2]).longValue();
                iB = ij2.b(i4);
                iD = ij2.d(jLongValue);
            }
            iA = iD + iB + iA;
        }
        this.d = iA;
        return iA;
    }

    public final void b(ehd ehdVar) throws kj2 {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    long jLongValue = ((Long) obj).longValue();
                    ij2 ij2Var = (ij2) ehdVar.q;
                    ij2Var.m(i3, 0);
                    ij2Var.p(jLongValue);
                } else if (i4 == 1) {
                    long jLongValue2 = ((Long) obj).longValue();
                    ij2 ij2Var2 = (ij2) ehdVar.q;
                    ij2Var2.m(i3, 1);
                    ij2Var2.i(jLongValue2);
                } else if (i4 == 2) {
                    rt1 rt1Var = (rt1) obj;
                    ij2 ij2Var3 = (ij2) ehdVar.q;
                    ij2Var3.m(i3, 2);
                    ij2Var3.o(rt1Var.size());
                    rt1Var.m(ij2Var3);
                } else if (i4 == 3) {
                    ((ij2) ehdVar.q).m(i3, 3);
                    ((api) obj).b(ehdVar);
                    ((ij2) ehdVar.q).m(i3, 4);
                } else {
                    if (i4 != 5) {
                        w46.n(o87.a());
                        return;
                    }
                    ((ij2) ehdVar.q).g(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof api)) {
            return false;
        }
        api apiVar = (api) obj;
        int i = this.a;
        if (i == apiVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = apiVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = apiVar.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (527 + i) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
