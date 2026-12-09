package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e86 implements gt5 {
    public final /* synthetic */ boolean q;
    public final /* synthetic */ long t;
    public final /* synthetic */ float u;

    public /* synthetic */ e86(boolean z, long j, float f) {
        this.q = z;
        this.t = j;
        this.u = f;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        z76 z76Var = (z76) obj;
        z76Var.getClass();
        boolean z = this.q;
        long j = this.t;
        z76Var.a(z ? -72057594037927936L : j);
        long jC = wl2.c(z ? 0.4f : 0.7f, j);
        if (jC == 16) {
            ds.i("color must be specified");
            return null;
        }
        z76Var.e = ql2.y1(bn1.N(new wbh(jC)));
        z76Var.b((zsk.t(this.u, 0.0f, 1.0f) * g86.c) + 0.0f);
        return woi.a;
    }
}
