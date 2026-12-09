package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dh0 {
    public final long a;
    public long b;

    public dh0() {
        this.a = 60L;
        this.b = 43200L;
    }

    public final boolean a(int i) {
        if ((i >>> 7) != 0) {
            return false;
        }
        return (((i < 64 ? this.a : this.b) >>> i) & 1) == 1;
    }

    public final dh0 b(dh0 dh0Var) {
        return new dh0(this.a | dh0Var.a, this.b | dh0Var.b);
    }

    public dh0(dh0 dh0Var) {
        this.a = dh0Var.a;
        this.b = dh0Var.b;
    }

    public dh0(long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
