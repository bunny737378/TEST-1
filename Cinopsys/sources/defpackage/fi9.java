package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fi9 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ long t;
    public final /* synthetic */ long u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ fi9(int i, long j, long j2, String str, String str2) {
        this.v = str;
        this.w = str2;
        this.t = j;
        this.u = j2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                ck7.k((String) obj4, (String) obj3, this.t, this.u, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                n7b.F((mx6) obj4, this.t, this.u, (sr9) obj3, (uu5) obj, iK2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(1);
                jlg.i(this.t, (jw6) obj4, this.u, (et5) obj3, (uu5) obj, iK3);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ fi9(long j, jw6 jw6Var, long j2, et5 et5Var, int i) {
        this.t = j;
        this.v = jw6Var;
        this.u = j2;
        this.w = et5Var;
    }

    public /* synthetic */ fi9(mx6 mx6Var, long j, long j2, sr9 sr9Var, int i) {
        this.v = mx6Var;
        this.t = j;
        this.u = j2;
        this.w = sr9Var;
    }
}
