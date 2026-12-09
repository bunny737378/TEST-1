package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class hz4 implements Runnable, Comparable, md4 {
    private volatile Object _heap;
    public long q;
    public int t = -1;

    public hz4(long j) {
        this.q = j;
    }

    @Override // defpackage.md4
    public final void a() {
        synchronized (this) {
            Object obj = this._heap;
            mu5 mu5Var = kz4.a;
            if (obj != mu5Var) {
                iz4 iz4Var = obj instanceof iz4 ? (iz4) obj : null;
                if (iz4Var != null) {
                    synchronized (iz4Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof d8h ? (d8h) obj2 : null) != null) {
                            iz4Var.c(this.t);
                        }
                    }
                }
                this._heap = mu5Var;
            }
        }
    }

    public final int c(long j, iz4 iz4Var, jz4 jz4Var) {
        synchronized (this) {
            if (this._heap == kz4.a) {
                return 2;
            }
            synchronized (iz4Var) {
                hz4[] hz4VarArr = iz4Var.a;
                hz4 hz4Var = hz4VarArr != null ? hz4VarArr[0] : null;
                int i = jz4.B;
                if (gf0.a.getIntVolatile(jz4Var, jz4.z) == 1) {
                    return 1;
                }
                if (hz4Var == null) {
                    iz4Var.c = j;
                } else {
                    long j2 = hz4Var.q;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = iz4Var.c;
                    if (j - j3 > 0) {
                        iz4Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.q - j < 0) {
                    this.q = j;
                }
                iz4Var.a(this);
                return 0;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.q - ((hz4) obj).q;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(iz4 iz4Var) {
        if (this._heap != kz4.a) {
            this._heap = iz4Var;
        } else {
            ds.i("Failed requirement.");
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.q + ']';
    }
}
