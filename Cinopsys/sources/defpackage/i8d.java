package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class i8d extends qf7 implements et5 {
    public final /* synthetic */ byte t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i8d(Object obj, Object obj2, byte b) {
        super(0);
        this.t = b;
        this.u = obj;
        this.v = obj2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.t;
        Object obj = this.v;
        Object obj2 = this.u;
        switch (b) {
            case 0:
                z8d z8dVar = ((l8d) obj2).a;
                f4b f4bVar = z8dVar.k;
                bk7 bk7VarB = z8dVar.b();
                ja3 ja3Var = null;
                r47 r47Var = bk7VarB != null ? new r47(bk7VarB.c()) : null;
                bk7 bk7VarB2 = z8dVar.b();
                if ((bk7VarB2 != null ? Integer.valueOf(bk7VarB2.getIndex()) : null) != null) {
                    z8dVar.s.setValue(f4bVar.getValue());
                    i53.A(z8dVar.b, null, null, new y8d(z8dVar, z8dVar.c(), (ja3) null), 3);
                }
                z8dVar.m.setValue(new rma(0L));
                f4bVar.setValue(null);
                z8dVar.n.setValue(new r47(r47Var != null ? r47Var.a : 0L));
                grd grdVar = z8dVar.f;
                i53.A(grdVar.b, null, null, new erd(grdVar, ja3Var, (byte) 1), 3);
                z8dVar.o.setValue(null);
                z8dVar.p.setValue(null);
                ((et5) obj).b();
                return woi.a;
            case 1:
                return Boolean.valueOf(((String) obj2).equals(((z8d) obj).k.getValue()));
            default:
                return Float.valueOf(((Number) ((et5) ((e4a) obj2).getValue()).b()).floatValue() / (((Number) ((e4a) obj).getValue()).floatValue() / 1000.0f));
        }
    }
}
