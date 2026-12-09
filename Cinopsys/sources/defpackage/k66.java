package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class k66 implements l1g {
    public byte q;
    public final qyc t;
    public final Inflater u;
    public final p07 v;
    public final CRC32 w;

    public k66(l1g l1gVar) {
        l1gVar.getClass();
        qyc qycVar = new qyc(l1gVar);
        this.t = qycVar;
        Inflater inflater = new Inflater(true);
        this.u = inflater;
        this.v = new p07(qycVar, inflater);
        this.w = new CRC32();
    }

    public static void c(int i, int i2, String str) throws IOException {
        if (i2 == i) {
            return;
        }
        throw new IOException(str + ": actual 0x" + xcg.d1(8, ayc.g0(i2)) + " != expected 0x" + xcg.d1(8, ayc.g0(i)));
    }

    @Override // defpackage.l1g
    public final long F(dp1 dp1Var, long j) throws IOException {
        byte b;
        k66 k66Var = this;
        qyc qycVar = k66Var.t;
        dp1 dp1Var2 = qycVar.t;
        dp1Var.getClass();
        if (j < 0) {
            ds.g(tb2.m("byteCount < 0: ", j));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        byte b2 = k66Var.q;
        CRC32 crc32 = k66Var.w;
        if (b2 == 0) {
            qycVar.a0(10L);
            byte bM = dp1Var2.m(3L);
            boolean z = ((bM >> 1) & 1) == 1;
            if (z) {
                k66Var.g(dp1Var2, 0L, 10L);
            }
            c(8075, qycVar.r(), "ID1ID2");
            qycVar.B(8L);
            if (((bM >> 2) & 1) == 1) {
                qycVar.a0(2L);
                if (z) {
                    g(dp1Var2, 0L, 2L);
                }
                long jK = dp1Var2.K() & 65535;
                qycVar.a0(jK);
                if (z) {
                    g(dp1Var2, 0L, jK);
                }
                qycVar.B(jK);
            }
            if (((bM >> 3) & 1) == 1) {
                long jC = qycVar.c((byte) 0, 0L, Long.MAX_VALUE);
                if (jC == -1) {
                    throw new EOFException();
                }
                if (z) {
                    g(dp1Var2, 0L, jC + 1);
                }
                qycVar.B(jC + 1);
            }
            if (((bM >> 4) & 1) == 1) {
                long jC2 = qycVar.c((byte) 0, 0L, Long.MAX_VALUE);
                if (jC2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    k66Var = this;
                    k66Var.g(dp1Var2, 0L, jC2 + 1);
                } else {
                    k66Var = this;
                }
                qycVar.B(jC2 + 1);
            } else {
                k66Var = this;
            }
            if (z) {
                c(qycVar.v(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            k66Var.q = (byte) 1;
            b2 = 1;
        }
        if (b2 == 1) {
            long j2 = dp1Var.t;
            long jF = k66Var.v.F(dp1Var, j);
            if (jF != -1) {
                k66Var.g(dp1Var, j2, jF);
                return jF;
            }
            b = 2;
            k66Var.q = (byte) 2;
            b2 = 2;
        } else {
            b = 2;
        }
        if (b2 == b) {
            c(qycVar.m(), (int) crc32.getValue(), "CRC");
            c(qycVar.m(), (int) k66Var.u.getBytesWritten(), "ISIZE");
            k66Var.q = (byte) 3;
            if (!qycVar.t()) {
                w46.k("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.v.close();
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return this.t.q.d();
    }

    public final void g(dp1 dp1Var, long j, long j2) {
        q5e q5eVar = dp1Var.q;
        q5eVar.getClass();
        while (true) {
            long j3 = q5eVar.c - q5eVar.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            q5eVar = q5eVar.f;
            q5eVar.getClass();
        }
        while (j2 > 0) {
            int i = (int) (((long) q5eVar.b) + j);
            int iMin = (int) Math.min(q5eVar.c - i, j2);
            this.w.update(q5eVar.a, i, iMin);
            j2 -= (long) iMin;
            q5eVar = q5eVar.f;
            q5eVar.getClass();
            j = 0;
        }
    }
}
