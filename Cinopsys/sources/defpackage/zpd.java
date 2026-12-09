package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class zpd extends ojg implements ut5 {
    public /* synthetic */ Object w;
    public final /* synthetic */ l1d x;
    public final /* synthetic */ float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpd(l1d l1dVar, float f, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = l1dVar;
        this.y = f;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        zpd zpdVar = (zpd) v((ja3) obj2, (hqd) obj);
        woi woiVar = woi.a;
        zpdVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        zpd zpdVar = new zpd(this.x, this.y, ja3Var);
        zpdVar.w = obj;
        return zpdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        hqd hqdVar = (hqd) this.w;
        d26.N(obj);
        this.x.q = hqdVar.a(this.y);
        return woi.a;
    }
}
