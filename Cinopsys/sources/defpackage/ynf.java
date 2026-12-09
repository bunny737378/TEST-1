package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ynf extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ cof y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ynf(cof cofVar, String str, String str2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = cofVar;
        this.z = str;
        this.A = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((ynf) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 1:
                ((ynf) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((ynf) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                ynf ynfVar = new ynf(this.y, this.z, this.A, ja3Var, (byte) 0);
                ynfVar.x = obj;
                return ynfVar;
            case 1:
                ynf ynfVar2 = new ynf(this.y, this.z, this.A, ja3Var, (byte) 1);
                ynfVar2.x = obj;
                return ynfVar2;
            default:
                ynf ynfVar3 = new ynf(this.y, this.z, this.A, ja3Var, (byte) 2);
                ynfVar3.x = obj;
                return ynfVar3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.A;
        String str2 = this.z;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                qpb qpbVarH = cof.h(str2);
                t3aVar.getClass();
                t3aVar.f(qpbVarH, str);
                break;
            case 1:
                d26.N(obj);
                qpb qpbVarB = cof.b(str2);
                t3aVar.getClass();
                t3aVar.f(qpbVarB, str);
                break;
            default:
                d26.N(obj);
                qpb qpbVarC = cof.c(str2);
                t3aVar.getClass();
                t3aVar.f(qpbVarC, str);
                break;
        }
        return woiVar;
    }
}
