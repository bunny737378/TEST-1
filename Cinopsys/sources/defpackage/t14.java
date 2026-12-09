package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t14 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ byte w;
    public final /* synthetic */ byte x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t14(String str, et5 et5Var, et5 et5Var2, et5 et5Var3, sr9 sr9Var, Boolean bool, et5 et5Var4, int i, int i2) {
        this.t = str;
        this.u = et5Var;
        this.v = et5Var2;
        this.y = et5Var3;
        this.z = sr9Var;
        this.A = bool;
        this.B = et5Var4;
        this.w = i;
        this.x = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = this.w;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.z;
        Object obj6 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(b2 | 1);
                ry1.a(this.t, (String) obj6, (String) obj5, this.u, this.v, (String) obj4, (Integer) obj3, (uu5) obj, iK, this.x);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(b2 | 1);
                uh7.m(this.t, this.u, this.v, (et5) obj6, (sr9) obj5, (Boolean) obj4, (et5) obj3, (uu5) obj, iK2, this.x);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t14(String str, String str2, String str3, et5 et5Var, et5 et5Var2, String str4, Integer num, int i, int i2) {
        this.t = str;
        this.y = str2;
        this.z = str3;
        this.u = et5Var;
        this.v = et5Var2;
        this.A = str4;
        this.B = num;
        this.w = i;
        this.x = i2;
    }
}
