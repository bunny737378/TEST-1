package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nmc extends ojg implements yt5 {
    public /* synthetic */ int A;
    public /* synthetic */ snc w;
    public /* synthetic */ h0e x;
    public /* synthetic */ String y;
    public /* synthetic */ Double z;

    public nmc(ja3 ja3Var) {
        super(6, ja3Var);
    }

    @Override // defpackage.yt5
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int iIntValue = ((Number) obj5).intValue();
        nmc nmcVar = new nmc((ja3) obj6);
        nmcVar.w = (snc) obj;
        nmcVar.x = (h0e) obj2;
        nmcVar.y = (String) obj3;
        nmcVar.z = (Double) obj4;
        nmcVar.A = iIntValue;
        return nmcVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        snc sncVar = this.w;
        h0e h0eVar = this.x;
        String str = this.y;
        Double d = this.z;
        int i = this.A;
        d26.N(obj);
        return snc.a(sncVar, null, null, null, null, null, null, null, null, null, null, h0eVar.b, h0eVar.c, false, null, d != null ? new Integer(ul8.Q(d.doubleValue())) : null, (d == null || d.doubleValue() % 1.0d == 0.0d) ? null : d, null, i, str, null, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, null, null, false, false, false, null, false, false, false, false, false, 0, 0, 973078527, -7, 63);
    }
}
