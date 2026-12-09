package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ee0 implements de0, ge0 {
    public final float q;
    public final boolean t;
    public final fe0 u;
    public final float v;

    public ee0(float f, boolean z, fe0 fe0Var) {
        this.q = f;
        this.t = z;
        this.u = fe0Var;
        this.v = f;
    }

    @Override // defpackage.de0, defpackage.ge0
    public final float a() {
        return this.v;
    }

    @Override // defpackage.de0
    public final void e(w04 w04Var, int i, int[] iArr, eh7 eh7Var, int[] iArr2) {
        int i2;
        if (iArr.length != 0) {
            int iN0 = w04Var.N0(this.q);
            boolean z = this.t && eh7Var == eh7.t;
            if (z) {
                int length = iArr.length;
                int i3 = 0;
                int iMin = 0;
                int i4 = 0;
                while (i3 < length) {
                    int iMax = Math.max(0, i - iArr[i3]);
                    iArr2[i4] = iMax;
                    iMin = Math.min(iN0, iMax);
                    i = iArr2[i4] - iMin;
                    i3++;
                    i4++;
                }
                i2 = i + iMin;
            } else {
                int length2 = iArr.length;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                while (i5 < length2) {
                    int i9 = iArr[i5];
                    int iMin2 = Math.min(i6, i - i9);
                    iArr2[i8] = iMin2;
                    int iMin3 = Math.min(iN0, (i - iMin2) - i9);
                    int i10 = iArr2[i8] + i9 + iMin3;
                    i5++;
                    i7 = iMin3;
                    i6 = i10;
                    i8++;
                }
                i2 = i - (i6 - i7);
            }
            fe0 fe0Var = this.u;
            if (fe0Var == null || i2 <= 0) {
                return;
            }
            int iD = fe0Var.d(i2, eh7Var);
            if (z) {
                iD -= i2;
            }
            if (iD != 0) {
                int length3 = iArr2.length;
                for (int i11 = 0; i11 < length3; i11++) {
                    iArr2[i11] = iArr2[i11] + iD;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ee0)) {
            return false;
        }
        ee0 ee0Var = (ee0) obj;
        return cf4.c(this.q, ee0Var.q) && this.t == ee0Var.t && e77.i(this.u, ee0Var.u);
    }

    public final int hashCode() {
        int iD = tb2.d(Float.hashCode(this.q) * 31, 31, this.t);
        fe0 fe0Var = this.u;
        return iD + (fe0Var == null ? 0 : fe0Var.hashCode());
    }

    @Override // defpackage.ge0
    public final void l(w04 w04Var, int i, int[] iArr, int[] iArr2) {
        e(w04Var, i, iArr, eh7.q, iArr2);
    }

    public final String toString() {
        return (this.t ? "" : "Absolute") + "Arrangement#spacedAligned(" + cf4.d(this.q) + ", " + this.u + ")";
    }
}
