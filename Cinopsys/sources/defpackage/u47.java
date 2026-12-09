package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class u47 extends s47 {
    public static final u47 v = new u47(1, 0, 1);

    public u47(int i, int i2) {
        super(i, i2, 1);
    }

    public final boolean b(int i) {
        return this.q <= i && i <= this.t;
    }

    @Override // defpackage.s47
    public final boolean equals(Object obj) {
        if (!(obj instanceof u47)) {
            return false;
        }
        if (isEmpty() && ((u47) obj).isEmpty()) {
            return true;
        }
        u47 u47Var = (u47) obj;
        return this.q == u47Var.q && this.t == u47Var.t;
    }

    @Override // defpackage.s47
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.q * 31) + this.t;
    }

    @Override // defpackage.s47
    public final boolean isEmpty() {
        return this.q > this.t;
    }

    @Override // defpackage.s47
    public final String toString() {
        return this.q + ".." + this.t;
    }
}
