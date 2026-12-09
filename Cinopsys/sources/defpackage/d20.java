package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d20 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ jw6 t;
    public final /* synthetic */ long u;
    public final /* synthetic */ sr9 v;

    public /* synthetic */ d20(jw6 jw6Var, long j, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.t = jw6Var;
        this.u = j;
        this.v = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                m20.b(this.t, this.u, this.v, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                dr4.a(this.t, this.u, this.v, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }
}
