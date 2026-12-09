package defpackage;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class rl6 {
    public final dp1 a;
    public boolean c;
    public int g;
    public int h;
    public int b = Integer.MAX_VALUE;
    public int d = 4096;
    public ga6[] e = new ga6[8];
    public int f = 7;

    public rl6(dp1 dp1Var) {
        this.a = dp1Var;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                ga6 ga6Var = this.e[length];
                ga6Var.getClass();
                i -= ga6Var.c;
                int i4 = this.h;
                ga6 ga6Var2 = this.e[length];
                ga6Var2.getClass();
                this.h = i4 - ga6Var2.c;
                this.g--;
                i3++;
                length--;
            }
            ga6[] ga6VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(ga6VarArr, i5, ga6VarArr, i5 + i3, this.g);
            ga6[] ga6VarArr2 = this.e;
            int i6 = this.f + 1;
            Arrays.fill(ga6VarArr2, i6, i6 + i3, (Object) null);
            this.f += i3;
        }
    }

    public final void b(ga6 ga6Var) {
        int i = ga6Var.c;
        int i2 = this.d;
        if (i > i2) {
            ga6[] ga6VarArr = this.e;
            ze0.H0(0, ga6VarArr.length, null, ga6VarArr);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i) - i2);
        int i3 = this.g + 1;
        ga6[] ga6VarArr2 = this.e;
        if (i3 > ga6VarArr2.length) {
            ga6[] ga6VarArr3 = new ga6[ga6VarArr2.length << 1];
            System.arraycopy(ga6VarArr2, 0, ga6VarArr3, ga6VarArr2.length, ga6VarArr2.length);
            this.f = this.e.length - 1;
            this.e = ga6VarArr3;
            ga6VarArr2 = ga6VarArr3;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        ga6VarArr2[i4] = ga6Var;
        this.g++;
        this.h += i;
    }

    public final void c(xt1 xt1Var) throws EOFException {
        xt1Var.getClass();
        int[] iArr = er6.a;
        int iD = xt1Var.d();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < iD; i++) {
            byte bI = xt1Var.i(i);
            byte[] bArr = mhk.a;
            j2 += (long) er6.b[bI & 255];
        }
        int i2 = (int) ((j2 + 7) >> 3);
        int iD2 = xt1Var.d();
        dp1 dp1Var = this.a;
        if (i2 >= iD2) {
            e(xt1Var.d(), 127, 0);
            dp1Var.h0(xt1Var);
            return;
        }
        dp1 dp1Var2 = new dp1();
        int[] iArr2 = er6.a;
        int iD3 = xt1Var.d();
        int i3 = 0;
        for (int i4 = 0; i4 < iD3; i4++) {
            byte bI2 = xt1Var.i(i4);
            byte[] bArr2 = mhk.a;
            int i5 = bI2 & 255;
            int i6 = er6.a[i5];
            byte b = er6.b[i5];
            j = (j << b) | ((long) i6);
            i3 += b;
            while (i3 >= 8) {
                i3 -= 8;
                dp1Var2.j0((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            dp1Var2.j0((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        xt1 xt1VarY = dp1Var2.y(dp1Var2.t);
        e(xt1VarY.d(), 127, 128);
        dp1Var.h0(xt1VarY);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final void d(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        if (this.c) {
            int i = this.b;
            if (i < this.d) {
                e(i, 31, 32);
            }
            this.c = false;
            this.b = Integer.MAX_VALUE;
            e(this.d, 31, 32);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ga6 ga6Var = (ga6) arrayList.get(i2);
            xt1 xt1VarQ = ga6Var.a.q();
            xt1 xt1Var = ga6Var.b;
            Integer num = (Integer) sl6.b.get(xt1VarQ);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    ga6[] ga6VarArr = sl6.a;
                    if (e77.i(ga6VarArr[iIntValue].b, xt1Var)) {
                        length = length2;
                    } else if (e77.i(ga6VarArr[length2].b, xt1Var)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.e.length;
                for (int i3 = this.f + 1; i3 < length3; i3++) {
                    ga6 ga6Var2 = this.e[i3];
                    ga6Var2.getClass();
                    if (e77.i(ga6Var2.a, xt1VarQ)) {
                        ga6 ga6Var3 = this.e[i3];
                        ga6Var3.getClass();
                        if (e77.i(ga6Var3.b, xt1Var)) {
                            length2 = sl6.a.length + (i3 - this.f);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.f) + sl6.a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else if (length == -1) {
                this.a.j0(64);
                c(xt1VarQ);
                c(xt1Var);
                b(ga6Var);
            } else {
                xt1 xt1Var2 = ga6.d;
                xt1VarQ.getClass();
                xt1Var2.getClass();
                if (!xt1VarQ.l(0, xt1Var2, xt1Var2.d()) || e77.i(ga6.i, xt1VarQ)) {
                    e(length, 63, 64);
                    c(xt1Var);
                    b(ga6Var);
                } else {
                    e(length, 15, 0);
                    c(xt1Var);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        dp1 dp1Var = this.a;
        if (i < i2) {
            dp1Var.j0(i3 | i);
            return;
        }
        dp1Var.j0(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            dp1Var.j0((i4 & 127) | 128);
            i4 >>>= 7;
        }
        dp1Var.j0(i4);
    }
}
