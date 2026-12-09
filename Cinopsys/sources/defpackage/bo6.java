package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bo6 extends RuntimeException implements rq6 {
    public final pbd q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo6(pbd pbdVar) {
        super(cg5.k(pbdVar.a, "HTTP ", " ", pbdVar.b));
        pbdVar.getClass();
        this.q = pbdVar;
    }

    @Override // defpackage.rq6
    public final int a() {
        return this.q.a;
    }
}
