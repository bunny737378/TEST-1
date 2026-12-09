package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g5c extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ m9c y;
    public final /* synthetic */ i1g z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g5c(m9c m9cVar, i1g i1gVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = m9cVar;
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
                ((g5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 1:
                ((g5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 2:
                ((g5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 3:
                ((g5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 4:
                ((g5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 5:
                ((g5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            case 6:
                ((g5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((g5c) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                g5c g5cVar = new g5c(this.y, this.z, ja3Var, (byte) 0);
                g5cVar.x = obj;
                return g5cVar;
            case 1:
                g5c g5cVar2 = new g5c(this.y, this.z, ja3Var, (byte) 1);
                g5cVar2.x = obj;
                return g5cVar2;
            case 2:
                g5c g5cVar3 = new g5c(this.y, this.z, ja3Var, (byte) 2);
                g5cVar3.x = obj;
                return g5cVar3;
            case 3:
                g5c g5cVar4 = new g5c(this.y, this.z, ja3Var, (byte) 3);
                g5cVar4.x = obj;
                return g5cVar4;
            case 4:
                g5c g5cVar5 = new g5c(this.y, this.z, ja3Var, (byte) 4);
                g5cVar5.x = obj;
                return g5cVar5;
            case 5:
                g5c g5cVar6 = new g5c(this.y, this.z, ja3Var, (byte) 5);
                g5cVar6.x = obj;
                return g5cVar6;
            case 6:
                g5c g5cVar7 = new g5c(this.y, this.z, ja3Var, (byte) 6);
                g5cVar7.x = obj;
                return g5cVar7;
            default:
                g5c g5cVar8 = new g5c(this.y, this.z, ja3Var, (byte) 7);
                g5cVar8.x = obj;
                return g5cVar8;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        i1g i1gVar = this.z;
        m9c m9cVar = this.y;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                t3aVar.e(q6c.v, m9cVar.name());
                t3aVar.e(q6c.w, i1gVar.name());
                break;
            case 1:
                d26.N(obj);
                t3aVar.e(q6c.r, m9cVar.name());
                t3aVar.e(q6c.s, i1gVar.name());
                break;
            case 2:
                d26.N(obj);
                t3aVar.e(q6c.t, m9cVar.name());
                t3aVar.e(q6c.u, i1gVar.name());
                break;
            case 3:
                d26.N(obj);
                t3aVar.e(q6c.h, m9cVar.name());
                t3aVar.e(q6c.i, i1gVar.name());
                break;
            case 4:
                d26.N(obj);
                t3aVar.e(q6c.j, m9cVar.name());
                t3aVar.e(q6c.k, i1gVar.name());
                break;
            case 5:
                d26.N(obj);
                t3aVar.e(q6c.p, m9cVar.name());
                t3aVar.e(q6c.q, i1gVar.name());
                break;
            case 6:
                d26.N(obj);
                t3aVar.e(q6c.l, m9cVar.name());
                t3aVar.e(q6c.m, i1gVar.name());
                break;
            default:
                d26.N(obj);
                t3aVar.e(q6c.n, m9cVar.name());
                t3aVar.e(q6c.o, i1gVar.name());
                break;
        }
        return woiVar;
    }
}
