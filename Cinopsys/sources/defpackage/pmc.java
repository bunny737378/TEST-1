package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class pmc extends ojg implements wt5 {
    public /* synthetic */ String w;
    public /* synthetic */ boolean x;
    public /* synthetic */ boolean y;
    public final /* synthetic */ snc z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pmc(snc sncVar, ja3 ja3Var) {
        super(4, ja3Var);
        this.z = sncVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        pmc pmcVar = new pmc(this.z, (ja3) obj4);
        pmcVar.w = (String) obj;
        pmcVar.x = zBooleanValue;
        pmcVar.y = zBooleanValue2;
        return pmcVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String str = this.w;
        boolean z = this.x;
        boolean z2 = this.y;
        d26.N(obj);
        snc sncVar = this.z;
        if (!sncVar.G()) {
            z2 = sncVar.P;
        }
        return snc.a(this.z, null, null, null, null, null, null, null, null, null, null, 0, 0, false, null, null, null, null, 0, null, null, false, false, false, false, false, z2, false, null, false, false, false, false, false, false, null, null, null, null, false, false, false, str, false, z, false, false, false, 0, 0, -1, 2080373759, 63);
    }
}
