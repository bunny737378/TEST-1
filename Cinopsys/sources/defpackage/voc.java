package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class voc implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ float t;
    public final /* synthetic */ long u;
    public final /* synthetic */ byte v;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ voc(float f, int i, long j) {
        this.t = f;
        this.u = j;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(7);
                n7b.H(this.t, this.u, (uu5) obj, iK, this.v);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(this.v | 1);
                fke.l(this.t, this.u, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ voc(float f, long j, int i, int i2) {
        this.t = f;
        this.u = j;
        this.v = i2;
    }
}
