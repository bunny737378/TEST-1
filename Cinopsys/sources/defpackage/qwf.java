package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qwf {
    public static final qpb d = new qpb("smartlist_hide_watched");
    public static final qpb e = new qpb("smartlist_hide_watching");
    public static final qpb f = new qpb("smartlist_hide_watchlist");
    public static final qpb g = new qpb("smartlist_hide_collected");
    public static final qpb h = new qpb("smartlist_hide_favourite");
    public static final qpb i = new qpb("list_detail_list_layout");
    public final eo3 a;
    public final oyc b;
    public final oyc c;

    public qwf(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        nwf nwfVar = new nwf(eo3Var.b(), (byte) 0);
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        rg5 rg5VarK = qgl.K(nwfVar, gx3Var);
        swf swfVar = new swf(false, false, false, false, false);
        jy1 jy1Var = nqe.a;
        this.b = rn3.W(rg5VarK, hc3Var, jy1Var, swfVar);
        this.c = rn3.W(qgl.K(new nwf(eo3Var.b(), (byte) 1), gx3Var), hc3Var, jy1Var, Boolean.FALSE);
    }
}
