package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jcc {
    public static final qpb h = new qpb("progress_movie_tab_order");
    public static final qpb i = new qpb("progress_show_tab_order");
    public static final qpb j = new qpb("progress_anime_tab_order");
    public static final qpb k = new qpb("progress_movie_tab_disabled");
    public static final qpb l = new qpb("progress_show_tab_disabled");
    public static final qpb m = new qpb("progress_anime_tab_disabled");
    public final eo3 a;
    public final oyc b;
    public final oyc c;
    public final oyc d;
    public final oyc e;
    public final oyc f;
    public final oyc g;

    public jcc(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        yj yjVar = new yj(eo3Var.b(), (byte) 15);
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        rg5 rg5VarK = qgl.K(yjVar, gx3Var);
        jy1 jy1Var = nqe.a;
        this.b = rn3.W(rg5VarK, hc3Var, jy1Var, null);
        this.c = rn3.W(qgl.K(new yj(eo3Var.b(), (byte) 16), gx3Var), hc3Var, jy1Var, null);
        this.d = rn3.W(qgl.K(new yj(eo3Var.b(), (byte) 17), gx3Var), hc3Var, jy1Var, null);
        this.e = rn3.W(qgl.K(new yj(eo3Var.b(), (byte) 18), gx3Var), hc3Var, jy1Var, null);
        this.f = rn3.W(qgl.K(new yj(eo3Var.b(), (byte) 19), gx3Var), hc3Var, jy1Var, null);
        this.g = rn3.W(qgl.K(new yj(eo3Var.b(), (byte) 20), gx3Var), hc3Var, jy1Var, null);
    }

    public final oyc a() {
        return this.g;
    }

    public final oyc b() {
        return this.d;
    }

    public final oyc c() {
        return this.e;
    }

    public final oyc d() {
        return this.b;
    }

    public final oyc e() {
        return this.f;
    }

    public final oyc f() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(la3 la3Var) {
        nbc nbcVar;
        if (la3Var instanceof nbc) {
            nbcVar = (nbc) la3Var;
            int i2 = nbcVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nbcVar.x = i2 - Integer.MIN_VALUE;
            } else {
                nbcVar = new nbc(this, la3Var);
            }
        } else {
            nbcVar = new nbc(this, la3Var);
        }
        Object obj = nbcVar.v;
        int i3 = nbcVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fv9 fv9Var = new fv9(2, ja3Var, (byte) 9);
            nbcVar.x = 1;
            Object objE = jn4.E(this.a, fv9Var, nbcVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(la3 la3Var) {
        obc obcVar;
        if (la3Var instanceof obc) {
            obcVar = (obc) la3Var;
            int i2 = obcVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                obcVar.x = i2 - Integer.MIN_VALUE;
            } else {
                obcVar = new obc(this, la3Var);
            }
        } else {
            obcVar = new obc(this, la3Var);
        }
        Object obj = obcVar.v;
        int i3 = obcVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fv9 fv9Var = new fv9(2, ja3Var, (byte) 10);
            obcVar.x = 1;
            Object objE = jn4.E(this.a, fv9Var, obcVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(la3 la3Var) {
        pbc pbcVar;
        if (la3Var instanceof pbc) {
            pbcVar = (pbc) la3Var;
            int i2 = pbcVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pbcVar.x = i2 - Integer.MIN_VALUE;
            } else {
                pbcVar = new pbc(this, la3Var);
            }
        } else {
            pbcVar = new pbc(this, la3Var);
        }
        Object obj = pbcVar.v;
        int i3 = pbcVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fv9 fv9Var = new fv9(2, ja3Var, (byte) 11);
            pbcVar.x = 1;
            Object objE = jn4.E(this.a, fv9Var, pbcVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, la3 la3Var) {
        qbc qbcVar;
        if (la3Var instanceof qbc) {
            qbcVar = (qbc) la3Var;
            int i2 = qbcVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qbcVar.x = i2 - Integer.MIN_VALUE;
            } else {
                qbcVar = new qbc(this, la3Var);
            }
        } else {
            qbcVar = new qbc(this, la3Var);
        }
        Object obj = qbcVar.v;
        int i3 = qbcVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            rbc rbcVar = new rbc(str, ja3Var, (byte) 0);
            qbcVar.x = 1;
            Object objE = jn4.E(this.a, rbcVar, qbcVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, la3 la3Var) {
        sbc sbcVar;
        if (la3Var instanceof sbc) {
            sbcVar = (sbc) la3Var;
            int i2 = sbcVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sbcVar.x = i2 - Integer.MIN_VALUE;
            } else {
                sbcVar = new sbc(this, la3Var);
            }
        } else {
            sbcVar = new sbc(this, la3Var);
        }
        Object obj = sbcVar.v;
        int i3 = sbcVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i3 == 0) {
            d26.N(obj);
            rbc rbcVar = new rbc(str, ja3Var, b);
            sbcVar.x = 1;
            Object objE = jn4.E(this.a, rbcVar, sbcVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(String str, la3 la3Var) {
        tbc tbcVar;
        if (la3Var instanceof tbc) {
            tbcVar = (tbc) la3Var;
            int i2 = tbcVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tbcVar.x = i2 - Integer.MIN_VALUE;
            } else {
                tbcVar = new tbc(this, la3Var);
            }
        } else {
            tbcVar = new tbc(this, la3Var);
        }
        Object obj = tbcVar.v;
        int i3 = tbcVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            rbc rbcVar = new rbc(str, ja3Var, (byte) 2);
            tbcVar.x = 1;
            Object objE = jn4.E(this.a, rbcVar, tbcVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(String str, la3 la3Var) {
        ubc ubcVar;
        if (la3Var instanceof ubc) {
            ubcVar = (ubc) la3Var;
            int i2 = ubcVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ubcVar.x = i2 - Integer.MIN_VALUE;
            } else {
                ubcVar = new ubc(this, la3Var);
            }
        } else {
            ubcVar = new ubc(this, la3Var);
        }
        Object obj = ubcVar.v;
        int i3 = ubcVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            rbc rbcVar = new rbc(str, ja3Var, (byte) 3);
            ubcVar.x = 1;
            Object objE = jn4.E(this.a, rbcVar, ubcVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(String str, la3 la3Var) {
        vbc vbcVar;
        if (la3Var instanceof vbc) {
            vbcVar = (vbc) la3Var;
            int i2 = vbcVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vbcVar.x = i2 - Integer.MIN_VALUE;
            } else {
                vbcVar = new vbc(this, la3Var);
            }
        } else {
            vbcVar = new vbc(this, la3Var);
        }
        Object obj = vbcVar.v;
        int i3 = vbcVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            rbc rbcVar = new rbc(str, ja3Var, (byte) 4);
            vbcVar.x = 1;
            Object objE = jn4.E(this.a, rbcVar, vbcVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, la3 la3Var) {
        wbc wbcVar;
        if (la3Var instanceof wbc) {
            wbcVar = (wbc) la3Var;
            int i2 = wbcVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wbcVar.x = i2 - Integer.MIN_VALUE;
            } else {
                wbcVar = new wbc(this, la3Var);
            }
        } else {
            wbcVar = new wbc(this, la3Var);
        }
        Object obj = wbcVar.v;
        int i3 = wbcVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            rbc rbcVar = new rbc(str, ja3Var, (byte) 5);
            wbcVar.x = 1;
            Object objE = jn4.E(this.a, rbcVar, wbcVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
