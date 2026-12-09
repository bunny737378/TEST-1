package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public final class za5 implements l1g {
    public final uc7 q;
    public long t;
    public boolean u;

    public za5(uc7 uc7Var, long j) {
        this.q = uc7Var;
        this.t = j;
    }

    @Override // defpackage.l1g
    public final long F(dp1 dp1Var, long j) {
        long j2;
        long j3;
        int i;
        dp1Var.getClass();
        if (this.u) {
            ds.r("closed");
            return 0L;
        }
        uc7 uc7Var = this.q;
        long j4 = this.t;
        if (j < 0) {
            ds.g(tb2.m("byteCount < 0: ", j));
            return 0L;
        }
        long j5 = j + j4;
        long j6 = j4;
        while (true) {
            if (j6 < j5) {
                q5e q5eVarW = dp1Var.W(1);
                byte[] bArr = q5eVarW.a;
                int i2 = q5eVarW.c;
                j2 = -1;
                int iMin = (int) Math.min(j5 - j6, 8192 - i2);
                synchronized (uc7Var) {
                    bArr.getClass();
                    uc7Var.v.seek(j6);
                    i = 0;
                    while (true) {
                        if (i < iMin) {
                            int i3 = uc7Var.v.read(bArr, i2, iMin - i);
                            if (i3 != -1) {
                                i += i3;
                            } else if (i == 0) {
                                i = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i == -1) {
                    if (q5eVarW.b == q5eVarW.c) {
                        dp1Var.q = q5eVarW.a();
                        t5e.a(q5eVarW);
                    }
                    if (j4 == j6) {
                        j3 = -1;
                        break;
                    }
                } else {
                    q5eVarW.c += i;
                    long j7 = i;
                    j6 += j7;
                    dp1Var.t += j7;
                }
            } else {
                j2 = -1;
            }
            j3 = j6 - j4;
            break;
        }
        if (j3 != j2) {
            this.t += j3;
        }
        return j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        uc7 uc7Var = this.q;
        if (this.u) {
            return;
        }
        this.u = true;
        ReentrantLock reentrantLock = uc7Var.u;
        reentrantLock.lock();
        try {
            int i = uc7Var.t - 1;
            uc7Var.t = i;
            if (i == 0 && uc7Var.q) {
                reentrantLock.unlock();
                synchronized (uc7Var) {
                    uc7Var.v.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return kbh.d;
    }
}
