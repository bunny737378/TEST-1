package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wqg extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ String B;
    public /* synthetic */ Object w;
    public final /* synthetic */ zsg x;
    public final /* synthetic */ wv0 y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wqg(zsg zsgVar, wv0 wv0Var, int i, String str, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = zsgVar;
        this.y = wv0Var;
        this.z = i;
        this.A = str;
        this.B = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        wqg wqgVar = (wqg) v((ja3) obj2, (t3a) obj);
        woi woiVar = woi.a;
        wqgVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        wqg wqgVar = new wqg(this.x, this.y, this.z, this.A, this.B, ja3Var);
        wqgVar.w = obj;
        return wqgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        t3a t3aVar = (t3a) this.w;
        d26.N(obj);
        wv0 wv0Var = this.y;
        qpb qpbVarY = zsg.y(wv0Var);
        Integer num = new Integer(this.z);
        t3aVar.getClass();
        t3aVar.f(qpbVarY, num);
        String str = this.A;
        if (str == null) {
            t3aVar.d(zsg.z(wv0Var));
        } else {
            t3aVar.f(zsg.z(wv0Var), str);
        }
        String str2 = this.B;
        if (str2 == null) {
            t3aVar.d(zsg.w(wv0Var));
        } else {
            t3aVar.f(zsg.w(wv0Var), str2);
        }
        return woi.a;
    }
}
