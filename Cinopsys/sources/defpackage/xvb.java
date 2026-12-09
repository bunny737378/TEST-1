package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xvb extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ jwb y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xvb(jwb jwbVar, String str, String str2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = jwbVar;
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
                ((xvb) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((xvb) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                xvb xvbVar = new xvb(this.y, this.z, this.A, ja3Var, (byte) 0);
                xvbVar.x = obj;
                return xvbVar;
            default:
                xvb xvbVar2 = new xvb(this.y, this.z, this.A, ja3Var, (byte) 1);
                xvbVar2.x = obj;
                return xvbVar2;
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
                qpb qpbVar = jwb.d;
                qpb qpbVar2 = new qpb(bjb.p("profile_rail_tab_", str2));
                t3aVar.getClass();
                t3aVar.f(qpbVar2, str);
                break;
            default:
                d26.N(obj);
                qpb qpbVar3 = jwb.d;
                qpb qpbVar4 = new qpb(bjb.p("see_all_sort_", str2));
                t3aVar.getClass();
                t3aVar.f(qpbVar4, str);
                break;
        }
        return woiVar;
    }
}
