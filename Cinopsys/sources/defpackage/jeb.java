package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class jeb extends v2 {
    public final Object[] q;
    public final Object[] t;
    public final int u;
    public final int v;

    public jeb(int i, int i2, Object[] objArr, Object[] objArr2) {
        objArr.getClass();
        objArr2.getClass();
        this.q = objArr;
        this.t = objArr2;
        this.u = i;
        this.v = i2;
        if (b() > 32) {
            return;
        }
        throw new IllegalArgumentException(("Trie-based persistent vector should have at least 33 elements, got " + b()).toString());
    }

    @Override // defpackage.k0
    public final int b() {
        return this.u;
    }

    @Override // defpackage.v2
    public final leb f() {
        return new leb(this, this.q, this.t, this.v);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        int i2 = this.u;
        i53.g(i, i2);
        if (((i2 - 1) & (-32)) <= i) {
            objArr = this.t;
        } else {
            Object[] objArr2 = this.q;
            for (int i3 = this.v; i3 > 0; i3 -= 5) {
                Object[] objArr3 = objArr2[zsk.K(i, i3)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // defpackage.v2
    public final v2 l(gt5 gt5Var) {
        leb lebVar = new leb(this, this.q, this.t, this.v);
        lebVar.H(gt5Var);
        return lebVar.f();
    }

    @Override // defpackage.j2, java.util.List
    public final ListIterator listIterator(int i) {
        i53.h(i, this.u);
        return new neb(i, this.u, (this.v / 5) + 1, this.q, this.t);
    }
}
