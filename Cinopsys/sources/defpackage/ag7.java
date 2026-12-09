package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ag7 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ kb0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ag7(kb0 kb0Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = kb0Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((ag7) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((ag7) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                ag7 ag7Var = new ag7(this.y, ja3Var, (byte) 0);
                ag7Var.x = obj;
                return ag7Var;
            default:
                ag7 ag7Var2 = new ag7(this.y, ja3Var, (byte) 1);
                ag7Var2.x = obj;
                return ag7Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        kb0 kb0Var = this.y;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                qpb qpbVar = hg7.g;
                if (t3aVar.c(qpbVar) == null) {
                    t3aVar.f(qpbVar, kb0Var.q);
                }
                break;
            default:
                d26.N(obj);
                qpb qpbVar2 = gle.d;
                if (kb0Var != null) {
                    t3aVar.e(qpbVar2, kb0Var.q);
                } else {
                    t3aVar.d(qpbVar2);
                }
                break;
        }
        return woiVar;
    }
}
