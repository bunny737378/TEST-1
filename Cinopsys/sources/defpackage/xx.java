package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xx implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fy t;
    public final /* synthetic */ qzg u;

    public /* synthetic */ xx(fy fyVar, qzg qzgVar, byte b) {
        this.q = b;
        this.t = fyVar;
        this.u = qzgVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        byte b2 = 7;
        qzg qzgVar = this.u;
        fy fyVar = this.t;
        switch (b) {
            case 0:
                wx wxVar = fyVar.f;
                qi qiVar = new qi((Object) qzgVar, (byte) 5);
                o1d o1dVar = new o1d();
                fyVar.e.d("dataBuilder", wxVar, new e5(o1dVar, qiVar, b2));
                Object obj = o1dVar.q;
                if (obj != null) {
                    return (pzg) obj;
                }
                e77.X("result");
                throw null;
            case 1:
                wx wxVar2 = fyVar.g;
                xx xxVar = new xx(fyVar, qzgVar, (byte) 2);
                o1d o1dVar2 = new o1d();
                fyVar.e.d("positioner", wxVar2, new e5(o1dVar2, xxVar, b2));
                Object obj2 = o1dVar2.q;
                if (obj2 != null) {
                    return (b1d) obj2;
                }
                e77.X("result");
                throw null;
            default:
                Object objB = fyVar.c.b();
                dh7 dh7Var = (dh7) (((dh7) objB).w() ? objB : null);
                return dh7Var == null ? b1d.e : qzgVar.s(dh7Var).m(dh7Var.Y(0L));
        }
    }
}
