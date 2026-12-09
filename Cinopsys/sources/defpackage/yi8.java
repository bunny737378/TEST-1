package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class yi8 {
    public int q;
    public int t;
    public int u;
    public Object v;

    public yi8() {
        if (okb.t == null) {
            okb.t = new okb((byte) 29);
        }
    }

    public final int a(int i) {
        if (i < this.u) {
            return ((ByteBuffer) this.v).getShort(this.t + i);
        }
        return 0;
    }

    public final void b() {
        if (((zi8) this.v).z == this.u) {
            return;
        }
        ds.f();
    }

    public final void c() {
        while (true) {
            int i = this.q;
            zi8 zi8Var = (zi8) this.v;
            if (i >= zi8Var.x || zi8Var.u[i] >= 0) {
                return;
            } else {
                this.q = i + 1;
            }
        }
    }

    public final boolean hasNext() {
        return this.q < ((zi8) this.v).x;
    }

    public final void remove() {
        zi8 zi8Var = (zi8) this.v;
        b();
        if (this.t == -1) {
            ds.r("Call next() before removing element from the iterator.");
            return;
        }
        zi8Var.c();
        zi8Var.n(this.t);
        this.t = -1;
        this.u = zi8Var.z;
    }
}
