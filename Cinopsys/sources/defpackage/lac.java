package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lac extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ kpi x;
    public final /* synthetic */ et5 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lac(kpi kpiVar, et5 et5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = kpiVar;
        this.y = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((lac) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((lac) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        et5 et5Var = this.y;
        kpi kpiVar = this.x;
        switch (b) {
            case 0:
                return new lac(kpiVar, et5Var, ja3Var, (byte) 0);
            default:
                return new lac(kpiVar, et5Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        et5 et5Var = this.y;
        kpi kpiVar = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                if (kpiVar.a() != null) {
                    et5Var.b();
                }
                break;
            default:
                d26.N(obj);
                if (kpiVar.a() != null) {
                    et5Var.b();
                }
                break;
        }
        return woiVar;
    }
}
