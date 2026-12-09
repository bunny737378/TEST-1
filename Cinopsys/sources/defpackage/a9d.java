package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class a9d extends qf7 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ z8d B;
    public final /* synthetic */ byte t;
    public final /* synthetic */ String u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ sr9 x;
    public final /* synthetic */ cz2 y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a9d(Object obj, z8d z8dVar, String str, sr9 sr9Var, boolean z, sr9 sr9Var2, cz2 cz2Var, int i, byte b) {
        super(2);
        this.t = b;
        this.A = obj;
        this.B = z8dVar;
        this.u = str;
        this.v = sr9Var;
        this.w = z;
        this.x = sr9Var2;
        this.y = cz2Var;
        this.z = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.t;
        woi woiVar = woi.a;
        int i = this.z;
        z8d z8dVar = this.B;
        Object obj3 = this.A;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                int iK = nal.K(i | 1);
                p7b.q((qk7) obj3, (d9d) z8dVar, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK);
                break;
            default:
                ((Number) obj2).intValue();
                int iK2 = nal.K(i | 1);
                q7b.q((rl7) obj3, (h9d) z8dVar, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
