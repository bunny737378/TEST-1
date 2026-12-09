package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ac3 extends r0 implements wb3 {
    public static final zb3 t = new zb3(xe8.L, new xd2((byte) 13));

    public ac3() {
        super(xe8.L);
    }

    @Override // defpackage.r0, defpackage.yb3
    public final yb3 E(xb3 xb3Var) {
        xb3Var.getClass();
        if (xb3Var instanceof zb3) {
            zb3 zb3Var = (zb3) xb3Var;
            xb3 xb3Var2 = this.q;
            xb3Var2.getClass();
            if ((xb3Var2 != zb3Var && zb3Var.t != xb3Var2) || ((wb3) zb3Var.q.j(this)) == null) {
                return this;
            }
        } else if (xe8.L != xb3Var) {
            return this;
        }
        return ip4.q;
    }

    public void N(yb3 yb3Var, Runnable runnable) {
        oc4.b(this, yb3Var, runnable);
    }

    @Override // defpackage.r0, defpackage.yb3
    public final wb3 R(xb3 xb3Var) {
        wb3 wb3Var;
        xb3Var.getClass();
        if (xb3Var instanceof zb3) {
            zb3 zb3Var = (zb3) xb3Var;
            xb3 xb3Var2 = this.q;
            xb3Var2.getClass();
            if ((xb3Var2 == zb3Var || zb3Var.t == xb3Var2) && (wb3Var = (wb3) zb3Var.q.j(this)) != null) {
                return wb3Var;
            }
        } else if (xe8.L == xb3Var) {
            return this;
        }
        return null;
    }

    public boolean h0(yb3 yb3Var) {
        return !(this instanceof goi);
    }

    public ac3 i0(int i) {
        s06.s(i);
        return new hu7(this, i);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + bv3.x(this);
    }

    public void y(yb3 yb3Var, Runnable runnable) {
        yb3Var.getClass();
        runnable.getClass();
        mc3.v.y(yb3Var, runnable);
    }
}
