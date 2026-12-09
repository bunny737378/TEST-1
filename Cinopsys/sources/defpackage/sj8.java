package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public abstract class sj8 extends ReentrantLock {
    public final dk8 q;
    public volatile int t;
    public int u;
    public int v;
    public volatile AtomicReferenceArray w;
    public final AtomicInteger x = new AtomicInteger();

    public sj8(dk8 dk8Var, int i) {
        this.q = dk8Var;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(i);
        this.v = (atomicReferenceArray.length() * 3) / 4;
        this.w = atomicReferenceArray;
    }

    public final void a() {
        AtomicReferenceArray atomicReferenceArray = this.w;
        int length = atomicReferenceArray.length();
        if (length >= 1073741824) {
            return;
        }
        int i = this.t;
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(length << 1);
        this.v = (atomicReferenceArray2.length() * 3) / 4;
        int length2 = atomicReferenceArray2.length() - 1;
        for (int i2 = 0; i2 < length; i2++) {
            rj8 rj8VarA = (rj8) atomicReferenceArray.get(i2);
            if (rj8VarA != null) {
                rj8 rj8VarA2 = rj8VarA.a();
                int iB = rj8VarA.b() & length2;
                if (rj8VarA2 == null) {
                    atomicReferenceArray2.set(iB, rj8VarA);
                } else {
                    rj8 rj8Var = rj8VarA;
                    while (rj8VarA2 != null) {
                        int iB2 = rj8VarA2.b() & length2;
                        if (iB2 != iB) {
                            rj8Var = rj8VarA2;
                            iB = iB2;
                        }
                        rj8VarA2 = rj8VarA2.a();
                    }
                    atomicReferenceArray2.set(iB, rj8Var);
                    while (rj8VarA != rj8Var) {
                        int iB3 = rj8VarA.b() & length2;
                        rj8 rj8VarM = this.q.x.m(i(), rj8VarA, (rj8) atomicReferenceArray2.get(iB3));
                        if (rj8VarM != null) {
                            atomicReferenceArray2.set(iB3, rj8VarM);
                        } else {
                            i--;
                        }
                        rj8VarA = rj8VarA.a();
                    }
                }
            }
        }
        this.w = atomicReferenceArray2;
        this.t = i;
    }

    public final rj8 b(int i, Object obj) {
        if (this.t == 0) {
            return null;
        }
        AtomicReferenceArray atomicReferenceArray = this.w;
        for (rj8 rj8VarA = (rj8) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & i); rj8VarA != null; rj8VarA = rj8VarA.a()) {
            if (rj8VarA.b() == i) {
                Object key = rj8VarA.getKey();
                if (key == null) {
                    k();
                } else if (this.q.w.C(obj, key)) {
                    return rj8VarA;
                }
            }
        }
        return null;
    }

    public final void e() {
        if ((this.x.incrementAndGet() & 63) == 0) {
            h();
        }
    }

    public final Object f(int i, Object obj, Object obj2, boolean z) {
        lock();
        try {
            h();
            int i2 = this.t + 1;
            if (i2 > this.v) {
                a();
                i2 = this.t + 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.w;
            int length = (atomicReferenceArray.length() - 1) & i;
            rj8 rj8Var = (rj8) atomicReferenceArray.get(length);
            for (rj8 rj8VarA = rj8Var; rj8VarA != null; rj8VarA = rj8VarA.a()) {
                Object key = rj8VarA.getKey();
                if (rj8VarA.b() == i && key != null && this.q.w.C(obj, key)) {
                    nj8 nj8Var = nj8.q;
                    if (!z) {
                        this.u++;
                        j(rj8VarA, obj2);
                    }
                    return nj8Var;
                }
            }
            this.u++;
            rj8 rj8VarW = this.q.x.w(i(), obj, i, rj8Var);
            j(rj8VarW, obj2);
            atomicReferenceArray.set(length, rj8VarW);
            this.t = i2;
            return null;
        } finally {
            unlock();
        }
    }

    public final rj8 g(rj8 rj8Var, rj8 rj8Var2) {
        int i = this.t;
        rj8 rj8VarA = rj8Var2.a();
        while (rj8Var != rj8Var2) {
            rj8 rj8VarM = this.q.x.m(i(), rj8Var, rj8VarA);
            if (rj8VarM != null) {
                rj8VarA = rj8VarM;
            } else {
                i--;
            }
            rj8Var = rj8Var.a();
        }
        this.t = i;
        return rj8VarA;
    }

    public final void h() {
        if (tryLock()) {
            try {
                d();
                this.x.set(0);
            } finally {
                unlock();
            }
        }
    }

    public final void j(rj8 rj8Var, Object obj) {
        g gVar = this.q.x;
        sj8 sj8VarI = i();
        switch (gVar.q) {
            case 21:
                break;
            default:
                break;
        }
    }

    public final void k() {
        if (tryLock()) {
            try {
                d();
            } finally {
                unlock();
            }
        }
    }

    public void c() {
    }

    public void d() {
    }

    public sj8 i() {
        return this;
    }
}
