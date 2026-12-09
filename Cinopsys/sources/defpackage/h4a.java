package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class h4a implements RandomAccess {
    public Object[] q;
    public g4a t;
    public int u;

    public h4a(int i, Object[] objArr) {
        this.q = objArr;
        this.u = i;
    }

    public final void a(int i, Object obj) {
        int i2 = this.u + 1;
        if (this.q.length < i2) {
            p(i2);
        }
        Object[] objArr = this.q;
        int i3 = this.u;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.u++;
    }

    public final void b(Object obj) {
        int i = this.u + 1;
        if (this.q.length < i) {
            p(i);
        }
        Object[] objArr = this.q;
        int i2 = this.u;
        objArr[i2] = obj;
        this.u = i2 + 1;
    }

    public final void d(int i, h4a h4aVar) {
        int i2 = h4aVar.u;
        if (i2 == 0) {
            return;
        }
        int i3 = this.u + i2;
        if (this.q.length < i3) {
            p(i3);
        }
        Object[] objArr = this.q;
        int i4 = this.u;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
        }
        System.arraycopy(h4aVar.q, 0, objArr, i, i2);
        this.u += i2;
    }

    public final void e(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i2 = this.u + size;
        if (this.q.length < i2) {
            p(i2);
        }
        Object[] objArr = this.q;
        int i3 = this.u;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + size, i3 - i);
        }
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            objArr[i + i4] = list.get(i4);
        }
        this.u += size;
    }

    public final boolean f(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.u + size;
        if (this.q.length < i3) {
            p(i3);
        }
        Object[] objArr = this.q;
        int i4 = this.u;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                bn1.b0();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.u += size;
        return true;
    }

    public final List h() {
        g4a g4aVar = this.t;
        if (g4aVar != null) {
            return g4aVar;
        }
        g4a g4aVar2 = new g4a(this);
        this.t = g4aVar2;
        return g4aVar2;
    }

    public final void i() {
        Object[] objArr = this.q;
        int i = this.u;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.u = 0;
    }

    public final boolean j(Object obj) {
        int i = this.u - 1;
        if (i >= 0) {
            for (int i2 = 0; !e77.i(this.q[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final int k(Object obj) {
        Object[] objArr = this.q;
        int i = this.u;
        for (int i2 = 0; i2 < i; i2++) {
            if (e77.i(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final boolean l(Object obj) {
        int iK = k(obj);
        if (iK < 0) {
            return false;
        }
        m(iK);
        return true;
    }

    public final Object m(int i) {
        Object[] objArr = this.q;
        Object obj = objArr[i];
        int i2 = this.u;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.u - 1;
        this.u = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void o(int i, int i2) {
        if (i2 > i) {
            int i3 = this.u;
            if (i2 < i3) {
                Object[] objArr = this.q;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.u;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.q[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.u = i5;
        }
    }

    public final void p(int i) {
        Object[] objArr = this.q;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length << 1)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.q = objArr2;
    }
}
