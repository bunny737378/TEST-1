package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ycb implements Iterator, zc7 {
    public final gii[] q;
    public int t;
    public boolean u;

    public ycb(eii eiiVar, gii[] giiVarArr) {
        eiiVar.getClass();
        this.q = giiVarArr;
        this.u = true;
        gii giiVar = giiVarArr[0];
        Object[] objArr = eiiVar.d;
        int iBitCount = Integer.bitCount(eiiVar.a) << 1;
        giiVar.getClass();
        objArr.getClass();
        giiVar.q = objArr;
        giiVar.t = iBitCount;
        giiVar.u = 0;
        this.t = 0;
        a();
    }

    public final void a() {
        gii giiVar;
        int i;
        int i2 = this.t;
        gii[] giiVarArr = this.q;
        gii giiVar2 = giiVarArr[i2];
        if (giiVar2.u < giiVar2.t) {
            return;
        }
        while (-1 < i2) {
            int iB = b(i2);
            if (iB == -1 && (i = (giiVar = giiVarArr[i2]).u) < giiVar.q.length) {
                giiVar.u = i + 1;
                iB = b(i2);
            }
            if (iB != -1) {
                this.t = iB;
                return;
            }
            if (i2 > 0) {
                giiVarArr[i2 - 1].u++;
            }
            gii giiVar3 = giiVarArr[i2];
            Object[] objArr = eii.e.d;
            giiVar3.getClass();
            objArr.getClass();
            giiVar3.q = objArr;
            giiVar3.t = 0;
            giiVar3.u = 0;
            i2--;
        }
        this.u = false;
    }

    public final int b(int i) {
        gii[] giiVarArr = this.q;
        gii giiVar = giiVarArr[i];
        int i2 = giiVar.u;
        if (i2 < giiVar.t) {
            return i;
        }
        Object[] objArr = giiVar.q;
        if (i2 >= objArr.length) {
            return -1;
        }
        Object obj = objArr[i2];
        obj.getClass();
        eii eiiVar = (eii) obj;
        if (i == 6) {
            gii giiVar2 = giiVarArr[i + 1];
            Object[] objArr2 = eiiVar.d;
            int length = objArr2.length;
            giiVar2.getClass();
            giiVar2.q = objArr2;
            giiVar2.t = length;
            giiVar2.u = 0;
        } else {
            gii giiVar3 = giiVarArr[i + 1];
            Object[] objArr3 = eiiVar.d;
            int iBitCount = Integer.bitCount(eiiVar.a) << 1;
            giiVar3.getClass();
            objArr3.getClass();
            giiVar3.q = objArr3;
            giiVar3.t = iBitCount;
            giiVar3.u = 0;
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.u;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.u) {
            w46.b();
            return null;
        }
        Object next = this.q[this.t].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
