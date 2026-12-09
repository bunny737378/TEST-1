package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vd4 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ float u;
    public final /* synthetic */ short v;
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vd4(sr9 sr9Var, float f, long j, int i, int i2) {
        this.q = (byte) 0;
        this.x = sr9Var;
        this.u = f;
        this.t = j;
        this.v = i;
        this.w = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        short s = this.v;
        Object obj3 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(s | 1);
                jz1.l((sr9) obj3, this.u, this.t, (uu5) obj, iK, this.w);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(s | 1);
                r9g.a(this.t, (jw6) obj3, this.u, (uu5) obj, iK2, this.w);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(s | 1);
                r9g.e(this.t, (String) obj3, this.u, (uu5) obj, iK3, this.w);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vd4(long j, Object obj, float f, int i, int i2, byte b) {
        this.q = b;
        this.t = j;
        this.x = obj;
        this.u = f;
        this.v = i;
        this.w = i2;
    }
}
