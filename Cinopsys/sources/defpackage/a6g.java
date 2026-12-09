package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a6g extends y5g {
    public eeb c;
    public int d;

    public a6g(long j, eeb eebVar) {
        super(j);
        this.c = eebVar;
    }

    @Override // defpackage.y5g
    public final void a(y5g y5gVar) {
        synchronized (ayc.t) {
            y5gVar.getClass();
            this.c = ((a6g) y5gVar).c;
            this.d = ((a6g) y5gVar).d;
        }
    }

    @Override // defpackage.y5g
    public final y5g b() {
        return new a6g(xyf.h().g(), this.c);
    }

    @Override // defpackage.y5g
    public final y5g c(long j) {
        return new a6g(j, this.c);
    }
}
