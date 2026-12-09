package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r9l extends d5l {
    public final /* synthetic */ jyg t;
    public final /* synthetic */ vyk u;
    public final /* synthetic */ yel v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9l(yel yelVar, jyg jygVar, jyg jygVar2, vyk vykVar) {
        super(jygVar);
        this.t = jygVar2;
        this.u = vykVar;
        this.v = yelVar;
    }

    @Override // defpackage.d5l
    public final void a() {
        synchronized (this.v.f) {
            yel yelVar = this.v;
            jyg jygVar = this.t;
            yelVar.e.add(jygVar);
            jygVar.a.b(new fjk(yelVar, jygVar));
            if (this.v.k.getAndIncrement() > 0) {
                this.v.b.a("Already connected to the service.", new Object[0]);
            }
            yel.b(this.v, this.u);
        }
    }
}
