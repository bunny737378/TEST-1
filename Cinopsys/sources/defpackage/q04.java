package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class q04 implements Iterator, zc7 {
    public int q = -1;
    public int t;
    public int u;
    public u47 v;
    public int w;
    public final /* synthetic */ r04 x;

    public q04(r04 r04Var) {
        this.x = r04Var;
        int iU = zsk.u(0, 0, r04Var.a.length());
        this.t = iU;
        this.u = iU;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    public final void a() {
        k3b k3bVar;
        r04 r04Var = this.x;
        CharSequence charSequence = r04Var.a;
        int i = this.u;
        if (i < 0) {
            this.q = 0;
            this.v = null;
            return;
        }
        int i2 = r04Var.b;
        if (i2 > 0) {
            int i3 = this.w + 1;
            this.w = i3;
            if (i3 >= i2) {
                this.v = new u47(this.t, xcg.Q0(charSequence), 1);
                this.u = -1;
            } else if (i > charSequence.length() && (k3bVar = (k3b) r04Var.c.p(charSequence, Integer.valueOf(this.u))) != null) {
                int iIntValue = ((Number) k3bVar.q).intValue();
                int iIntValue2 = ((Number) k3bVar.t).intValue();
                this.v = zsk.b0(this.t, iIntValue);
                int i4 = iIntValue + iIntValue2;
                this.t = i4;
                this.u = i4 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.v = new u47(this.t, xcg.Q0(charSequence), 1);
                this.u = -1;
            }
        } else if (i > charSequence.length()) {
            this.v = new u47(this.t, xcg.Q0(charSequence), 1);
            this.u = -1;
        } else {
            int iIntValue3 = ((Number) k3bVar.q).intValue();
            int iIntValue4 = ((Number) k3bVar.t).intValue();
            this.v = zsk.b0(this.t, iIntValue3);
            int i5 = iIntValue3 + iIntValue4;
            this.t = i5;
            this.u = i5 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.q = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.q == -1) {
            a();
        }
        return this.q == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.q == -1) {
            a();
        }
        if (this.q == 0) {
            w46.b();
            return null;
        }
        u47 u47Var = this.v;
        u47Var.getClass();
        this.v = null;
        this.q = -1;
        return u47Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
