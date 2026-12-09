package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vk implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ jw6 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ String w;
    public final /* synthetic */ et5 x;

    public /* synthetic */ vk(jw6 jw6Var, String str, String str2, et5 et5Var, boolean z, int i) {
        this.t = jw6Var;
        this.u = str;
        this.w = str2;
        this.x = et5Var;
        this.v = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                dbg.a(nal.K(1), this.x, (uu5) obj, this.t, this.u, this.w, this.v);
                break;
            default:
                ((Integer) obj2).getClass();
                cs4.v(nal.K(1), this.x, (uu5) obj, this.t, this.u, this.w, this.v);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ vk(jw6 jw6Var, String str, boolean z, String str2, et5 et5Var, int i) {
        this.t = jw6Var;
        this.u = str;
        this.v = z;
        this.w = str2;
        this.x = et5Var;
    }
}
