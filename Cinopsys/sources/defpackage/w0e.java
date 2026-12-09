package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w0e implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ jw6 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ String v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ int y;
    public final /* synthetic */ Object z;

    public /* synthetic */ w0e(jw6 jw6Var, String str, String str2, boolean z, boolean z2, et5 et5Var, int i) {
        this.t = jw6Var;
        this.u = str;
        this.v = str2;
        this.w = z;
        this.x = z2;
        this.z = et5Var;
        this.y = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.y;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                x0e.c(this.u, this.v, this.t, this.w, this.x, (zz) obj3, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                c2i.h(this.t, this.u, this.v, this.w, this.x, (et5) obj3, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ w0e(String str, String str2, jw6 jw6Var, boolean z, boolean z2, zz zzVar, int i) {
        this.u = str;
        this.v = str2;
        this.t = jw6Var;
        this.w = z;
        this.x = z2;
        this.z = zzVar;
        this.y = i;
    }
}
