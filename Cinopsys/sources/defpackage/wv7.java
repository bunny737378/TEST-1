package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wv7 implements b2g {
    public final yv7 q;
    public final int t;
    public final int u;

    public wv7(yv7 yv7Var, int i, int i2) {
        this.q = yv7Var;
        this.t = i;
        this.u = i2;
    }

    @Override // defpackage.b2g
    public final int getBeginIndex() {
        return this.t;
    }

    @Override // defpackage.b2g
    public final int getEndIndex() {
        return this.u;
    }

    public final String toString() {
        return bjb.r(b3.n("Link{type=", this.t, String.valueOf(this.q), ", beginIndex=", ", endIndex="), this.u, "}");
    }
}
