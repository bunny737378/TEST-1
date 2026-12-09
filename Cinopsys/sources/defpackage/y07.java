package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y07 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ short t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y07(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        short s = this.t;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                z07.a((w07) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(s | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                h9c.n((w48) obj5, (fj3) obj4, (gt5) obj3, (uu5) obj, nal.K(s | 1));
                break;
        }
        return woiVar;
    }
}
