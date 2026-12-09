package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a5c extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ i1g z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a5c(String str, i1g i1gVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
        this.z = i1gVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((a5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 1:
                ((a5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 2:
                ((a5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 3:
                ((a5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 4:
                ((a5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((a5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                a5c a5cVar = new a5c(this.y, this.z, ja3Var, (byte) 0);
                a5cVar.x = obj;
                return a5cVar;
            case 1:
                a5c a5cVar2 = new a5c(this.y, this.z, ja3Var, (byte) 1);
                a5cVar2.x = obj;
                return a5cVar2;
            case 2:
                a5c a5cVar3 = new a5c(this.y, this.z, ja3Var, (byte) 2);
                a5cVar3.x = obj;
                return a5cVar3;
            case 3:
                a5c a5cVar4 = new a5c(this.y, this.z, ja3Var, (byte) 3);
                a5cVar4.x = obj;
                return a5cVar4;
            case 4:
                a5c a5cVar5 = new a5c(this.y, this.z, ja3Var, (byte) 4);
                a5cVar5.x = obj;
                return a5cVar5;
            default:
                a5c a5cVar6 = new a5c(this.y, this.z, ja3Var, (byte) 5);
                a5cVar6.x = obj;
                return a5cVar6;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        i1g i1gVar = this.z;
        String str = this.y;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                t3aVar.e(q6c.Z, str);
                t3aVar.e(q6c.a0, i1gVar.name());
                break;
            case 1:
                d26.N(obj);
                t3aVar.e(q6c.A, str);
                t3aVar.e(q6c.B, i1gVar.name());
                break;
            case 2:
                d26.N(obj);
                t3aVar.e(q6c.V, str);
                t3aVar.e(q6c.W, i1gVar.name());
                break;
            case 3:
                d26.N(obj);
                t3aVar.e(q6c.y, str);
                t3aVar.e(q6c.z, i1gVar.name());
                break;
            case 4:
                d26.N(obj);
                t3aVar.e(q6c.X, str);
                t3aVar.e(q6c.Y, i1gVar.name());
                break;
            default:
                d26.N(obj);
                t3aVar.e(q6c.C, str);
                t3aVar.e(q6c.D, i1gVar.name());
                break;
        }
        return woiVar;
    }
}
