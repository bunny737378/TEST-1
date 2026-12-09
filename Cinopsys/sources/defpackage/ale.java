package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ale extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ i4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ale(i4 i4Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = i4Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((ale) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((ale) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                ale aleVar = new ale(this.y, ja3Var, (byte) 0);
                aleVar.x = obj;
                return aleVar;
            default:
                ale aleVar2 = new ale(this.y, ja3Var, (byte) 1);
                aleVar2.x = obj;
                return aleVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        i4 i4Var = this.y;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                t3aVar.e(gle.e, i4Var.q);
                break;
            default:
                d26.N(obj);
                t3aVar.e(l7h.i, i4Var.q);
                break;
        }
        return woiVar;
    }
}
