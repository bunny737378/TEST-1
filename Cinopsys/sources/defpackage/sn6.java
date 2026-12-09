package defpackage;

import java.io.Closeable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class sn6 implements hc3, Closeable {
    public final cvg q;
    public final cvg t;
    public static final /* synthetic */ long v = gf0.a.objectFieldOffset(sn6.class.getDeclaredField("closed"));
    public static final /* synthetic */ AtomicIntegerFieldUpdater u = AtomicIntegerFieldUpdater.newUpdater(sn6.class, "clientRefCount$internal");
    private volatile /* synthetic */ int closed = 0;
    public volatile /* synthetic */ int clientRefCount$internal = 0;

    public sn6() {
        final byte b = 0;
        this.q = new cvg(new et5(this) { // from class: rn6
            public final /* synthetic */ sn6 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                byte b2 = b;
                sn6 sn6Var = this.t;
                switch (b2) {
                    case 0:
                        ((lna) sn6Var).w.getClass();
                        ay3 ay3Var = xc4.a;
                        return gx3.u;
                    default:
                        return i53.G(new ufg(null), new ic3(ya6.w, (byte) 1)).O((ac3) sn6Var.q.getValue()).O(new dc3("ktor-okhttp-context"));
                }
            }
        });
        final byte b2 = 1;
        this.t = new cvg(new et5(this) { // from class: rn6
            public final /* synthetic */ sn6 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                byte b3 = b2;
                sn6 sn6Var = this.t;
                switch (b3) {
                    case 0:
                        ((lna) sn6Var).w.getClass();
                        ay3 ay3Var = xc4.a;
                        return gx3.u;
                    default:
                        return i53.G(new ufg(null), new ic3(ya6.w, (byte) 1)).O((ac3) sn6Var.q.getValue()).O(new dc3("ktor-okhttp-context"));
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ty2 ty2Var, la3 la3Var) {
        on6 on6Var;
        if (la3Var instanceof on6) {
            on6Var = (on6) la3Var;
            int i = on6Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                on6Var.y = i - Integer.MIN_VALUE;
            } else {
                on6Var = new on6(this, la3Var);
            }
        } else {
            on6Var = new on6(this, la3Var);
        }
        Object objO = on6Var.w;
        int i2 = on6Var.y;
        ja3 ja3Var = null;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objO);
            ufg ufgVar = (ufg) ty2Var.x;
            on6Var.v = ty2Var;
            on6Var.y = 1;
            dc3 dc3Var = vn6.a;
            w97 w97Var = new w97(ufgVar);
            objO = i().O(w97Var).O(vn6.a);
            yb3 yb3Var = on6Var.t;
            yb3Var.getClass();
            u97 u97Var = (u97) yb3Var.R(akd.H);
            if (u97Var != null) {
                w97Var.W(new uo1(u97Var.M(true, new uo1(w97Var, (byte) 9), true), (byte) 8));
            }
            if (objO != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objO);
                return objO;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ty2Var = on6Var.v;
        d26.N(objO);
        yb3 yb3Var2 = (yb3) objO;
        az3 az3VarC = i53.c(this, yb3Var2.O(new lf7(yb3Var2)), new vt((byte) 11, ja3Var, (Object) this, (Object) ty2Var), 2);
        on6Var.v = null;
        on6Var.y = 2;
        Object objC = az3VarC.C(on6Var);
        return objC == obj ? obj : objC;
    }

    public void close() {
        if (gf0.a.compareAndSwapInt(this, v, 0, 1)) {
            wb3 wb3VarR = i().R(akd.H);
            w97 w97Var = wb3VarR instanceof w97 ? (w97) wb3VarR : null;
            if (w97Var == null) {
                return;
            }
            w97Var.s0();
        }
    }

    @Override // defpackage.hc3
    public yb3 i() {
        return (yb3) this.t.getValue();
    }
}
