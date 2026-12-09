package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class ni1 {
    public final /* synthetic */ byte a;
    public int[] b;
    public int c;

    public ni1(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new int[30];
                break;
        }
    }

    public static long b(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            i4 = i3;
            i3 = i4;
        }
        if (i < i2) {
            return ual.c(i, i);
        }
        if (i == i2) {
            return i4 == 0 ? ual.c(i2, i3 + i2) : ual.c(i2, i2);
        }
        if (i < i2 + i4) {
            return i3 == 0 ? ual.c(i2, i2) : ual.c(i2, i3 + i2);
        }
        int i5 = (i - i4) + i3;
        return ual.c(i5, i5);
    }

    public final long a(int i, boolean z) {
        int iMax;
        int[] iArr = this.b;
        int i2 = this.c;
        if (i2 < 0) {
            iMax = i;
        } else if (z) {
            iMax = i;
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i3 * 3;
                int i5 = iArr[i4];
                int i6 = iArr[i4 + 1];
                int i7 = iArr[i4 + 2];
                long jB = b(z, i, i5, i6, i7);
                long jB2 = b(z, iMax, i5, i6, i7);
                int i8 = h5h.c;
                i = Math.min((int) (jB >> 32), (int) (jB2 >> 32));
                iMax = Math.max((int) (jB & 4294967295L), (int) (jB2 & 4294967295L));
            }
        } else {
            iMax = i;
            for (int i9 = i2 - 1; -1 < i9; i9--) {
                int i10 = i9 * 3;
                int i11 = iArr[i10];
                int i12 = iArr[i10 + 1];
                int i13 = iArr[i10 + 2];
                long jB3 = b(z, i, i11, i12, i13);
                long jB4 = b(z, iMax, i11, i12, i13);
                int i14 = h5h.c;
                i = Math.min((int) (jB3 >> 32), (int) (jB4 >> 32));
                iMax = Math.max((int) (jB3 & 4294967295L), (int) (jB4 & 4294967295L));
            }
        }
        return ual.c(i, iMax);
    }

    public final void c(int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            boolean z = true;
            if (((i >>> ((i2 - i3) - 1)) & 1) != 1) {
                z = false;
            }
            d(z);
        }
    }

    public final void d(boolean z) {
        int i = this.c;
        int[] iArrCopyOf = this.b;
        if (i == (iArrCopyOf.length << 3)) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length + 32);
            this.b = iArrCopyOf;
        }
        if (z) {
            int i2 = this.c;
            int i3 = i2 / 8;
            iArrCopyOf[i3] = iArrCopyOf[i3] | (128 >>> (i2 % 8));
        }
        this.c++;
    }

    public final void e(int i, int i2, int i3) {
        if (i3 < 0) {
            m17.a("Expected newLen to be ≥ 0, was " + i3);
        }
        int iMin = Math.min(i, i2);
        int iMax = Math.max(iMin, i2) - iMin;
        if (iMax >= 2 || iMax != i3) {
            int i4 = this.c + 1;
            int[] iArrCopyOf = this.b;
            if (i4 > iArrCopyOf.length / 3) {
                iArrCopyOf = Arrays.copyOf(this.b, Math.max(i4 << 1, (iArrCopyOf.length / 3) << 1) * 3);
                this.b = iArrCopyOf;
            }
            int i5 = this.c * 3;
            iArrCopyOf[i5] = iMin;
            iArrCopyOf[i5 + 1] = iMax;
            iArrCopyOf[i5 + 2] = i3;
            this.c = i4;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                int i = this.c;
                for (int i2 = 0; i2 < i; i2++) {
                    sb.append(((this.b[i2 / 8] >>> (7 - (i2 % 8))) & 1) == 1 ? '1' : '0');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
