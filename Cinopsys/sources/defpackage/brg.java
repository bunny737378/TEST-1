package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class brg extends ojg implements ut5 {
    public /* synthetic */ Object w;
    public final /* synthetic */ zsg x;
    public final /* synthetic */ wv0 y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public brg(zsg zsgVar, wv0 wv0Var, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = zsgVar;
        this.y = wv0Var;
        this.z = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        brg brgVar = (brg) v((ja3) obj2, (t3a) obj);
        woi woiVar = woi.a;
        brgVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        brg brgVar = new brg(this.x, this.y, this.z, ja3Var);
        brgVar.w = obj;
        return brgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        t3a t3aVar = (t3a) this.w;
        d26.N(obj);
        qpb qpbVar = zsg.p;
        qpb qpbVar2 = new qpb(bjb.p("last_sync_at_", this.y.name()));
        Long l = new Long(this.z);
        t3aVar.getClass();
        t3aVar.f(qpbVar2, l);
        return woi.a;
    }
}
