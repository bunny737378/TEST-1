package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w77 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ long t;
    public final /* synthetic */ short u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w77(long j, t5h t5hVar, cz2 cz2Var, int i) {
        this.t = j;
        this.v = t5hVar;
        this.w = cz2Var;
        this.u = i;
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
                int iK = nal.K(3073);
                zr4.g((jw6) obj4, this.t, (String) obj3, this.u, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(this.u | 1);
                h7e.e(this.t, (t5h) obj4, (cz2) obj3, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w77(jw6 jw6Var, long j, String str, int i, int i2) {
        this.v = jw6Var;
        this.t = j;
        this.w = str;
        this.u = i;
    }
}
