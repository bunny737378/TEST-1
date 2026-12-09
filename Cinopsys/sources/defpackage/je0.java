package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class je0 extends r2 {
    public static final Object[] v = new Object[0];
    public int q;
    public Object[] t;
    public int u;

    public je0(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = v;
        } else {
            if (i <= 0) {
                ds.i(bjb.C(i, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i];
        }
        this.t = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        int i2 = this.u;
        if (i < 0 || i > i2) {
            ds.l(bjb.i(i, i2, "index: ", ", size: "));
            return;
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        t();
        l(this.u + 1);
        int iS = s(this.q + i);
        int i3 = this.u;
        if (i < ((i3 + 1) >> 1)) {
            if (iS == 0) {
                Object[] objArr = this.t;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = iS - 1;
            }
            int length2 = this.q;
            if (length2 == 0) {
                Object[] objArr2 = this.t;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i4 = length2 - 1;
            int i5 = this.q;
            Object[] objArr3 = this.t;
            if (length >= i5) {
                objArr3[i4] = objArr3[i5];
                ze0.z0(i5, i5 + 1, length + 1, objArr3, objArr3);
            } else {
                ze0.z0(i5 - 1, i5, objArr3.length, objArr3, objArr3);
                Object[] objArr4 = this.t;
                objArr4[objArr4.length - 1] = objArr4[0];
                ze0.z0(0, 1, length + 1, objArr4, objArr4);
            }
            this.t[length] = obj;
            this.q = i4;
        } else {
            int iS2 = s(i3 + this.q);
            Object[] objArr5 = this.t;
            if (iS < iS2) {
                ze0.z0(iS + 1, iS, iS2, objArr5, objArr5);
            } else {
                ze0.z0(1, 0, iS2, objArr5, objArr5);
                Object[] objArr6 = this.t;
                objArr6[0] = objArr6[objArr6.length - 1];
                ze0.z0(iS + 1, iS, objArr6.length - 1, objArr6, objArr6);
            }
            this.t[iS] = obj;
        }
        this.u++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.u;
        if (i < 0 || i > i2) {
            ds.l(bjb.i(i, i2, "index: ", ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.u) {
            return addAll(collection);
        }
        t();
        l(collection.size() + this.u);
        int iS = s(this.u + this.q);
        int iS2 = s(this.q + i);
        int size = collection.size();
        if (i >= ((this.u + 1) >> 1)) {
            int i3 = iS2 + size;
            Object[] objArr = this.t;
            if (iS2 < iS) {
                int i4 = size + iS;
                if (i4 <= objArr.length) {
                    ze0.z0(i3, iS2, iS, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    ze0.z0(i3 - objArr.length, iS2, iS, objArr, objArr);
                } else {
                    int length = iS - (i4 - objArr.length);
                    ze0.z0(0, length, iS, objArr, objArr);
                    Object[] objArr2 = this.t;
                    ze0.z0(i3, iS2, length, objArr2, objArr2);
                }
            } else {
                ze0.z0(size, 0, iS, objArr, objArr);
                Object[] objArr3 = this.t;
                if (i3 >= objArr3.length) {
                    ze0.z0(i3 - objArr3.length, iS2, objArr3.length, objArr3, objArr3);
                } else {
                    ze0.z0(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.t;
                    ze0.z0(i3, iS2, objArr4.length - size, objArr4, objArr4);
                }
            }
            f(iS2, collection);
            return true;
        }
        int i5 = this.q;
        int length2 = i5 - size;
        Object[] objArr5 = this.t;
        if (iS2 < i5) {
            ze0.z0(length2, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.t;
            if (size >= iS2) {
                ze0.z0(objArr6.length - size, 0, iS2, objArr6, objArr6);
            } else {
                ze0.z0(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.t;
                ze0.z0(0, size, iS2, objArr7, objArr7);
            }
        } else if (length2 >= 0) {
            ze0.z0(length2, i5, iS2, objArr5, objArr5);
        } else {
            length2 += objArr5.length;
            int i6 = iS2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                ze0.z0(length2, i5, iS2, objArr5, objArr5);
            } else {
                ze0.z0(length2, i5, i5 + length3, objArr5, objArr5);
                Object[] objArr8 = this.t;
                ze0.z0(0, this.q + length3, iS2, objArr8, objArr8);
            }
        }
        this.q = length2;
        f(q(iS2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        t();
        l(this.u + 1);
        int length = this.q;
        if (length == 0) {
            Object[] objArr = this.t;
            objArr.getClass();
            length = objArr.length;
        }
        int i = length - 1;
        this.q = i;
        this.t[i] = obj;
        this.u++;
    }

    public final void addLast(Object obj) {
        t();
        l(b() + 1);
        this.t[s(b() + this.q)] = obj;
        this.u = b() + 1;
    }

    @Override // defpackage.r2
    public final int b() {
        return this.u;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            t();
            r(this.q, s(b() + this.q));
        }
        this.q = 0;
        this.u = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.r2
    public final Object d(int i) {
        int i2 = this.u;
        if (i < 0 || i >= i2) {
            ds.l(bjb.i(i, i2, "index: ", ", size: "));
            return null;
        }
        if (i == b() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        t();
        int iS = s(this.q + i);
        Object[] objArr = this.t;
        Object obj = objArr[iS];
        int i3 = this.u >> 1;
        int i4 = this.q;
        if (i < i3) {
            if (iS >= i4) {
                ze0.z0(i4 + 1, i4, iS, objArr, objArr);
            } else {
                ze0.z0(1, 0, iS, objArr, objArr);
                Object[] objArr2 = this.t;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.q;
                ze0.z0(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.t;
            int i6 = this.q;
            objArr3[i6] = null;
            this.q = o(i6);
        } else {
            int iS2 = s((b() - 1) + i4);
            Object[] objArr4 = this.t;
            int i7 = iS + 1;
            if (iS <= iS2) {
                ze0.z0(iS, i7, iS2 + 1, objArr4, objArr4);
            } else {
                ze0.z0(iS, i7, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.t;
                objArr5[objArr5.length - 1] = objArr5[0];
                ze0.z0(0, 1, iS2 + 1, objArr5, objArr5);
            }
            this.t[iS2] = null;
        }
        this.u--;
        return obj;
    }

    public final void f(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.t.length;
        while (i < length && it.hasNext()) {
            this.t[i] = it.next();
            i++;
        }
        int i2 = this.q;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.t[i3] = it.next();
        }
        this.u = collection.size() + this.u;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.t[this.q];
        }
        vbd.m("ArrayDeque is empty.");
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iB = b();
        if (i >= 0 && i < iB) {
            return this.t[s(this.q + i)];
        }
        ds.l(bjb.i(i, iB, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iS = s(b() + this.q);
        int length = this.q;
        if (length < iS) {
            while (length < iS) {
                if (e77.i(obj, this.t[length])) {
                    i = this.q;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.q) < iS) {
            return -1;
        }
        int length2 = this.t.length;
        while (length < length2) {
            if (e77.i(obj, this.t[length])) {
                i = this.q;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iS; i2++) {
            if (e77.i(obj, this.t[i2])) {
                length = i2 + this.t.length;
                i = this.q;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return b() == 0;
    }

    public final void l(int i) {
        if (i < 0) {
            ds.r("Deque is too big.");
            return;
        }
        Object[] objArr = this.t;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == v) {
            if (i < 10) {
                i = 10;
            }
            this.t = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        ze0.z0(0, this.q, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.t;
        int length2 = objArr3.length;
        int i3 = this.q;
        ze0.z0(length2 - i3, 0, i3, objArr3, objArr2);
        this.q = 0;
        this.t = objArr2;
    }

    public final Object last() {
        if (isEmpty()) {
            vbd.m("ArrayDeque is empty.");
            return null;
        }
        return this.t[s((size() - 1) + this.q)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i;
        int iS = s(this.u + this.q);
        int i2 = this.q;
        if (i2 < iS) {
            length = iS - 1;
            if (i2 <= length) {
                while (!e77.i(obj, this.t[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.q;
                return length - i;
            }
            return -1;
        }
        if (!isEmpty() && this.q >= iS) {
            do {
                iS--;
                objArr = this.t;
                if (-1 >= iS) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i3 = this.q;
                    if (i3 <= length) {
                        while (!e77.i(obj, this.t[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.q;
                    }
                }
                return length - i;
            } while (!e77.i(obj, objArr[iS]));
            length = iS + this.t.length;
            i = this.q;
            return length - i;
        }
        return -1;
    }

    public final Object m() {
        if (isEmpty()) {
            return null;
        }
        return this.t[this.q];
    }

    public final int o(int i) {
        Object[] objArr = this.t;
        objArr.getClass();
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final Object p() {
        if (isEmpty()) {
            return null;
        }
        return this.t[s((size() - 1) + this.q)];
    }

    public final int q(int i) {
        return i < 0 ? i + this.t.length : i;
    }

    public final void r(int i, int i2) {
        Object[] objArr = this.t;
        if (i < i2) {
            ze0.H0(i, i2, null, objArr);
        } else {
            ze0.H0(i, objArr.length, null, objArr);
            ze0.H0(0, i2, null, this.t);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        d(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iS;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.t.length != 0) {
            int iS2 = s(b() + this.q);
            int i = this.q;
            if (i < iS2) {
                iS = i;
                while (true) {
                    objArr = this.t;
                    if (i >= iS2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.t[iS] = obj;
                        iS++;
                    }
                    i++;
                }
                ze0.H0(iS, iS2, null, objArr);
            } else {
                int length = this.t.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.t;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.t[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iS = s(i2);
                for (int i3 = 0; i3 < iS2; i3++) {
                    Object[] objArr3 = this.t;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.t[iS] = obj3;
                        iS = o(iS);
                    }
                }
                z = z2;
            }
            if (z) {
                t();
                this.u = q(iS - this.q);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            vbd.m("ArrayDeque is empty.");
            return null;
        }
        t();
        Object[] objArr = this.t;
        int i = this.q;
        Object obj = objArr[i];
        objArr[i] = null;
        this.q = o(i);
        this.u = b() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            vbd.m("ArrayDeque is empty.");
            return null;
        }
        t();
        int iS = s((size() - 1) + this.q);
        Object[] objArr = this.t;
        Object obj = objArr[iS];
        objArr[iS] = null;
        this.u = b() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        e9e.h(i, i2, this.u);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.u) {
            clear();
            return;
        }
        if (i3 == 1) {
            d(i);
            return;
        }
        t();
        int i4 = this.u - i2;
        int i5 = this.q;
        if (i < i4) {
            int iS = s((i - 1) + i5);
            int iS2 = s(this.q + (i2 - 1));
            while (i > 0) {
                int i6 = iS + 1;
                int iMin = Math.min(i, Math.min(i6, iS2 + 1));
                Object[] objArr = this.t;
                int i7 = iS2 - iMin;
                int i8 = iS - iMin;
                ze0.z0(i7 + 1, i8 + 1, i6, objArr, objArr);
                iS = q(i8);
                iS2 = q(i7);
                i -= iMin;
            }
            int iS3 = s(this.q + i3);
            r(this.q, iS3);
            this.q = iS3;
        } else {
            int iS4 = s(i5 + i2);
            int iS5 = s(this.q + i);
            int i9 = this.u;
            while (true) {
                i9 -= i2;
                if (i9 <= 0) {
                    break;
                }
                Object[] objArr2 = this.t;
                i2 = Math.min(i9, Math.min(objArr2.length - iS4, objArr2.length - iS5));
                Object[] objArr3 = this.t;
                int i10 = iS4 + i2;
                ze0.z0(iS5, iS4, i10, objArr3, objArr3);
                iS4 = s(i10);
                iS5 = s(iS5 + i2);
            }
            int iS6 = s(this.u + this.q);
            r(q(iS6 - i3), iS6);
        }
        this.u -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iS;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.t.length != 0) {
            int iS2 = s(b() + this.q);
            int i = this.q;
            if (i < iS2) {
                iS = i;
                while (true) {
                    objArr = this.t;
                    if (i >= iS2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.t[iS] = obj;
                        iS++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                ze0.H0(iS, iS2, null, objArr);
            } else {
                int length = this.t.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.t;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.t[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iS = s(i2);
                for (int i3 = 0; i3 < iS2; i3++) {
                    Object[] objArr3 = this.t;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.t[iS] = obj3;
                        iS = o(iS);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                t();
                this.u = q(iS - this.q);
            }
        }
        return z;
    }

    public final int s(int i) {
        Object[] objArr = this.t;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iB = b();
        if (i < 0 || i >= iB) {
            ds.l(bjb.i(i, iB, "index: ", ", size: "));
            return null;
        }
        int iS = s(this.q + i);
        Object[] objArr = this.t;
        Object obj2 = objArr[iS];
        objArr[iS] = obj;
        return obj2;
    }

    public final void t() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.u;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iS = s(this.u + this.q);
        int i2 = this.q;
        if (i2 < iS) {
            ze0.D0(i2, iS, 2, this.t, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.t;
            ze0.z0(0, this.q, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.t;
            ze0.z0(objArr3.length - this.q, 0, iS, objArr3, objArr);
        }
        int i3 = this.u;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public final Object u() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public je0() {
        this.t = v;
    }

    public je0(Collection collection) {
        Object[] array = collection.toArray(new Object[0]);
        this.t = array;
        this.u = array.length;
        if (array.length == 0) {
            this.t = v;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        t();
        l(collection.size() + b());
        f(s(b() + this.q), collection);
        return true;
    }
}
