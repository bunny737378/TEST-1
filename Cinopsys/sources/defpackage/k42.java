package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class k42 extends r5e {
    public final rp1 y;
    public final /* synthetic */ AtomicReferenceArray z;

    public k42(long j, k42 k42Var, rp1 rp1Var, int i) {
        super(j, k42Var, i);
        this.y = rp1Var;
        this.z = new AtomicReferenceArray(tp1.b << 1);
    }

    @Override // defpackage.r5e
    public final int g() {
        return tp1.b;
    }

    @Override // defpackage.r5e
    public final void h(int i, yb3 yb3Var) {
        rp1 rp1Var;
        int i2 = tp1.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        this.z.get(i << 1);
        while (true) {
            Object objL = l(i);
            boolean z2 = objL instanceof u0j;
            rp1Var = this.y;
            if (z2 || (objL instanceof v0j)) {
                if (k(i, objL, z ? tp1.j : tp1.k)) {
                    n(i, null);
                    m(i, !z);
                    if (z) {
                        rp1Var.getClass();
                        return;
                    }
                    return;
                }
            } else {
                if (objL == tp1.j || objL == tp1.k) {
                    break;
                }
                if (objL != tp1.g && objL != tp1.f) {
                    if (objL == tp1.i || objL == tp1.d || objL == tp1.l) {
                        return;
                    }
                    qp3.i("unexpected state: ", objL);
                    return;
                }
            }
        }
        n(i, null);
        if (z) {
            rp1Var.getClass();
        }
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i << 1) + 1;
        do {
            atomicReferenceArray = this.z;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.z.get((i << 1) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            rp1 rp1Var = this.y;
            rp1Var.getClass();
            rp1Var.P((this.v * ((long) tp1.b)) + ((long) i));
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.z.set(i << 1, obj);
    }

    public final void o(int i, mu5 mu5Var) {
        this.z.set((i << 1) + 1, mu5Var);
    }
}
