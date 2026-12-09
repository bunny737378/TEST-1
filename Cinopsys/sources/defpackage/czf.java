package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class czf extends y5g {
    public long c;

    public czf(long j, long j2) {
        super(j);
        this.c = j2;
    }

    @Override // defpackage.y5g
    public final void a(y5g y5gVar) {
        y5gVar.getClass();
        this.c = ((czf) y5gVar).c;
    }

    @Override // defpackage.y5g
    public final y5g b() {
        return c(xyf.h().g());
    }

    @Override // defpackage.y5g
    public final y5g c(long j) {
        return new czf(j, this.c);
    }
}
