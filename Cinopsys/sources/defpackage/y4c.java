package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y4c extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ lv1 y;
    public final /* synthetic */ kv1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y4c(lv1 lv1Var, kv1 kv1Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = lv1Var;
        this.z = kv1Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((y4c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((y4c) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                y4c y4cVar = new y4c(this.y, this.z, ja3Var, (byte) 0);
                y4cVar.x = obj;
                return y4cVar;
            default:
                y4c y4cVar2 = new y4c(this.y, this.z, ja3Var, (byte) 1);
                y4cVar2.x = obj;
                return y4cVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        kv1 kv1Var = this.z;
        lv1 lv1Var = this.y;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                t3aVar.e(q6c.H, lv1Var.name());
                t3aVar.e(q6c.J, kv1Var.name());
                break;
            default:
                d26.N(obj);
                t3aVar.e(q6c.G, lv1Var.name());
                t3aVar.e(q6c.I, kv1Var.name());
                break;
        }
        return woiVar;
    }
}
