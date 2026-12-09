package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class hm6 implements d05 {
    public static final pa6 f;
    public final hna a;
    public final c05 b;
    public final ai2 c;
    public byte d;
    public final va6 e;

    static {
        pa6 pa6Var = pa6.t;
        String[] strArr = (String[]) Arrays.copyOf(new String[]{"OkHttp-Response-Body", "Truncated"}, 2);
        if (strArr.length % 2 != 0) {
            ds.i("Expected alternating header names and values");
            return;
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (strArr2[i2] == null) {
                ds.i("Headers cannot be null");
                return;
            }
            strArr2[i2] = xcg.y1(strArr[i2]).toString();
        }
        int iD = ul8.D(0, strArr2.length - 1, 2);
        if (iD >= 0) {
            while (true) {
                String str = strArr2[i];
                String str2 = strArr2[i + 1];
                i53.w(str);
                i53.x(str2, str);
                if (i == iD) {
                    break;
                } else {
                    i += 2;
                }
            }
        }
        f = new pa6(strArr2);
    }

    public hm6(hna hnaVar, c05 c05Var, ai2 ai2Var) {
        ai2Var.getClass();
        this.a = hnaVar;
        this.b = c05Var;
        this.c = ai2Var;
        this.e = new va6((qyc) ai2Var.u);
    }

    @Override // defpackage.d05
    public final l1g a(obd obdVar) {
        bad badVar = obdVar.q;
        if (!eo6.a(obdVar)) {
            return k(badVar.a, 0L);
        }
        String strB = obdVar.x.b("Transfer-Encoding");
        if (strB == null) {
            strB = null;
        }
        if ("chunked".equalsIgnoreCase(strB)) {
            br6 br6Var = badVar.a;
            if (this.d == 4) {
                this.d = (byte) 5;
                return new em6(this, br6Var);
            }
            w46.f(this.d, "state: ");
            return null;
        }
        long jE = ohk.e(obdVar);
        if (jE != -1) {
            return k(badVar.a, jE);
        }
        br6 br6Var2 = badVar.a;
        if (this.d != 4) {
            w46.f(this.d, "state: ");
            return null;
        }
        this.d = (byte) 5;
        this.b.e();
        br6Var2.getClass();
        return new gm6(this, br6Var2);
    }

    @Override // defpackage.d05
    public final void b() {
        ((pyc) this.c.v).flush();
    }

    @Override // defpackage.d05
    public final boolean c() {
        return this.d == 6;
    }

    @Override // defpackage.d05
    public final void cancel() {
        this.b.cancel();
    }

    @Override // defpackage.d05
    public final ssf d(bad badVar, long j) throws ProtocolException {
        badVar.getClass();
        ead eadVar = badVar.d;
        if (eadVar != null && eadVar.c()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if ("chunked".equalsIgnoreCase(badVar.c.b("Transfer-Encoding"))) {
            if (this.d == 1) {
                this.d = (byte) 2;
                return new dm6(this);
            }
            w46.f(this.d, "state: ");
            return null;
        }
        if (j == -1) {
            ds.r("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.d == 1) {
            this.d = (byte) 2;
            return new iz3(this);
        }
        w46.f(this.d, "state: ");
        return null;
    }

    @Override // defpackage.d05
    public final nbd e(boolean z) {
        va6 va6Var = this.e;
        qyc qycVar = (qyc) va6Var.b;
        byte b = this.d;
        if (b != 0 && b != 1 && b != 2 && b != 3) {
            w46.f(this.d, "state: ");
            return null;
        }
        try {
            String strZ = qycVar.z(va6Var.a);
            va6Var.a -= (long) strZ.length();
            px6 px6VarY = e9e.y(strZ);
            int i = px6VarY.b;
            nbd nbdVar = new nbd();
            nbdVar.b = (dgc) px6VarY.c;
            nbdVar.c = i;
            nbdVar.d = (String) px6VarY.d;
            na6 na6Var = new na6();
            while (true) {
                String strZ2 = qycVar.z(va6Var.a);
                va6Var.a -= (long) strZ2.length();
                if (strZ2.length() == 0) {
                    break;
                }
                na6Var.a(strZ2);
            }
            nbdVar.f = i53.m(i53.k(na6Var));
            if (z && i == 100) {
                return null;
            }
            if (i == 100) {
                this.d = (byte) 3;
                return nbdVar;
            }
            if (102 > i || i >= 200) {
                this.d = (byte) 4;
                return nbdVar;
            }
            this.d = (byte) 3;
            return nbdVar;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.b.h().a.h.h()), e);
        }
    }

    @Override // defpackage.d05
    public final long f(obd obdVar) {
        if (!eo6.a(obdVar)) {
            return 0L;
        }
        String strB = obdVar.x.b("Transfer-Encoding");
        if (strB == null) {
            strB = null;
        }
        if ("chunked".equalsIgnoreCase(strB)) {
            return -1L;
        }
        return ohk.e(obdVar);
    }

    @Override // defpackage.d05
    public final void g(bad badVar) {
        badVar.getClass();
        Proxy.Type type = this.b.h().b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(badVar.b);
        sb.append(' ');
        br6 br6Var = badVar.a;
        if (br6Var.f() || type != Proxy.Type.HTTP) {
            String strB = br6Var.b();
            String strD = br6Var.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(br6Var);
        }
        sb.append(" HTTP/1.1");
        m(badVar.c, sb.toString());
    }

    @Override // defpackage.d05
    public final void h() {
        ((pyc) this.c.v).flush();
    }

    @Override // defpackage.d05
    public final a1g i() {
        return this.c;
    }

    @Override // defpackage.d05
    public final c05 j() {
        return this.b;
    }

    public final fm6 k(br6 br6Var, long j) {
        if (this.d == 4) {
            this.d = (byte) 5;
            return new fm6(this, br6Var, j);
        }
        w46.f(this.d, "state: ");
        return null;
    }

    public final void l(obd obdVar) {
        long jE = ohk.e(obdVar);
        if (jE == -1) {
            return;
        }
        fm6 fm6VarK = k(obdVar.q.a, jE);
        ohk.f(fm6VarK, Integer.MAX_VALUE);
        fm6VarK.close();
    }

    public final void m(pa6 pa6Var, String str) {
        if (this.d != 0) {
            w46.f(this.d, "state: ");
            return;
        }
        ai2 ai2Var = this.c;
        pyc pycVar = (pyc) ai2Var.v;
        pycVar.I(str);
        pycVar.I("\r\n");
        int size = pa6Var.size();
        int i = 0;
        while (true) {
            pyc pycVar2 = (pyc) ai2Var.v;
            if (i >= size) {
                pycVar2.I("\r\n");
                this.d = (byte) 1;
                return;
            } else {
                pycVar2.I(i53.l(pa6Var, i));
                pycVar2.I(": ");
                pycVar2.I(i53.n(pa6Var, i));
                pycVar2.I("\r\n");
                i++;
            }
        }
    }
}
