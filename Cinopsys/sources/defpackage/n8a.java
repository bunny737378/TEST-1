package defpackage;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class n8a extends d4a {
    public final d4a o;
    public boolean p;

    public n8a(long j, wyf wyfVar, gt5 gt5Var, gt5 gt5Var2, d4a d4aVar) {
        super(j, wyfVar, gt5Var, gt5Var2);
        this.o = d4aVar;
        d4aVar.k();
    }

    @Override // defpackage.d4a, defpackage.syf
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // defpackage.d4a
    public final jn4 w() {
        n8a n8aVar;
        d4a d4aVar = this.o;
        if (d4aVar.m || d4aVar.c) {
            return new tyf(this);
        }
        z3a z3aVar = this.h;
        long j = this.b;
        HashMap mapM = z3aVar != null ? xyf.m(d4aVar.g(), this, this.o.d()) : null;
        Object obj = xyf.d;
        synchronized (obj) {
            xyf.v(this);
            if (z3aVar == null || z3aVar.d == 0) {
                n8aVar = this;
                n8aVar.a();
            } else {
                n8aVar = this;
                jn4 jn4VarZ = n8aVar.z(this.o.g(), z3aVar, mapM, this.o.d());
                if (!jn4VarZ.equals(uyf.r)) {
                    return jn4VarZ;
                }
                z3a z3aVarX = n8aVar.o.x();
                if (z3aVarX != null) {
                    z3aVarX.j(z3aVar);
                } else {
                    n8aVar.o.B(z3aVar);
                    n8aVar.h = null;
                }
            }
            if (e77.t(n8aVar.o.g(), j) < 0) {
                n8aVar.o.v();
            }
            d4a d4aVar2 = n8aVar.o;
            d4aVar2.r(d4aVar2.d().d(j).b(n8aVar.j));
            n8aVar.o.A(j);
            d4a d4aVar3 = n8aVar.o;
            int i = n8aVar.d;
            n8aVar.d = -1;
            if (i >= 0) {
                int[] iArr = d4aVar3.k;
                iArr.getClass();
                int length = iArr.length;
                int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                iArrCopyOf[length] = i;
                d4aVar3.k = iArrCopyOf;
            } else {
                d4aVar3.getClass();
            }
            d4a d4aVar4 = n8aVar.o;
            wyf wyfVar = n8aVar.j;
            d4aVar4.getClass();
            synchronized (obj) {
                d4aVar4.j = d4aVar4.j.l(wyfVar);
                d4a d4aVar5 = n8aVar.o;
                int[] iArr2 = n8aVar.k;
                d4aVar5.getClass();
                if (iArr2.length != 0) {
                    int[] iArr3 = d4aVar5.k;
                    if (iArr3.length != 0) {
                        int length2 = iArr3.length;
                        int length3 = iArr2.length;
                        int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                        System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                        iArr2 = iArrCopyOf2;
                    }
                    d4aVar5.k = iArr2;
                }
            }
            n8aVar.m = true;
            if (!n8aVar.p) {
                n8aVar.p = true;
                n8aVar.o.l();
            }
            return uyf.r;
        }
    }
}
