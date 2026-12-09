package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class t32 extends u32 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater x = AtomicIntegerFieldUpdater.newUpdater(t32.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;
    public final rp1 v;
    public final boolean w;

    public /* synthetic */ t32(rp1 rp1Var, boolean z) {
        this(rp1Var, z, ip4.q, -3, hp1.q);
    }

    @Override // defpackage.u32, defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        int i = this.t;
        jc3 jc3Var = jc3.q;
        if (i == -3) {
            boolean z = this.w;
            if (z && x.getAndSet(this, 1) == 1) {
                ds.r("ReceiveChannel.consumeAsFlow can be collected just once");
                return null;
            }
            Object objL = nal.l(sg5Var, this.v, z, ja3Var);
            if (objL == jc3Var) {
                return objL;
            }
        } else {
            Object objA = super.a(sg5Var, ja3Var);
            if (objA == jc3Var) {
                return objA;
            }
        }
        return woi.a;
    }

    @Override // defpackage.u32
    public final String d() {
        return "channel=" + this.v;
    }

    @Override // defpackage.u32
    public final Object e(vsb vsbVar, ja3 ja3Var) {
        Object objL = nal.l(new x8e(vsbVar), this.v, this.w, ja3Var);
        return objL == jc3.q ? objL : woi.a;
    }

    @Override // defpackage.u32
    public final u32 f(yb3 yb3Var, int i, hp1 hp1Var) {
        return new t32(this.v, this.w, yb3Var, i, hp1Var);
    }

    @Override // defpackage.u32
    public final rg5 g() {
        return new t32(this.v, this.w);
    }

    @Override // defpackage.u32
    public final s32 h(hc3 hc3Var) {
        if (!this.w || x.getAndSet(this, 1) != 1) {
            return this.t == -3 ? this.v : super.h(hc3Var);
        }
        ds.r("ReceiveChannel.consumeAsFlow can be collected just once");
        return null;
    }

    public t32(rp1 rp1Var, boolean z, yb3 yb3Var, int i, hp1 hp1Var) {
        super(yb3Var, i, hp1Var);
        this.v = rp1Var;
        this.w = z;
    }
}
