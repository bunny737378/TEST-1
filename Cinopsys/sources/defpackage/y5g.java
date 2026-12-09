package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class y5g {
    public long a;
    public y5g b;

    public y5g(long j) {
        this.a = j;
    }

    public abstract void a(y5g y5gVar);

    public y5g b() {
        return new l14(xyf.h().g());
    }

    public y5g c(long j) {
        y5g y5gVarB = b();
        y5gVarB.a = j;
        return y5gVarB;
    }
}
