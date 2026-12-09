package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bzf extends y5g {
    public int c;

    public bzf(int i, long j) {
        super(j);
        this.c = i;
    }

    @Override // defpackage.y5g
    public final void a(y5g y5gVar) {
        y5gVar.getClass();
        this.c = ((bzf) y5gVar).c;
    }

    @Override // defpackage.y5g
    public final y5g b() {
        return c(xyf.h().g());
    }

    @Override // defpackage.y5g
    public final y5g c(long j) {
        return new bzf(this.c, j);
    }
}
