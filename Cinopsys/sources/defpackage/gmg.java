package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gmg extends ojg implements vt5 {
    public final /* synthetic */ n20 A;
    public final /* synthetic */ m1d B;
    public final /* synthetic */ kmg C;
    public /* synthetic */ k3b w;
    public final /* synthetic */ m1d x;
    public final /* synthetic */ m1d y;
    public final /* synthetic */ m1d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmg(m1d m1dVar, m1d m1dVar2, m1d m1dVar3, n20 n20Var, m1d m1dVar4, kmg kmgVar, ja3 ja3Var) {
        super(3, ja3Var);
        this.x = m1dVar;
        this.y = m1dVar2;
        this.z = m1dVar3;
        this.A = n20Var;
        this.B = m1dVar4;
        this.C = kmgVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        m1d m1dVar = this.B;
        kmg kmgVar = this.C;
        gmg gmgVar = new gmg(this.x, this.y, this.z, this.A, m1dVar, kmgVar, (ja3) obj3);
        gmgVar.w = (k3b) obj2;
        return gmgVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        k3b k3bVar = this.w;
        d26.N(obj);
        qug qugVar = (qug) k3bVar.q;
        y50 y50Var = (y50) k3bVar.t;
        this.x.q += y50Var.a;
        m1d m1dVar = this.y;
        int i = m1dVar.q;
        int i2 = y50Var.b;
        m1dVar.q = i + i2;
        m1d m1dVar2 = this.z;
        int size = qugVar.b.size() + m1dVar2.q;
        m1dVar2.q = size;
        n20 n20Var = this.A;
        if (n20Var != null) {
            n20Var.g(new Integer(size), new Integer(this.B.q), new llg(qugVar.a));
        }
        boolean zD0 = s6e.d0(i2, qugVar.c, y50Var.c);
        if (zD0) {
            leg.X0(this.C.u.a, null, "Critical batch failed/limited, pausing queue to maintain consistency.", false);
        }
        return Boolean.valueOf(!zD0);
    }
}
