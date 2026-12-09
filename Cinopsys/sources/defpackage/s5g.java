package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s5g extends y5g {
    public w2 c;
    public int d;
    public int e;

    public s5g(long j, w2 w2Var) {
        super(j);
        this.c = w2Var;
    }

    @Override // defpackage.y5g
    public final void a(y5g y5gVar) {
        synchronized (tl8.c) {
            y5gVar.getClass();
            this.c = ((s5g) y5gVar).c;
            this.d = ((s5g) y5gVar).d;
            this.e = ((s5g) y5gVar).e;
        }
    }

    @Override // defpackage.y5g
    public final y5g b() {
        return c(xyf.h().g());
    }

    @Override // defpackage.y5g
    public final y5g c(long j) {
        return new s5g(j, this.c);
    }
}
