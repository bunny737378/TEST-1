package defpackage;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class yy implements xr9 {
    public final /* synthetic */ byte q;
    public final Object t;
    public final Object u;

    public yy(xr9 xr9Var) {
        this.q = (byte) 2;
        this.t = xr9Var;
        this.u = new bc4((byte) 3);
    }

    @Override // defpackage.yb3
    public final Object B(ut5 ut5Var, Object obj) {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return ut5Var.p(obj, this);
    }

    @Override // defpackage.yb3
    public final yb3 E(xb3 xb3Var) {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return i53.D(this, xb3Var);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    @Override // defpackage.xr9
    public final Object K(ja3 ja3Var, gt5 gt5Var) {
        o7b o7bVar;
        byte b = 0;
        switch (this.q) {
            case 0:
                vy vyVar = (vy) this.u;
                fy1 fy1Var = new fy1(1, ayc.J(ja3Var));
                fy1Var.w();
                xy xyVar = new xy(fy1Var, this, gt5Var);
                if (e77.i(vyVar.u, (Choreographer) this.t)) {
                    synchronized (vyVar.w) {
                        vyVar.y.add(xyVar);
                        if (!vyVar.B) {
                            vyVar.B = true;
                            vyVar.u.postFrameCallback(vyVar.C);
                        }
                        break;
                    }
                    fy1Var.y(new wy(vyVar, xyVar, b));
                } else {
                    ((Choreographer) this.t).postFrameCallback(xyVar);
                    fy1Var.y(new g6(this, xyVar, (byte) 6));
                }
                return fy1Var.t();
            case 1:
                fy1 fy1Var2 = new fy1(1, ayc.J(ja3Var));
                fy1Var2.w();
                bm2 bm2Var = (bm2) this.u;
                to1 to1Var = new to1();
                to1Var.a = fy1Var2;
                to1Var.b = gt5Var;
                fy1Var2.y(new uo1(bm2Var.c(to1Var, (et5) this.t), b));
                return fy1Var2.t();
            default:
                if (ja3Var instanceof o7b) {
                    o7bVar = (o7b) ja3Var;
                    int i = o7bVar.y;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        o7bVar.y = i - Integer.MIN_VALUE;
                    } else {
                        o7bVar = new o7b(this, ja3Var);
                    }
                } else {
                    o7bVar = new o7b(this, ja3Var);
                }
                Object obj = o7bVar.w;
                jc3 jc3Var = jc3.q;
                int i2 = o7bVar.y;
                if (i2 == 0) {
                    d26.N(obj);
                    bc4 bc4Var = (bc4) this.u;
                    o7bVar.v = gt5Var;
                    o7bVar.y = 1;
                    if (bc4Var.b(o7bVar) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gt5Var = o7bVar.v;
                d26.N(obj);
                xr9 xr9Var = (xr9) this.t;
                o7bVar.v = null;
                o7bVar.y = 2;
                Object objK = xr9Var.K(o7bVar, gt5Var);
                if (objK != jc3Var) {
                    return objK;
                }
                return jc3Var;
        }
    }

    @Override // defpackage.yb3
    public final yb3 O(yb3 yb3Var) {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return i53.G(this, yb3Var);
    }

    @Override // defpackage.yb3
    public final wb3 R(xb3 xb3Var) {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return i53.u(this, xb3Var);
    }

    public yy(Choreographer choreographer, vy vyVar) {
        this.q = (byte) 0;
        this.t = choreographer;
        this.u = vyVar;
    }

    public yy(et5 et5Var) {
        this.q = (byte) 1;
        this.t = et5Var;
        this.u = new bm2((byte) 3);
    }
}
