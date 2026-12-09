package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g24 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ float w;
    public final /* synthetic */ int x;
    public final /* synthetic */ byte y;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g24(w81 w81Var, float[] fArr, float f, sr9 sr9Var, int i, int i2) {
        this.q = (byte) 2;
        this.t = w81Var;
        this.u = fArr;
        this.w = f;
        this.v = sr9Var;
        this.x = i;
        this.y = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.x;
        Object obj3 = this.u;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                sy1.b((String) obj4, (gt5) obj3, this.v, this.w, (uu5) obj, iK, this.y);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                sy1.b((String) obj4, (gt5) obj3, this.v, this.w, (uu5) obj, iK2, this.y);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                z6.b((w81) obj4, (float[]) obj3, this.w, this.v, (uu5) obj, iK3, this.y);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g24(String str, gt5 gt5Var, sr9 sr9Var, float f, int i, int i2, byte b) {
        this.q = b;
        this.t = str;
        this.u = gt5Var;
        this.v = sr9Var;
        this.w = f;
        this.x = i;
        this.y = i2;
    }
}
