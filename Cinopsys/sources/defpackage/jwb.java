package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jwb {
    public static final qpb d = new qpb("profile_section_order");
    public static final qpb e = new qpb("profile_section_disabled");
    public final eo3 a;
    public final oyc b;
    public final oyc c;

    public jwb(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        yj yjVar = new yj(eo3Var.b(), (byte) 13);
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        rg5 rg5VarK = qgl.K(yjVar, gx3Var);
        jy1 jy1Var = nqe.a;
        this.b = rn3.W(rg5VarK, hc3Var, jy1Var, null);
        this.c = rn3.W(qgl.K(new yj(eo3Var.b(), (byte) 14), gx3Var), hc3Var, jy1Var, null);
    }

    public final oyc a() {
        return this.c;
    }

    public final oyc b() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) {
        vvb vvbVar;
        if (la3Var instanceof vvb) {
            vvbVar = (vvb) la3Var;
            int i = vvbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vvbVar.x = i - Integer.MIN_VALUE;
            } else {
                vvbVar = new vvb(this, la3Var);
            }
        } else {
            vvbVar = new vvb(this, la3Var);
        }
        Object obj = vvbVar.v;
        int i2 = vvbVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fv9 fv9Var = new fv9(2, ja3Var, (byte) 8);
            vvbVar.x = 1;
            Object objE = jn4.E(this.a, fv9Var, vvbVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, String str2, la3 la3Var) {
        wvb wvbVar;
        if (la3Var instanceof wvb) {
            wvbVar = (wvb) la3Var;
            int i = wvbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wvbVar.x = i - Integer.MIN_VALUE;
            } else {
                wvbVar = new wvb(this, la3Var);
            }
        } else {
            wvbVar = new wvb(this, la3Var);
        }
        Object obj = wvbVar.v;
        int i2 = wvbVar.x;
        if (i2 == 0) {
            d26.N(obj);
            xvb xvbVar = new xvb(this, str, str2, null, (byte) 0);
            wvbVar.x = 1;
            Object objE = jn4.E(this.a, xvbVar, wvbVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, la3 la3Var) {
        yvb yvbVar;
        if (la3Var instanceof yvb) {
            yvbVar = (yvb) la3Var;
            int i = yvbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                yvbVar.x = i - Integer.MIN_VALUE;
            } else {
                yvbVar = new yvb(this, la3Var);
            }
        } else {
            yvbVar = new yvb(this, la3Var);
        }
        Object obj = yvbVar.v;
        int i2 = yvbVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var, (byte) 23);
            yvbVar.x = 1;
            Object objE = jn4.E(this.a, kb8Var, yvbVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, la3 la3Var) {
        zvb zvbVar;
        if (la3Var instanceof zvb) {
            zvbVar = (zvb) la3Var;
            int i = zvbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zvbVar.x = i - Integer.MIN_VALUE;
            } else {
                zvbVar = new zvb(this, la3Var);
            }
        } else {
            zvbVar = new zvb(this, la3Var);
        }
        Object obj = zvbVar.v;
        int i2 = zvbVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var, (byte) 24);
            zvbVar.x = 1;
            Object objE = jn4.E(this.a, kb8Var, zvbVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, String str2, la3 la3Var) {
        awb awbVar;
        if (la3Var instanceof awb) {
            awbVar = (awb) la3Var;
            int i = awbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                awbVar.x = i - Integer.MIN_VALUE;
            } else {
                awbVar = new awb(this, la3Var);
            }
        } else {
            awbVar = new awb(this, la3Var);
        }
        Object obj = awbVar.v;
        int i2 = awbVar.x;
        if (i2 == 0) {
            d26.N(obj);
            xvb xvbVar = new xvb(this, str, str2, null, (byte) 1);
            awbVar.x = 1;
            Object objE = jn4.E(this.a, xvbVar, awbVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(int i, int i2, la3 la3Var, String str) {
        bwb bwbVar;
        if (la3Var instanceof bwb) {
            bwbVar = (bwb) la3Var;
            int i3 = bwbVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bwbVar.x = i3 - Integer.MIN_VALUE;
            } else {
                bwbVar = new bwb(this, la3Var);
            }
        } else {
            bwbVar = new bwb(this, la3Var);
        }
        Object obj = bwbVar.v;
        int i4 = bwbVar.x;
        if (i4 == 0) {
            d26.N(obj);
            du4 du4Var = new du4(str, i, i2, (ja3) null, (byte) 16);
            bwbVar.x = 1;
            Object objE = jn4.E(this.a, du4Var, bwbVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, la3 la3Var) {
        cwb cwbVar;
        if (la3Var instanceof cwb) {
            cwbVar = (cwb) la3Var;
            int i = cwbVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                cwbVar.y = i - Integer.MIN_VALUE;
            } else {
                cwbVar = new cwb(this, la3Var);
            }
        } else {
            cwbVar = new cwb(this, la3Var);
        }
        Object objV = cwbVar.w;
        int i2 = cwbVar.y;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            cwbVar.v = str;
            cwbVar.y = 1;
            objV = bf3.v(rg5VarB, cwbVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = cwbVar.v;
            d26.N(objV);
        }
        return tb2.j((t3a) objV, bjb.p("see_all_sort_", str));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, la3 la3Var) {
        hwb hwbVar;
        if (la3Var instanceof hwb) {
            hwbVar = (hwb) la3Var;
            int i = hwbVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                hwbVar.y = i - Integer.MIN_VALUE;
            } else {
                hwbVar = new hwb(this, la3Var);
            }
        } else {
            hwbVar = new hwb(this, la3Var);
        }
        Object objV = hwbVar.w;
        int i2 = hwbVar.y;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            hwbVar.v = str;
            hwbVar.y = 1;
            objV = bf3.v(rg5VarB, hwbVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = hwbVar.v;
            d26.N(objV);
        }
        Integer num = (Integer) tb2.j((t3a) objV, bjb.p("streak_celebrated_", str));
        return new Integer(num != null ? num.intValue() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, la3 la3Var) {
        iwb iwbVar;
        if (la3Var instanceof iwb) {
            iwbVar = (iwb) la3Var;
            int i = iwbVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                iwbVar.y = i - Integer.MIN_VALUE;
            } else {
                iwbVar = new iwb(this, la3Var);
            }
        } else {
            iwbVar = new iwb(this, la3Var);
        }
        Object objV = iwbVar.w;
        int i2 = iwbVar.y;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            iwbVar.v = str;
            iwbVar.y = 1;
            objV = bf3.v(rg5VarB, iwbVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = iwbVar.v;
            d26.N(objV);
        }
        return tb2.j((t3a) objV, bjb.p("streak_seen_", str));
    }
}
