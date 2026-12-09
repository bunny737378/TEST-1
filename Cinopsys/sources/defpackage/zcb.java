package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class zcb implements Iterator, zc7 {
    public final hii[] q;
    public int t;
    public boolean u = true;

    public zcb(fii fiiVar, hii[] hiiVarArr) {
        this.q = hiiVarArr;
        hiiVarArr[0].a(fiiVar.d, Integer.bitCount(fiiVar.a) << 1, 0);
        this.t = 0;
        a();
    }

    public final void a() {
        int i = this.t;
        hii[] hiiVarArr = this.q;
        hii hiiVar = hiiVarArr[i];
        if (hiiVar.u < hiiVar.t) {
            return;
        }
        while (-1 < i) {
            int iB = b(i);
            if (iB == -1) {
                hii hiiVar2 = hiiVarArr[i];
                int i2 = hiiVar2.u;
                Object[] objArr = hiiVar2.q;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    hiiVar2.u = i2 + 1;
                    iB = b(i);
                }
            }
            if (iB != -1) {
                this.t = iB;
                return;
            }
            if (i > 0) {
                hii hiiVar3 = hiiVarArr[i - 1];
                int i3 = hiiVar3.u;
                int length2 = hiiVar3.q.length;
                hiiVar3.u = i3 + 1;
            }
            hiiVarArr[i].a(fii.e.d, 0, 0);
            i--;
        }
        this.u = false;
    }

    public final int b(int i) {
        hii[] hiiVarArr = this.q;
        hii hiiVar = hiiVarArr[i];
        int i2 = hiiVar.u;
        if (i2 < hiiVar.t) {
            return i;
        }
        Object[] objArr = hiiVar.q;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        fii fiiVar = (fii) obj;
        if (i == 6) {
            hii hiiVar2 = hiiVarArr[i + 1];
            Object[] objArr2 = fiiVar.d;
            hiiVar2.a(objArr2, objArr2.length, 0);
        } else {
            hiiVarArr[i + 1].a(fiiVar.d, Integer.bitCount(fiiVar.a) << 1, 0);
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
