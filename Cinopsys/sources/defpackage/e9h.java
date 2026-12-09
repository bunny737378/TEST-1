package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e9h implements vt5 {
    public final /* synthetic */ float q;
    public final /* synthetic */ String t;

    public /* synthetic */ e9h(float f, String str) {
        this.q = f;
        this.t = str;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        ab9 ab9Var = (ab9) obj;
        sa9 sa9Var = (sa9) obj2;
        ab9Var.getClass();
        sa9Var.getClass();
        lib libVarI = sa9Var.I(((g63) obj3).a);
        float f = this.q;
        int iR = ul8.R(0.127f * f);
        return ab9Var.a0(libVarI.q, libVarI.t - ul8.R(f * (xcg.L0(this.t, ',') ? 0.2f : 0.34f)), np4.q, new l5(libVarI, iR, (byte) 10));
    }
}
