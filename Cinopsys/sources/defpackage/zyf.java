package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zyf extends y5g {
    public double c;

    public zyf(long j, double d) {
        super(j);
        this.c = d;
    }

    @Override // defpackage.y5g
    public final void a(y5g y5gVar) {
        y5gVar.getClass();
        this.c = ((zyf) y5gVar).c;
    }

    @Override // defpackage.y5g
    public final y5g b() {
        return c(this.a);
    }

    @Override // defpackage.y5g
    public final y5g c(long j) {
        return new zyf(j, this.c);
    }
}
