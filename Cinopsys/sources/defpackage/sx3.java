package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes3.dex */
public abstract class sx3 implements tka {
    public static final /* synthetic */ long w = gf0.a.objectFieldOffset(sx3.class.getDeclaredField("top"));
    public final int q;
    public final int t;
    private volatile /* synthetic */ long top;
    public final AtomicReferenceArray u;
    public final int[] v;

    public sx3(int i) {
        if (i <= 0) {
            ds.g(bjb.C(i, "capacity should be positive but it is "));
            throw null;
        }
        if (i > 536870911) {
            ds.g(bjb.C(i, "capacity should be less or equal to 536870911 but it is "));
            throw null;
        }
        this.top = 0L;
        int iHighestOneBit = Integer.highestOneBit((i << 2) - 1) << 1;
        this.q = iHighestOneBit;
        this.t = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        int i2 = iHighestOneBit + 1;
        this.u = new AtomicReferenceArray(i2);
        this.v = new int[i2];
    }

    @Override // defpackage.tka
    public final void U(Object obj) {
        sx3 sx3Var;
        obj.getClass();
        int iIdentityHashCode = ((System.identityHashCode(obj) * (-1640531527)) >>> this.t) + 1;
        int i = 0;
        while (i < 8) {
            AtomicReferenceArray atomicReferenceArray = this.u;
            while (true) {
                if (!atomicReferenceArray.compareAndSet(iIdentityHashCode, null, obj)) {
                    sx3Var = this;
                    if (atomicReferenceArray.get(iIdentityHashCode) != null) {
                        break;
                    } else {
                        this = sx3Var;
                    }
                } else {
                    if (iIdentityHashCode <= 0) {
                        ds.i("index should be positive");
                        return;
                    }
                    while (true) {
                        long j = this.top;
                        long j2 = ((((j >> 32) & 4294967295L) + 1) << 32) | ((long) iIdentityHashCode);
                        this.v[iIdentityHashCode] = (int) (4294967295L & j);
                        sx3 sx3Var2 = this;
                        if (gf0.a.compareAndSwapLong(sx3Var2, w, j, j2)) {
                            return;
                        } else {
                            this = sx3Var2;
                        }
                    }
                }
            }
            iIdentityHashCode--;
            if (iIdentityHashCode == 0) {
                iIdentityHashCode = sx3Var.q;
            }
            i++;
            this = sx3Var;
        }
    }

    @Override // defpackage.tka
    public final void a() {
        while (i() != null) {
        }
    }

    public Object g() {
        return new byte[4096];
    }

    public final Object i() {
        int i;
        sx3 sx3Var;
        while (true) {
            long j = this.top;
            if (j != 0) {
                long j2 = ((j >> 32) & 4294967295L) + 1;
                i = (int) (4294967295L & j);
                if (i != 0) {
                    sx3Var = this;
                    if (gf0.a.compareAndSwapLong(sx3Var, w, j, (j2 << 32) | ((long) this.v[i]))) {
                        break;
                    }
                    this = sx3Var;
                }
            }
            i = 0;
            sx3Var = this;
            break;
        }
        if (i == 0) {
            return null;
        }
        return sx3Var.u.getAndSet(i, null);
    }

    @Override // defpackage.tka
    public final Object q() {
        Object objI = i();
        return objI != null ? c(objI) : g();
    }

    public Object c(Object obj) {
        return obj;
    }
}
