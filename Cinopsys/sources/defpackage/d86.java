package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d86 implements gt5 {
    public final /* synthetic */ boolean q;
    public final /* synthetic */ long t;
    public final /* synthetic */ float u;
    public final /* synthetic */ long v;
    public final /* synthetic */ float w;

    public /* synthetic */ d86(float f, float f2, long j, long j2, boolean z) {
        this.q = z;
        this.t = j;
        this.u = f;
        this.v = j2;
        this.w = f2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        z76 z76Var = (z76) obj;
        z76Var.getClass();
        boolean z = this.q;
        z76Var.a(z ? -72057594037927936L : this.t);
        float f = this.u;
        if (z) {
            f *= 0.6f;
        }
        long jC = wl2.c(f, this.v);
        if (jC == 16) {
            ds.i("color must be specified");
            return null;
        }
        z76Var.e = ql2.y1(bn1.N(new wbh(jC)));
        z76Var.b((zsk.t(this.w, 0.0f, 1.0f) * g86.b) + 0.0f);
        return woi.a;
    }
}
