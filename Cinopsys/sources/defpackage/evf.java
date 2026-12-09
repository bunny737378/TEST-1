package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class evf extends w2 {
    public static final evf t = new evf(new Object[0]);
    public final Object[] q;

    public evf(Object[] objArr) {
        this.q = objArr;
        int length = objArr.length;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.q.length;
    }

    @Override // defpackage.w2
    public final w2 d(int i, Object obj) {
        Object[] objArr = this.q;
        bf3.i(i, objArr.length);
        if (i == objArr.length) {
            return f(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            ze0.D0(0, i, 6, objArr, objArr2);
            ze0.z0(i + 1, i, objArr.length, objArr, objArr2);
            objArr2[i] = obj;
            return new evf(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        ze0.z0(i + 1, i, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new keb(objArr.length + 1, 0, objArrCopyOf, objArr3);
    }

    @Override // defpackage.w2
    public final w2 f(Object obj) {
        Object[] objArr = this.q;
        if (objArr.length < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
            objArrCopyOf[objArr.length] = obj;
            return new evf(objArrCopyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new keb(objArr.length + 1, 0, objArr, objArr2);
    }

    @Override // java.util.List
    public final Object get(int i) {
        bf3.h(i, b());
        return this.q[i];
    }

    @Override // defpackage.j2, java.util.List
    public final int indexOf(Object obj) {
        return ze0.T0(this.q, obj);
    }

    @Override // defpackage.w2
    public final w2 l(Collection collection) {
        Object[] objArr = this.q;
        if (collection.size() + objArr.length > 32) {
            meb mebVarM = m();
            mebVarM.addAll(collection);
            return mebVarM.f();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new evf(objArrCopyOf);
    }

    @Override // defpackage.j2, java.util.List
    public final int lastIndexOf(Object obj) {
        return ze0.W0(this.q, obj);
    }

    @Override // defpackage.j2, java.util.List
    public final ListIterator listIterator(int i) {
        Object[] objArr = this.q;
        bf3.i(i, objArr.length);
        return new gp1(objArr, i, objArr.length);
    }

    @Override // defpackage.w2
    public final meb m() {
        return new meb(this, null, this.q, 0);
    }

    @Override // defpackage.w2
    public final w2 o(u2 u2Var) {
        Object[] objArr = this.q;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z = false;
        for (int i = 0; i < length2; i++) {
            Object obj = objArr[i];
            if (((Boolean) u2Var.j(obj)).booleanValue()) {
                if (!z) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    z = true;
                    length = i;
                }
            } else if (z) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? t : new evf(ze0.F0(objArrCopyOf, 0, length));
    }

    @Override // defpackage.w2
    public final w2 p(int i) {
        Object[] objArr = this.q;
        bf3.h(i, objArr.length);
        if (objArr.length == 1) {
            return t;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        ze0.z0(i, i + 1, objArr.length, objArr, objArrCopyOf);
        return new evf(objArrCopyOf);
    }

    @Override // defpackage.w2
    public final w2 q(int i, Object obj) {
        bf3.h(i, b());
        Object[] objArr = this.q;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = obj;
        return new evf(objArrCopyOf);
    }
}
