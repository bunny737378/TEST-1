package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tqg extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w = 0;
    public /* synthetic */ Object x;
    public final /* synthetic */ zsg y;
    public final /* synthetic */ wv0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tqg(zsg zsgVar, wv0 wv0Var, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = zsgVar;
        this.z = wv0Var;
        this.A = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        t3a t3aVar = (t3a) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((tqg) v(ja3Var, t3aVar)).x(woiVar);
                break;
            default:
                ((tqg) v(ja3Var, t3aVar)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.A;
        wv0 wv0Var = this.z;
        zsg zsgVar = this.y;
        switch (b) {
            case 0:
                tqg tqgVar = new tqg(str, zsgVar, wv0Var, ja3Var);
                tqgVar.x = obj;
                return tqgVar;
            default:
                tqg tqgVar2 = new tqg(zsgVar, wv0Var, str, ja3Var);
                tqgVar2.x = obj;
                return tqgVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = this.A;
        wv0 wv0Var = this.z;
        t3a t3aVar = (t3a) this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                if (str == null) {
                    t3aVar.d(zsg.n(wv0Var));
                } else {
                    qpb qpbVarN = zsg.n(wv0Var);
                    t3aVar.getClass();
                    t3aVar.f(qpbVarN, str);
                }
                break;
            default:
                d26.N(obj);
                qpb qpbVar = zsg.p;
                qpb qpbVar2 = new qpb(bjb.p("watermarks_owner_slug_", wv0Var.name()));
                t3aVar.getClass();
                t3aVar.f(qpbVar2, str);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tqg(String str, zsg zsgVar, wv0 wv0Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = str;
        this.y = zsgVar;
        this.z = wv0Var;
    }
}
