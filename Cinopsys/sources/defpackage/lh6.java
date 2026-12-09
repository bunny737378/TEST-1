package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lh6 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ List y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lh6(List list, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = list;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((lh6) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 1:
                ((lh6) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((lh6) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                lh6 lh6Var = new lh6(this.y, ja3Var, (byte) 0);
                lh6Var.x = obj;
                return lh6Var;
            case 1:
                lh6 lh6Var2 = new lh6(this.y, ja3Var, (byte) 1);
                lh6Var2.x = obj;
                return lh6Var2;
            default:
                lh6 lh6Var3 = new lh6(this.y, ja3Var, (byte) 2);
                lh6Var3.x = obj;
                return lh6Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.e(yh6.i, ql2.R0(this.y, ",", null, null, null, 62));
                break;
            case 1:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                t3aVar2.e(yh6.j, ql2.R0(this.y, ",", null, null, null, 62));
                break;
            default:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                t3aVar3.e(yh6.k, ql2.R0(this.y, ",", null, null, null, 62));
                break;
        }
        return woiVar;
    }
}
