package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lxi implements gxi {
    public final byte q;

    /* JADX WARN: Multi-variable type inference failed */
    public lxi(int i) {
        this.q = i;
    }

    @Override // defpackage.gxi
    public final int i() {
        return this.q;
    }

    @Override // defpackage.gxi
    public final int j() {
        return 0;
    }

    @Override // defpackage.dxi
    public final j30 k(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return j < ((long) this.q) * 1000000 ? j30Var : j30Var2;
    }

    @Override // defpackage.dxi
    public final j30 h(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return j30Var3;
    }
}
