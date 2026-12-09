package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class te {
    public static final re Companion = new re();
    public final we a;
    public final p14 b;
    public final ysi c;
    public final er1 d;

    /* JADX WARN: Code duplicated, block: B:84:0x00d7  */
    public te(vq1 vq1Var) {
        we weVar;
        p14 p14Var;
        ysi ysiVar;
        boolean z = vq1Var instanceof tq1;
        er1 er1Var = null;
        if (z) {
            weVar = we.unknown;
        } else if (vq1Var instanceof nq1) {
            weVar = we.navigate_back;
        } else if (vq1Var instanceof qq1) {
            weVar = we.navigate_to;
        } else if (vq1Var instanceof sq1) {
            weVar = we.restore_purchases;
        } else if (vq1Var instanceof uq1) {
            weVar = we.workflow;
        } else {
            if (!(vq1Var instanceof lq1)) {
                qp3.c();
                throw null;
            }
            weVar = we.close_workflow;
        }
        if (z || (vq1Var instanceof nq1) || (vq1Var instanceof sq1) || (vq1Var instanceof uq1) || (vq1Var instanceof lq1)) {
            p14Var = null;
        } else {
            if (!(vq1Var instanceof qq1)) {
                qp3.c();
                throw null;
            }
            mr1 mr1Var = ((qq1) vq1Var).a;
            if (mr1Var instanceof yq1) {
                p14Var = p14.customer_center;
            } else if (mr1Var instanceof br1) {
                p14Var = p14.privacy_policy;
            } else if (mr1Var instanceof hr1) {
                p14Var = p14.terms;
            } else if (mr1Var instanceof lr1) {
                p14Var = p14.url;
            } else if (mr1Var instanceof er1) {
                p14Var = p14.sheet;
            } else {
                if (!(mr1Var instanceof ir1)) {
                    qp3.c();
                    throw null;
                }
                p14Var = p14.unknown;
            }
        }
        if (z || (vq1Var instanceof nq1) || (vq1Var instanceof sq1) || (vq1Var instanceof uq1) || (vq1Var instanceof lq1)) {
            ysiVar = null;
        } else {
            if (!(vq1Var instanceof qq1)) {
                qp3.c();
                throw null;
            }
            mr1 mr1Var2 = ((qq1) vq1Var).a;
            if ((mr1Var2 instanceof ir1) || (mr1Var2 instanceof yq1) || (mr1Var2 instanceof er1)) {
                ysiVar = null;
            } else if (mr1Var2 instanceof br1) {
                br1 br1Var = (br1) mr1Var2;
                ysiVar = new ysi(br1Var.a, br1Var.b);
            } else if (mr1Var2 instanceof hr1) {
                hr1 hr1Var = (hr1) mr1Var2;
                ysiVar = new ysi(hr1Var.a, hr1Var.b);
            } else {
                if (!(mr1Var2 instanceof lr1)) {
                    qp3.c();
                    throw null;
                }
                lr1 lr1Var = (lr1) mr1Var2;
                ysiVar = new ysi(lr1Var.a, lr1Var.b);
            }
        }
        if (!z && !(vq1Var instanceof nq1) && !(vq1Var instanceof sq1) && !(vq1Var instanceof uq1) && !(vq1Var instanceof lq1)) {
            if (!(vq1Var instanceof qq1)) {
                qp3.c();
                throw null;
            }
            mr1 mr1Var3 = ((qq1) vq1Var).a;
            if (!(mr1Var3 instanceof yq1) && !(mr1Var3 instanceof br1) && !(mr1Var3 instanceof hr1) && !(mr1Var3 instanceof ir1) && !(mr1Var3 instanceof lr1)) {
                if (!(mr1Var3 instanceof er1)) {
                    qp3.c();
                    throw null;
                }
                er1Var = (er1) mr1Var3;
            }
        }
        weVar.getClass();
        this.a = weVar;
        this.b = p14Var;
        this.c = ysiVar;
        this.d = er1Var;
    }

    public /* synthetic */ te(int i, we weVar, p14 p14Var, ysi ysiVar, er1 er1Var) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, qe.a.e());
            throw null;
        }
        this.a = weVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = p14Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = ysiVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = er1Var;
        }
    }
}
