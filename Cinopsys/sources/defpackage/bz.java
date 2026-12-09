package defpackage;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class bz {
    public int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;

    public static int g(int i) {
        return h(i << 3);
    }

    public static int h(int i) {
        return tb2.b(i, 9, 352) >>> 6;
    }

    public static int i(long j) {
        return tb2.c(9, 640, j) >>> 6;
    }

    public final void A(byte[] bArr, int i, int i2) {
        q(bArr, i, i2);
    }

    public final void B(int i, String str) throws IOException {
        D(i, 2);
        C(str);
    }

    public final void C(String str) throws IOException {
        byte[] bArr = (byte[]) this.d;
        int length = str.length() * 3;
        int iH = h(length);
        int i = iH + length;
        int i2 = this.a;
        if (i > i2) {
            byte[] bArr2 = new byte[length];
            int iL = uvi.a.L(str, bArr2, 0, length);
            F(iL);
            q(bArr2, 0, iL);
            return;
        }
        if (i > i2 - this.b) {
            j();
        }
        int iH2 = h(str.length());
        int i3 = this.b;
        try {
            if (iH2 == iH) {
                int i4 = i3 + iH2;
                this.b = i4;
                int iL2 = uvi.a.L(str, bArr, i4, i2 - i4);
                this.b = i3;
                e((iL2 - i3) - iH2);
                this.b = iL2;
            } else {
                ick ickVar = uvi.a;
                int iN = ickVar.N(str);
                e(iN);
                this.b = ickVar.L(str, bArr, this.b, iN);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new kj2(e);
        }
    }

    public final void D(int i, int i2) {
        F((i << 3) | i2);
    }

    public final void E(int i, int i2) {
        k(20);
        d(i, 0);
        e(i2);
    }

    public final void F(int i) {
        k(5);
        e(i);
    }

    public final void G(int i, long j) {
        k(20);
        d(i, 0);
        f(j);
    }

    public final void H(long j) {
        k(10);
        f(j);
    }

    public final int a(long j) {
        int i = this.a + 1;
        long[] jArr = (long[]) this.c;
        int length = jArr.length;
        if (i > length) {
            int i2 = length << 1;
            long[] jArr2 = new long[i2];
            int[] iArr = new int[i2];
            ze0.B0(jArr, jArr2, 0, 0, jArr.length);
            ze0.C0(0, 0, 14, (int[]) this.d, iArr);
            this.c = jArr2;
            this.d = iArr;
        }
        int i3 = this.a;
        this.a = i3 + 1;
        int[] iArr2 = (int[]) this.e;
        int length2 = iArr2.length;
        if (this.b >= length2) {
            int i4 = length2 << 1;
            iArr2 = new int[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                iArr2[i5] = i6;
                i5 = i6;
            }
            ze0.C0(0, 0, 14, (int[]) this.e, iArr2);
            this.e = iArr2;
        }
        int[] iArr3 = iArr2;
        int i7 = this.b;
        this.b = iArr2[i7];
        long[] jArr3 = (long[]) this.c;
        jArr3[i3] = j;
        ((int[]) this.d)[i3] = i7;
        iArr3[i7] = i3;
        while (i3 > 0) {
            int i8 = ((i3 + 1) >> 1) - 1;
            if (e77.t(jArr3[i8], j) <= 0) {
                break;
            }
            n(i8, i3);
            i3 = i8;
        }
        return i7;
    }

    public final void b(int i) {
        int i2 = this.b;
        byte[] bArr = (byte[]) this.d;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.b = i2 + 4;
    }

    public final void c(long j) {
        int i = this.b;
        byte[] bArr = (byte[]) this.d;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.b = i + 8;
    }

    public final void d(int i, int i2) {
        e((i << 3) | i2);
    }

    public final void e(int i) {
        int i2 = this.b;
        int i3 = i & (-128);
        byte[] bArr = (byte[]) this.d;
        if (i3 == 0) {
            bArr[i2] = (byte) i;
            this.b = i2 + 1;
            return;
        }
        bArr[i2] = (byte) (i | 128);
        int i4 = i >>> 7;
        if ((i4 & (-128)) == 0) {
            bArr[i2 + 1] = (byte) i4;
            this.b = i2 + 2;
            return;
        }
        bArr[i2 + 1] = (byte) (i4 | 128);
        int i5 = i >>> 14;
        if ((i5 & (-128)) == 0) {
            bArr[i2 + 2] = (byte) i5;
            this.b = i2 + 3;
            return;
        }
        bArr[i2 + 2] = (byte) (i5 | 128);
        int i6 = i >>> 21;
        if ((i6 & (-128)) == 0) {
            bArr[i2 + 3] = (byte) i6;
            this.b = i2 + 4;
        } else {
            bArr[i2 + 3] = (byte) (i6 | 128);
            bArr[i2 + 4] = (byte) (i >>> 28);
            this.b = i2 + 5;
        }
    }

    public final void f(long j) {
        int i = this.b;
        long j2 = j & (-128);
        byte[] bArr = (byte[]) this.d;
        if (j2 == 0) {
            bArr[i] = (byte) j;
            this.b = i + 1;
            return;
        }
        bArr[i] = (byte) (((int) j) | 128);
        long j3 = j >>> 7;
        if ((j3 & (-128)) == 0) {
            bArr[i + 1] = (byte) j3;
            this.b = i + 2;
            return;
        }
        bArr[i + 1] = (byte) (((int) j3) | 128);
        long j4 = j >>> 14;
        if ((j4 & (-128)) == 0) {
            bArr[i + 2] = (byte) j4;
            this.b = i + 3;
            return;
        }
        bArr[i + 2] = (byte) (((int) j4) | 128);
        long j5 = j >>> 21;
        if ((j5 & (-128)) == 0) {
            bArr[i + 3] = (byte) j5;
            this.b = i + 4;
            return;
        }
        bArr[i + 3] = (byte) (((int) j5) | 128);
        long j6 = j >>> 28;
        if ((j6 & (-128)) == 0) {
            bArr[i + 4] = (byte) j6;
            this.b = i + 5;
            return;
        }
        bArr[i + 4] = (byte) (((int) j6) | 128);
        long j7 = j >>> 35;
        if ((j7 & (-128)) == 0) {
            bArr[i + 5] = (byte) j7;
            this.b = i + 6;
            return;
        }
        bArr[i + 5] = (byte) (((int) j7) | 128);
        long j8 = j >>> 42;
        if ((j8 & (-128)) == 0) {
            bArr[i + 6] = (byte) j8;
            this.b = i + 7;
            return;
        }
        bArr[i + 6] = (byte) (((int) j8) | 128);
        long j9 = j >>> 49;
        if ((j9 & (-128)) == 0) {
            bArr[i + 7] = (byte) j9;
            this.b = i + 8;
            return;
        }
        bArr[i + 7] = (byte) (((int) j9) | 128);
        long j10 = j >>> 56;
        if (((-128) & j10) == 0) {
            bArr[i + 8] = (byte) j10;
            this.b = i + 9;
        } else {
            bArr[i + 8] = (byte) (((int) j10) | 128);
            bArr[i + 9] = (byte) (j >>> 63);
            this.b = i + 10;
        }
    }

    public final void j() {
        eoi eoiVar = (eoi) this.e;
        eoiVar.q.write((byte[]) this.d, 0, this.b);
        this.b = 0;
    }

    public final void k(int i) {
        if (this.a - this.b < i) {
            j();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    public final xv2 l(TypedArray typedArray, Resources.Theme theme, String str, int i) {
        xv2 xv2Var;
        Object obj = null;
        byte b = 0;
        if (qt.G((XmlResourceParser) this.c, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 < 28 || i2 > 31) {
                try {
                    xv2Var = xv2.b(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
                } catch (Exception e) {
                    Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                    xv2Var = null;
                }
                if (xv2Var == null) {
                    xv2Var = new xv2(obj, b, b);
                }
            } else {
                xv2Var = new xv2(obj, typedValue.data, b);
            }
        } else {
            xv2Var = new xv2(obj, b, b);
        }
        o(typedArray.getChangingConfigurations());
        return xv2Var;
    }

    public final float m(TypedArray typedArray, String str, int i, float f) {
        if (qt.G((XmlResourceParser) this.c, str)) {
            f = typedArray.getFloat(i, f);
        }
        o(typedArray.getChangingConfigurations());
        return f;
    }

    public final void n(int i, int i2) {
        long[] jArr = (long[]) this.c;
        int[] iArr = (int[]) this.d;
        int[] iArr2 = (int[]) this.e;
        long j = jArr[i];
        jArr[i] = jArr[i2];
        jArr[i2] = j;
        int i3 = iArr[i];
        int i4 = iArr[i2];
        iArr[i] = i4;
        iArr[i2] = i3;
        iArr2[i4] = i;
        iArr2[i3] = i2;
    }

    public final void o(int i) {
        this.a |= i;
    }

    public final void p(byte b) {
        if (this.b == this.a) {
            j();
        }
        int i = this.b;
        ((byte[]) this.d)[i] = b;
        this.b = i + 1;
    }

    public final void q(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.a;
        int i4 = this.b;
        int i5 = i3 - i4;
        byte[] bArr2 = (byte[]) this.d;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i4, i2);
            this.b += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.b = i3;
        j();
        if (i7 > i3) {
            ((eoi) this.e).q.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.b = i7;
        }
    }

    public final void r(int i, boolean z) {
        k(11);
        d(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.b;
        ((byte[]) this.d)[i2] = b;
        this.b = i2 + 1;
    }

    public final void s(int i, st1 st1Var) {
        D(i, 2);
        t(st1Var);
    }

    public final void t(st1 st1Var) {
        F(st1Var.size());
        st1Var.o(this);
    }

    public final void u(int i, int i2) {
        k(14);
        d(i, 5);
        b(i2);
    }

    public final void v(int i) {
        k(4);
        b(i);
    }

    public final void w(int i, long j) {
        k(18);
        d(i, 1);
        c(j);
    }

    public final void x(long j) {
        k(8);
        c(j);
    }

    public final void y(int i, int i2) {
        k(20);
        d(i, 0);
        if (i2 >= 0) {
            e(i2);
        } else {
            f(i2);
        }
    }

    public final void z(int i) {
        if (i >= 0) {
            F(i);
        } else {
            H(i);
        }
    }
}
