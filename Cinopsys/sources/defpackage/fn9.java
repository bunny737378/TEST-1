package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fn9 implements et5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ hn9 B;
    public final /* synthetic */ String q;
    public final /* synthetic */ wv0 t;
    public final /* synthetic */ long u;
    public final /* synthetic */ ym9 v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ String x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Integer z;

    public /* synthetic */ fn9(String str, wv0 wv0Var, long j, ym9 ym9Var, boolean z, String str2, boolean z2, Integer num, Integer num2, hn9 hn9Var) {
        this.q = str;
        this.t = wv0Var;
        this.u = j;
        this.v = ym9Var;
        this.w = z;
        this.x = str2;
        this.y = z2;
        this.z = num;
        this.A = num2;
        this.B = hn9Var;
    }

    @Override // defpackage.et5
    public final Object b() throws Throwable {
        String string = bn1.Y().toString();
        String str = this.q;
        dp9 dp9Var = new dp9(str, string, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A);
        hn9 hn9Var = this.B;
        hn9Var.h(hn9Var.f(str), hn9.e.c(dp9.Companion.serializer(), dp9Var));
        hn9Var.b.l(hn9Var.c(str));
        return dp9Var;
    }
}
