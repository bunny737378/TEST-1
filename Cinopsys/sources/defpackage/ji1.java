package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ji1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;

    public /* synthetic */ ji1(qe8 qe8Var, byte b) {
        this.q = b;
        this.t = qe8Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Querying purchases");
            case 1:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Start Offerings update from network.");
            case 2:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Offerings cache is stale, updating from network in foreground");
            case 3:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Updating pending purchase queue");
            case 4:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" App foregrounded");
            case 5:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" CustomerInfo cache is stale, updating from network in foreground.");
            default:
                return ql2.R0(qe8Var.a(), "", null, null, null, 62).concat(" Syncing purchases");
        }
    }
}
