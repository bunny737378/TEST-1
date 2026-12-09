package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ge5 extends pbb {
    public final ev5 c;

    public ge5(ev5 ev5Var) {
        this.c = ev5Var;
    }

    @Override // defpackage.pbb
    public final boolean a() {
        ev5 ev5Var = this.c;
        if (!ev5Var.z()) {
            return false;
        }
        if (ev5Var.v() > 0 || ev5Var.u() > 0) {
            return true;
        }
        return ev5Var.y() && ev5Var.x().s();
    }
}
