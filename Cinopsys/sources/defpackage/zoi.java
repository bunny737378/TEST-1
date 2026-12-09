package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zoi {
    public static final zoi f = new zoi(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public zoi(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static zoi c() {
        return new zoi(0, new int[8], new Object[8], true);
    }

    public final void a(int i) {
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

    public final int b() {
        int iD;
        int iF;
        int iD2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iC = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        yt1 yt1Var = (yt1) this.c[i2];
                        int iD3 = mj2.d(i4);
                        int size = yt1Var.size();
                        iC = ee6.c(size, size, iD3, iC);
                    } else if (i5 == 3) {
                        iD = mj2.d(i4) << 1;
                        iF = ((zoi) this.c[i2]).b();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(n87.c());
                        }
                        ((Integer) this.c[i2]).getClass();
                        iD2 = mj2.d(i4) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).getClass();
                    iD2 = mj2.d(i4) + 8;
                }
                iC = iD2 + iC;
            } else {
                long jLongValue = ((Long) this.c[i2]).longValue();
                iD = mj2.d(i4);
                iF = mj2.f(jLongValue);
            }
            iC = iF + iD + iC;
        }
        this.d = iC;
        return iC;
    }

    public final void d(int i, Object obj) {
        if (!this.e) {
            vbd.i();
            return;
        }
        a(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void e(ztk ztkVar) {
        if (this.a != 0) {
            ztkVar.getClass();
            mj2 mj2Var = (mj2) ztkVar.t;
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    mj2Var.w(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    mj2Var.m(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    mj2Var.j(i3, (yt1) obj);
                } else if (i4 == 3) {
                    mj2Var.t(i3, 3);
                    ((zoi) obj).e(ztkVar);
                    mj2Var.t(i3, 4);
                } else {
                    if (i4 != 5) {
                        w46.n(n87.c());
                        return;
                    }
                    mj2Var.k(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zoi)) {
            return false;
        }
        zoi zoiVar = (zoi) obj;
        int i = this.a;
        if (i == zoiVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = zoiVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = zoiVar.c;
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
