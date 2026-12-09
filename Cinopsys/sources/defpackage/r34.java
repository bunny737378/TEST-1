package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r34 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;

    public /* synthetic */ r34(Object obj, float f, int i, byte b) {
        this.q = b;
        this.v = obj;
        this.t = f;
        this.u = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        float f = this.t;
        Object obj3 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                c44.b((ea6) obj3, f, (uu5) obj, nal.K(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                fke.a((vke) obj3, f, (uu5) obj, nal.K(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                a7e.n((zkg) obj3, f, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }
}
