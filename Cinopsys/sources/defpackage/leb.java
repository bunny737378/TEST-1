package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class leb extends r2 implements rdb {
    public int q;
    public v2 t;
    public hi2 u;
    public Object[] v;
    public Object[] w;
    public int x;

    public leb(v2 v2Var, Object[] objArr, Object[] objArr2, int i) {
        objArr2.getClass();
        this.q = i;
        this.t = v2Var;
        this.u = new hi2((byte) 19);
        this.v = objArr;
        this.w = objArr2;
        this.x = v2Var.b();
    }

    public static void l(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final Object[] A(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            ds.r("Check failed.");
            return null;
        }
        if (i2 < 0) {
            ds.r("Check failed.");
            return null;
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrT = t(objArr);
        int iK = zsk.K(i, i2);
        int i3 = i2 - 5;
        objArrT[iK] = A((Object[]) objArrT[iK], i, i3, it);
        while (true) {
            iK++;
            if (iK >= 32 || !it.hasNext()) {
                break;
            }
            objArrT[iK] = A((Object[]) objArrT[iK], 0, i3, it);
        }
        return objArrT;
    }

    public final Object[] B(Object[] objArr, int i, Object[][] objArr2) {
        g2 g2Var = new g2(objArr2);
        int i2 = i >> 5;
        int i3 = this.q;
        Object[] objArrA = i2 < (1 << i3) ? A(objArr, i, i3, g2Var) : t(objArr);
        while (g2Var.hasNext()) {
            this.q += 5;
            objArrA = w(objArrA);
            int i4 = this.q;
            A(objArrA, 1 << i4, i4, g2Var);
        }
        return objArrA;
    }

    public final void C(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.x >> 5;
        int i2 = this.q;
        if (i > (1 << i2)) {
            M(D(this.q + 5, w(objArr), objArr2));
            N(objArr3);
            this.q += 5;
            this.x++;
            return;
        }
        if (objArr == null) {
            M(objArr2);
            N(objArr3);
            this.x++;
        } else {
            M(D(i2, objArr, objArr2));
            N(objArr3);
            this.x++;
        }
    }

    public final Object[] D(int i, Object[] objArr, Object[] objArr2) {
        int iK = zsk.K(b() - 1, i);
        Object[] objArrT = t(objArr);
        if (i == 5) {
            objArrT[iK] = objArr2;
            return objArrT;
        }
        objArrT[iK] = D(i - 5, (Object[]) objArrT[iK], objArr2);
        return objArrT;
    }

    public final int E(gt5 gt5Var, Object[] objArr, int i, int i2, jka jkaVar, ArrayList arrayList, ArrayList arrayList2) {
        if (r(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = jkaVar.q;
        obj.getClass();
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrV = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj2 = objArr[i3];
            if (!((Boolean) gt5Var.j(obj2)).booleanValue()) {
                if (i2 == 32) {
                    objArrV = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : v();
                    i2 = 0;
                }
                objArrV[i2] = obj2;
                i2++;
            }
        }
        jkaVar.q = objArrV;
        if (objArr2 != objArrV) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int F(gt5 gt5Var, Object[] objArr, int i, jka jkaVar) {
        Object[] objArrT = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (((Boolean) gt5Var.j(obj)).booleanValue()) {
                if (!z) {
                    objArrT = t(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrT[i2] = obj;
                i2++;
            }
        }
        jkaVar.q = objArrT;
        return i2;
    }

    public final int G(gt5 gt5Var, int i, jka jkaVar) {
        int iF = F(gt5Var, this.w, i, jkaVar);
        if (iF == i) {
            return i;
        }
        Object obj = jkaVar.q;
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iF, i, (Object) null);
        N(objArr);
        this.x -= i - iF;
        return iF;
    }

    public final boolean H(gt5 gt5Var) {
        int i;
        gt5 gt5Var2 = gt5Var;
        int iP = P();
        Object[] objArrX = null;
        jka jkaVar = new jka(null);
        boolean z = false;
        if (this.v != null) {
            k2 k2VarS = s(0);
            int iF = 32;
            while (true) {
                if (iF != 32) {
                    int i2 = (k2VarS.t - 1) << 5;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int iE = iF;
                    while (k2VarS.hasNext()) {
                        iE = E(gt5Var2, (Object[]) k2VarS.next(), 32, iE, jkaVar, arrayList2, arrayList);
                        gt5Var2 = gt5Var;
                    }
                    int iE2 = E(gt5Var, this.w, iP, iE, jkaVar, arrayList2, arrayList);
                    Object obj = jkaVar.q;
                    obj.getClass();
                    Object[] objArr = (Object[]) obj;
                    Arrays.fill(objArr, iE2, 32, (Object) null);
                    boolean zIsEmpty = arrayList.isEmpty();
                    Object[] objArrA = this.v;
                    if (zIsEmpty) {
                        objArrA.getClass();
                    } else {
                        objArrA = A(objArrA, i2, this.q, arrayList.iterator());
                    }
                    int size = i2 + (arrayList.size() << 5);
                    if ((size & 31) != 0) {
                        ds.r("Check failed.");
                        return false;
                    }
                    if (size == 0) {
                        this.q = 0;
                    } else {
                        int i3 = size - 1;
                        while (true) {
                            i = this.q;
                            if ((i3 >> i) != 0) {
                                break;
                            }
                            this.q = i - 5;
                            Object[] objArr2 = objArrA[0];
                            objArr2.getClass();
                            objArrA = objArr2;
                        }
                        objArrX = x(objArrA, i3, i);
                    }
                    M(objArrX);
                    N(objArr);
                    this.x = size + iE2;
                } else {
                    if (!k2VarS.hasNext()) {
                        int iG = G(gt5Var2, iP, jkaVar);
                        if (iG == 0) {
                            z(this.v, this.x, this.q);
                        }
                        if (iG == iP) {
                            break;
                        }
                        break;
                    }
                    iF = F(gt5Var2, (Object[]) k2VarS.next(), 32, jkaVar);
                }
                z = true;
                break;
            }
        } else if (G(gt5Var2, iP, jkaVar) != iP) {
            z = true;
            break;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] I(Object[] objArr, int i, int i2, jka jkaVar) {
        int iK = zsk.K(i2, i);
        if (i == 0) {
            Object obj = objArr[iK];
            Object[] objArrT = t(objArr);
            ze0.z0(iK, iK + 1, 32, objArr, objArrT);
            objArrT[31] = jkaVar.q;
            jkaVar.q = obj;
            return objArrT;
        }
        int iK2 = objArr[31] == null ? zsk.K(K() - 1, i) : 31;
        Object[] objArrT2 = t(objArr);
        int i3 = i - 5;
        int i4 = iK + 1;
        if (i4 <= iK2) {
            while (true) {
                Object obj2 = objArrT2[iK2];
                obj2.getClass();
                objArrT2[iK2] = I((Object[]) obj2, i3, 0, jkaVar);
                if (iK2 == i4) {
                    break;
                }
                iK2--;
            }
        }
        Object obj3 = objArrT2[iK];
        obj3.getClass();
        objArrT2[iK] = I((Object[]) obj3, i3, i2, jkaVar);
        return objArrT2;
    }

    public final Object J(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.x - i;
        Object[] objArr2 = this.w;
        if (i4 == 1) {
            Object obj = objArr2[0];
            z(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArrT = t(objArr2);
        ze0.z0(i3, i3 + 1, i4, objArr2, objArrT);
        objArrT[i4 - 1] = null;
        M(objArr);
        N(objArrT);
        this.x = (i + i4) - 1;
        this.q = i2;
        return obj2;
    }

    public final int K() {
        int i = this.x;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] L(Object[] objArr, int i, int i2, Object obj, jka jkaVar) {
        int iK = zsk.K(i2, i);
        Object[] objArrT = t(objArr);
        if (i != 0) {
            Object obj2 = objArrT[iK];
            obj2.getClass();
            objArrT[iK] = L((Object[]) obj2, i - 5, i2, obj, jkaVar);
            return objArrT;
        }
        if (objArrT != objArr) {
            ((AbstractList) this).modCount++;
        }
        jkaVar.q = objArrT[iK];
        objArrT[iK] = obj;
        return objArrT;
    }

    public final void M(Object[] objArr) {
        if (objArr != this.v) {
            this.t = null;
            this.v = objArr;
        }
    }

    public final void N(Object[] objArr) {
        if (objArr != this.w) {
            this.t = null;
            this.w = objArr;
        }
    }

    public final void O(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrV;
        if (i3 < 1) {
            ds.r("Check failed.");
            return;
        }
        Object[] objArrT = t(objArr);
        objArr2[0] = objArrT;
        int i4 = i & 31;
        int size = ((collection.size() + i) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            ze0.z0(size + 1, i4, i2, objArrT, objArr3);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrV = objArrT;
            } else {
                objArrV = v();
                i3--;
                objArr2[i3] = objArrV;
            }
            int i7 = i2 - i6;
            ze0.z0(0, i7, i2, objArrT, objArr3);
            ze0.z0(size + 1, i4, i7, objArrT, objArrV);
            objArr3 = objArrV;
        }
        Iterator it = collection.iterator();
        l(objArrT, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            Object[] objArrV2 = v();
            l(objArrV2, 0, it);
            objArr2[i8] = objArrV2;
        }
        l(objArr3, 0, it);
    }

    public final int P() {
        int i = this.x;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        i53.h(i, b());
        if (i == b()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iK = K();
        if (i >= iK) {
            q(this.v, i - iK, obj);
            return;
        }
        jka jkaVar = new jka(null);
        Object[] objArr = this.v;
        objArr.getClass();
        q(o(objArr, this.q, i, obj, jkaVar), 0, jkaVar.q);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArrV;
        collection.getClass();
        i53.h(i, this.x);
        if (i == this.x) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.x - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.w;
            Object[] objArrT = t(objArr);
            ze0.z0(size2 + 1, i3, P(), objArr, objArrT);
            l(objArrT, i3, collection.iterator());
            N(objArrT);
            this.x = collection.size() + this.x;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iP = P();
        int size3 = collection.size() + this.x;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= K()) {
            objArrV = v();
            collection2 = collection;
            O(collection2, i, this.w, iP, objArr2, size, objArrV);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.w;
            if (size3 > iP) {
                int i4 = size3 - iP;
                Object[] objArrU = u(i4, objArr3);
                p(collection2, i, i4, objArr2, size, objArrU);
                objArr2 = objArr2;
                objArrV = objArrU;
            } else {
                objArrV = v();
                int i5 = iP - size3;
                ze0.z0(0, i5, iP, objArr3, objArrV);
                int i6 = 32 - i5;
                Object[] objArrU2 = u(i6, this.w);
                int i7 = size - 1;
                objArr2[i7] = objArrU2;
                p(collection2, i, i6, objArr2, i7, objArrU2);
                collection2 = collection2;
            }
        }
        M(B(this.v, i2, objArr2));
        N(objArrV);
        this.x = collection2.size() + this.x;
        return true;
    }

    @Override // defpackage.r2
    public final int b() {
        return this.x;
    }

    @Override // defpackage.r2
    public final Object d(int i) {
        i53.g(i, b());
        ((AbstractList) this).modCount++;
        int iK = K();
        if (i >= iK) {
            return J(this.v, iK, this.q, i - iK);
        }
        jka jkaVar = new jka(this.w[0]);
        Object[] objArr = this.v;
        objArr.getClass();
        J(I(objArr, this.q, i, jkaVar), iK, this.q, 0);
        return jkaVar.q;
    }

    public final v2 f() {
        v2 jebVar = this.t;
        if (jebVar == null) {
            Object[] objArr = this.v;
            Object[] objArr2 = this.w;
            this.u = new hi2((byte) 19);
            if (objArr == null) {
                jebVar = objArr2.length == 0 ? dvf.t : new dvf(Arrays.copyOf(objArr2, this.x));
            } else {
                jebVar = new jeb(this.x, this.q, objArr, objArr2);
            }
            this.t = jebVar;
        }
        return jebVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        i53.g(i, b());
        if (K() <= i) {
            objArr = this.w;
        } else {
            Object[] objArr2 = this.v;
            objArr2.getClass();
            for (int i2 = this.q; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[zsk.K(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        i53.h(i, this.x);
        return new peb(this, i);
    }

    public final int m() {
        return ((AbstractList) this).modCount;
    }

    public final Object[] o(Object[] objArr, int i, int i2, Object obj, jka jkaVar) {
        Object obj2;
        int iK = zsk.K(i2, i);
        if (i == 0) {
            jkaVar.q = objArr[31];
            Object[] objArrT = t(objArr);
            ze0.z0(iK + 1, iK, 31, objArr, objArrT);
            objArrT[iK] = obj;
            return objArrT;
        }
        Object[] objArrT2 = t(objArr);
        int i3 = i - 5;
        Object obj3 = objArrT2[iK];
        obj3.getClass();
        objArrT2[iK] = o((Object[]) obj3, i3, i2, obj, jkaVar);
        while (true) {
            iK++;
            if (iK >= 32 || (obj2 = objArrT2[iK]) == null) {
                break;
            }
            objArrT2[iK] = o((Object[]) obj2, i3, 0, jkaVar.q, jkaVar);
        }
        return objArrT2;
    }

    public final void p(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.v == null) {
            ds.r("Required value was null.");
            return;
        }
        int i4 = i >> 5;
        k2 k2VarS = s(K() >> 5);
        int i5 = i3;
        Object[] objArrU = objArr2;
        while (k2VarS.t - 1 != i4) {
            Object[] objArr3 = (Object[]) k2VarS.previous();
            ze0.z0(0, 32 - i2, 32, objArr3, objArrU);
            objArrU = u(i2, objArr3);
            i5--;
            objArr[i5] = objArrU;
        }
        Object[] objArr4 = (Object[]) k2VarS.previous();
        int iK = i3 - (((K() >> 5) - 1) - i4);
        if (iK < i3) {
            objArr2 = objArr[iK];
            objArr2.getClass();
        }
        O(collection, i, objArr4, 32, objArr, iK, objArr2);
    }

    public final void q(Object[] objArr, int i, Object obj) {
        int iP = P();
        Object[] objArrT = t(this.w);
        Object[] objArr2 = this.w;
        if (iP >= 32) {
            Object obj2 = objArr2[31];
            ze0.z0(i + 1, i, 31, objArr2, objArrT);
            objArrT[i] = obj;
            C(objArr, objArrT, w(obj2));
            return;
        }
        ze0.z0(i + 1, i, iP, objArr2, objArrT);
        objArrT[i] = obj;
        M(objArr);
        N(objArrT);
        this.x++;
    }

    public final boolean r(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.u;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        return H(new u2(collection, (byte) 1));
    }

    public final k2 s(int i) {
        if (this.v == null) {
            ds.r("Required value was null.");
            return null;
        }
        int iK = K() >> 5;
        i53.h(i, iK);
        int i2 = this.q;
        Object[] objArr = this.v;
        if (i2 == 0) {
            objArr.getClass();
            return new csf(i, objArr);
        }
        objArr.getClass();
        return new cii(objArr, i, iK, i2 / 5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        i53.g(i, b());
        if (K() > i) {
            jka jkaVar = new jka(null);
            Object[] objArr = this.v;
            objArr.getClass();
            M(L(objArr, this.q, i, obj, jkaVar));
            return jkaVar.q;
        }
        Object[] objArrT = t(this.w);
        if (objArrT != this.w) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrT[i2];
        objArrT[i2] = obj;
        N(objArrT);
        return obj2;
    }

    public final Object[] t(Object[] objArr) {
        if (objArr == null) {
            return v();
        }
        if (r(objArr)) {
            return objArr;
        }
        Object[] objArrV = v();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        ze0.D0(0, length, 6, objArr, objArrV);
        return objArrV;
    }

    public final Object[] u(int i, Object[] objArr) {
        if (r(objArr)) {
            ze0.z0(i, 0, 32 - i, objArr, objArr);
            return objArr;
        }
        Object[] objArrV = v();
        ze0.z0(i, 0, 32 - i, objArr, objArrV);
        return objArrV;
    }

    public final Object[] v() {
        Object[] objArr = new Object[33];
        objArr[32] = this.u;
        return objArr;
    }

    public final Object[] w(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.u;
        return objArr;
    }

    public final Object[] x(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            ds.r("Check failed.");
            return null;
        }
        if (i2 == 0) {
            return objArr;
        }
        int iK = zsk.K(i, i2);
        Object obj = objArr[iK];
        obj.getClass();
        Object objX = x((Object[]) obj, i, i2 - 5);
        if (iK < 31) {
            int i3 = iK + 1;
            if (objArr[i3] != null) {
                if (r(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrV = v();
                ze0.z0(0, 0, i3, objArr, objArrV);
                objArr = objArrV;
            }
        }
        if (objX == objArr[iK]) {
            return objArr;
        }
        Object[] objArrT = t(objArr);
        objArrT[iK] = objX;
        return objArrT;
    }

    public final Object[] y(Object[] objArr, int i, int i2, jka jkaVar) {
        Object[] objArrY;
        int iK = zsk.K(i2 - 1, i);
        if (i == 5) {
            jkaVar.q = objArr[iK];
            objArrY = null;
        } else {
            Object obj = objArr[iK];
            obj.getClass();
            objArrY = y((Object[]) obj, i - 5, i2, jkaVar);
        }
        if (objArrY == null && iK == 0) {
            return null;
        }
        Object[] objArrT = t(objArr);
        objArrT[iK] = objArrY;
        return objArrT;
    }

    public final void z(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            M(null);
            if (objArr == null) {
                objArr = new Object[0];
            }
            N(objArr);
            this.x = i;
            this.q = i2;
            return;
        }
        jka jkaVar = new jka(null);
        objArr.getClass();
        Object[] objArrY = y(objArr, i2, i, jkaVar);
        objArrY.getClass();
        Object obj = jkaVar.q;
        obj.getClass();
        N((Object[]) obj);
        this.x = i;
        if (objArrY[1] == null) {
            M((Object[]) objArrY[0]);
            this.q = i2 - 5;
        } else {
            M(objArrY);
            this.q = i2;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iP = P();
        if (iP < 32) {
            Object[] objArrT = t(this.w);
            objArrT[iP] = obj;
            N(objArrT);
            this.x = b() + 1;
        } else {
            C(this.v, this.w, w(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iP = P();
        Iterator it = collection.iterator();
        if (32 - iP >= collection.size()) {
            Object[] objArrT = t(this.w);
            l(objArrT, iP, it);
            N(objArrT);
            this.x = collection.size() + this.x;
            return true;
        }
        int size = ((collection.size() + iP) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrT2 = t(this.w);
        l(objArrT2, iP, it);
        objArr[0] = objArrT2;
        for (int i = 1; i < size; i++) {
            Object[] objArrV = v();
            l(objArrV, 0, it);
            objArr[i] = objArrV;
        }
        M(B(this.v, K(), objArr));
        Object[] objArrV2 = v();
        l(objArrV2, 0, it);
        N(objArrV2);
        this.x = collection.size() + this.x;
        return true;
    }
}
