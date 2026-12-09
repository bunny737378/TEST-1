package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class t4l {
    public static final t4l f = new t4l(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public t4l(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static t4l b() {
        return new t4l(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iE;
        int iF;
        int iE2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iF2 = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        rzk rzkVar = (rzk) this.c[i2];
                        int iE3 = ij2.E(i4 << 3);
                        int iE4 = rzkVar.e();
                        iF2 = q8k.f(iE4, iE4, iE3, iF2);
                    } else if (i5 == 3) {
                        iE = ij2.E(i4 << 3) << 1;
                        iF = ((t4l) this.c[i2]).a();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(new z1l());
                        }
                        ((Integer) this.c[i2]).getClass();
                        iE2 = ij2.E(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).getClass();
                    iE2 = ij2.E(i4 << 3) + 8;
                }
                iF2 = iE2 + iF2;
            } else {
                long jLongValue = ((Long) this.c[i2]).longValue();
                iE = ij2.E(i4 << 3);
                iF = ij2.F(jLongValue);
            }
            iF2 = iF + iE + iF2;
        }
        this.d = iF2;
        return iF2;
    }

    public final void c(int i, Object obj) {
        if (!this.e) {
            vbd.i();
            return;
        }
        e(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void d(b0l b0lVar) throws kj2 {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    ((ij2) b0lVar.t).C(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    ((ij2) b0lVar.t).u(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    rzk rzkVar = (rzk) obj;
                    ij2 ij2Var = (ij2) b0lVar.t;
                    ij2Var.B((i3 << 3) | 2);
                    ij2Var.B(rzkVar.e());
                    rzkVar.k(ij2Var);
                } else if (i4 == 3) {
                    ((ij2) b0lVar.t).z(i3, 3);
                    ((t4l) obj).d(b0lVar);
                    ((ij2) b0lVar.t).z(i3, 4);
                } else {
                    if (i4 != 5) {
                        w46.n(new z1l());
                        return;
                    }
                    ((ij2) b0lVar.t).s(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void e(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof t4l)) {
            t4l t4lVar = (t4l) obj;
            int i = this.a;
            if (i == t4lVar.a) {
                int[] iArr = this.b;
                int[] iArr2 = t4lVar.b;
                for (int i2 = 0; i2 < i; i2++) {
                    if (iArr[i2] == iArr2[i2]) {
                    }
                }
                Object[] objArr = this.c;
                Object[] objArr2 = t4lVar.c;
                int i3 = this.a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (objArr[i4].equals(objArr2[i4])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
