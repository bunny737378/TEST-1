package defpackage;

import java.io.IOException;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class j2a implements pp3 {
    public boolean A;
    public final String t;
    public final xa5 u;
    public final lcg v;
    public final lcg w;
    public lcg x;
    public final long z;
    public int q = 1;
    public long y = 0;

    public j2a(String str, hz3 hz3Var, xa5 xa5Var) {
        this.t = str;
        this.u = xa5Var;
        this.v = new lcg(lra.u("--", str, "\r\nContent-Type: text/plain\r\n\r\n\r\n").toString());
        StringBuilder sbU = lra.u("--", str, "\r\n");
        for (String str2 : Collections.unmodifiableSet(hz3Var.b.keySet())) {
            sbU.append(str2);
            sbU.append(": ");
            sbU.append(hz3Var.b(str2));
            sbU.append("\r\n");
        }
        if (this.u.getSize() >= 0 && hz3Var.a("content-length").isEmpty()) {
            sbU.append("Content-Length: ");
            sbU.append(this.u.getSize());
            sbU.append("\r\n");
        }
        sbU.append("\r\n");
        lcg lcgVar = new lcg(sbU.toString());
        this.w = lcgVar;
        if (xa5Var.getSize() == -1) {
            this.z = -1L;
            return;
        }
        StringBuilder sb = new StringBuilder("\r\n--");
        sb.append(this.t);
        sra sraVarB = qqh.b();
        if (sraVarB.b()) {
            sb.append("\r\n\r\nX-Goog-Hash: ");
            sb.append((String) sraVarB.a());
            sb.append("\r\n--");
            sb.append(this.t);
        }
        sb.append("--");
        this.x = new lcg(sb.toString());
        this.z = this.x.getSize() + xa5Var.getSize() + lcgVar.getSize() + this.v.getSize();
    }

    @Override // defpackage.pp3
    public final boolean S() {
        return this.q != 5;
    }

    @Override // defpackage.pp3
    public final long c0() {
        return this.y;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.A = true;
        this.u.close();
    }

    @Override // defpackage.pp3
    public final long getSize() {
        return this.z;
    }

    @Override // defpackage.pp3
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        pp3 pp3Var;
        lcg lcgVar;
        if (this.A) {
            w46.k("Trying to read from an already-closed stream.");
            return 0;
        }
        if (!(bArr.length - i >= i2)) {
            ds.i("Buffer length must be greater than or equal to desired number of bytes.");
            return 0;
        }
        if (i2 != 0) {
            long j = this.y;
            while (true) {
                long j2 = this.y;
                if (j2 != j) {
                    return (int) (j2 - j);
                }
                int i3 = this.q;
                int iE = lra.E(i3);
                if (iE == 0) {
                    i3 = 2;
                    pp3Var = this.v;
                } else if (iE == 1) {
                    i3 = 3;
                    pp3Var = this.w;
                } else if (iE == 2) {
                    i3 = 4;
                    pp3Var = this.u;
                } else if (iE == 3) {
                    lcg lcgVar2 = this.x;
                    if (lcgVar2 == null) {
                        StringBuilder sb = new StringBuilder("\r\n--");
                        String str = this.t;
                        sb.append(str);
                        sra sraVarB = qqh.b();
                        if (sraVarB.b()) {
                            sb.append("\r\n\r\nX-Goog-Hash: ");
                            sb.append((String) sraVarB.a());
                            sb.append("\r\n--");
                            sb.append(str);
                        }
                        sb.append("--");
                        lcg lcgVar3 = new lcg(sb.toString());
                        this.x = lcgVar3;
                        lcgVar = lcgVar3;
                    } else {
                        lcgVar = lcgVar2;
                    }
                    i3 = 5;
                    pp3Var = lcgVar;
                } else if (iE != 4) {
                    pp3Var = null;
                }
                this.y += (long) pp3Var.read(bArr, i, i2);
                pp3Var.e0();
                if (!pp3Var.S()) {
                    this.q = i3;
                }
            }
        }
        return 0;
    }

    @Override // defpackage.pp3
    public final void e0() {
    }
}
