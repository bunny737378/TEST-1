package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ql6 {
    public long c;
    public final qyc d;
    public int g;
    public int h;
    public int a = 4096;
    public final ArrayList b = new ArrayList();
    public ga6[] e = new ga6[8];
    public int f = 7;

    public ql6(rm6 rm6Var) {
        this.d = new qyc(rm6Var);
    }

    public final void a(ga6 ga6Var) {
        this.b.add(ga6Var);
        long jD = this.c + ((long) (ga6Var.b.d() + ga6Var.a.d()));
        this.c = jD;
        if (jD <= 262144) {
            return;
        }
        w46.k("header byte count limit of 262144 exceeded");
    }

    public final int b(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.e.length;
            while (true) {
                length--;
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                ga6 ga6Var = this.e[length];
                ga6Var.getClass();
                int i4 = ga6Var.c;
                i -= i4;
                this.h -= i4;
                this.g--;
                i3++;
            }
            ga6[] ga6VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(ga6VarArr, i5, ga6VarArr, i5 + i3, this.g);
            this.f += i3;
        }
        return i3;
    }

    public final xt1 c(int i) throws IOException {
        if (i >= 0) {
            ga6[] ga6VarArr = sl6.a;
            if (i <= ga6VarArr.length - 1) {
                return ga6VarArr[i].a;
            }
        }
        int length = this.f + 1 + (i - sl6.a.length);
        if (length >= 0) {
            ga6[] ga6VarArr2 = this.e;
            if (length < ga6VarArr2.length) {
                ga6 ga6Var = ga6VarArr2[length];
                ga6Var.getClass();
                return ga6Var.a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public final void d(ga6 ga6Var) {
        a(ga6Var);
        int i = ga6Var.c;
        int i2 = this.a;
        if (i > i2) {
            ga6[] ga6VarArr = this.e;
            ze0.H0(0, ga6VarArr.length, null, ga6VarArr);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        b((this.h + i) - i2);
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

    public final xt1 e() {
        qyc qycVar = this.d;
        byte b = qycVar.readByte();
        byte[] bArr = mhk.a;
        int i = b & 255;
        int i2 = 0;
        boolean z = (b & 128) == 128;
        long jF = f(i, 127);
        if (this.c + jF > 262144) {
            w46.k("header byte count limit of 262144 exceeded");
            return null;
        }
        if (!z) {
            return qycVar.i(jF);
        }
        dp1 dp1Var = new dp1();
        hh1 hh1Var = er6.c;
        hh1 hh1Var2 = hh1Var;
        int i3 = 0;
        for (long j = 0; j < jF; j++) {
            byte b2 = qycVar.readByte();
            byte[] bArr2 = mhk.a;
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                hh1[] hh1VarArr = (hh1[]) hh1Var2.u;
                hh1VarArr.getClass();
                hh1Var2 = hh1VarArr[(i2 >>> (i3 - 8)) & 255];
                hh1Var2.getClass();
                if (((hh1[]) hh1Var2.u) == null) {
                    dp1Var.j0(hh1Var2.q);
                    i3 -= hh1Var2.t;
                    hh1Var2 = hh1Var;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            hh1[] hh1VarArr2 = (hh1[]) hh1Var2.u;
            hh1VarArr2.getClass();
            hh1 hh1Var3 = hh1VarArr2[(i2 << (8 - i3)) & 255];
            hh1Var3.getClass();
            int i4 = hh1Var3.t;
            if (((hh1[]) hh1Var3.u) != null || i4 > i3) {
                break;
            }
            dp1Var.j0(hh1Var3.q);
            i3 -= i4;
            hh1Var2 = hh1Var;
        }
        return dp1Var.y(dp1Var.t);
    }

    public final int f(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        long j = i2;
        int i4 = 0;
        int i5 = 0;
        while (i4 != 5) {
            byte b = this.d.readByte();
            byte[] bArr = mhk.a;
            i4++;
            long j2 = ((long) (b & 127)) << i5;
            if (j2 > 2147483647L - j) {
                w46.k("HPACK integer overflow");
                return 0;
            }
            j += j2;
            if ((b & 128) == 0) {
                return (int) j;
            }
            i5 += 7;
        }
        w46.k("HPACK integer overflow");
        return 0;
    }
}
