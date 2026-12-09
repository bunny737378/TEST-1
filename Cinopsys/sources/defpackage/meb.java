package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class meb extends r2 implements Collection, ad7, j$.util.Collection {
    public w2 q;
    public Object[] t;
    public Object[] u;
    public int v;
    public xw2 w = new xw2((byte) 19);
    public Object[] x;
    public Object[] y;
    public int z;

    public meb(w2 w2Var, Object[] objArr, Object[] objArr2, int i) {
        this.q = w2Var;
        this.t = objArr;
        this.u = objArr2;
        this.v = i;
        this.x = objArr;
        this.y = objArr2;
        this.z = w2Var.b();
    }

    public static void l(Object[] objArr, int i, Iterator it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
    }

    public final Object[] A(Object[] objArr, int i, int i2, Iterator it) {
        if (!it.hasNext()) {
            gpb.a("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            gpb.a("negative shift");
        }
        if (i2 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrT = t(objArr);
        int iH = qt.H(i, i2);
        int i3 = i2 - 5;
        objArrT[iH] = A((Object[]) objArrT[iH], i, i3, it);
        while (true) {
            iH++;
            if (iH >= 32 || !it.hasNext()) {
                break;
            }
            objArrT[iH] = A((Object[]) objArrT[iH], 0, i3, it);
        }
        return objArrT;
    }

    public final Object[] B(Object[] objArr, int i, Object[][] objArr2) {
        g2 g2Var = new g2(objArr2);
        int i2 = i >> 5;
        int i3 = this.v;
        Object[] objArrA = i2 < (1 << i3) ? A(objArr, i, i3, g2Var) : t(objArr);
        while (g2Var.hasNext()) {
            this.v += 5;
            objArrA = w(objArrA);
            int i4 = this.v;
            A(objArrA, 1 << i4, i4, g2Var);
        }
        return objArrA;
    }

    public final void C(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.z;
        int i2 = i >> 5;
        int i3 = this.v;
        if (i2 > (1 << i3)) {
            this.x = D(this.v + 5, w(objArr), objArr2);
            this.y = objArr3;
            this.v += 5;
            this.z++;
            return;
        }
        if (objArr == null) {
            this.x = objArr2;
            this.y = objArr3;
            this.z = i + 1;
        } else {
            this.x = D(i3, objArr, objArr2);
            this.y = objArr3;
            this.z++;
        }
    }

    public final Object[] D(int i, Object[] objArr, Object[] objArr2) {
        int iH = qt.H(b() - 1, i);
        Object[] objArrT = t(objArr);
        if (i == 5) {
            objArrT[iH] = objArr2;
            return objArrT;
        }
        objArrT[iH] = D(i - 5, (Object[]) objArrT[iH], objArr2);
        return objArrT;
    }

    public final int E(gt5 gt5Var, Object[] objArr, int i, int i2, mg mgVar, ArrayList arrayList, ArrayList arrayList2) {
        if (r(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = mgVar.a;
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
        mgVar.a = objArrV;
        if (objArr2 != objArrV) {
            arrayList2.add(objArr2);
        }
        return i2;
    }

    public final int F(gt5 gt5Var, Object[] objArr, int i, mg mgVar) {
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
        mgVar.a = objArrT;
        return i2;
    }

    public final int G(gt5 gt5Var, int i, mg mgVar) {
        int iF = F(gt5Var, this.y, i, mgVar);
        Object obj = mgVar.a;
        if (iF == i) {
            return i;
        }
        obj.getClass();
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iF, i, (Object) null);
        this.y = objArr;
        this.z -= i - iF;
        return iF;
    }

    public final boolean H(gt5 gt5Var) {
        int i;
        gt5 gt5Var2 = gt5Var;
        int iN = N();
        Object[] objArrX = null;
        mg mgVar = new mg(null);
        boolean z = false;
        if (this.x != null) {
            k2 k2VarS = s(0);
            int iF = 32;
            while (true) {
                if (iF != 32) {
                    int i2 = (k2VarS.t - 1) << 5;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int iE = iF;
                    while (k2VarS.hasNext()) {
                        iE = E(gt5Var2, (Object[]) k2VarS.next(), 32, iE, mgVar, arrayList2, arrayList);
                        gt5Var2 = gt5Var;
                    }
                    int iE2 = E(gt5Var, this.y, iN, iE, mgVar, arrayList2, arrayList);
                    Object obj = mgVar.a;
                    obj.getClass();
                    Object[] objArr = (Object[]) obj;
                    Arrays.fill(objArr, iE2, 32, (Object) null);
                    boolean zIsEmpty = arrayList.isEmpty();
                    Object[] objArrA = this.x;
                    if (zIsEmpty) {
                        objArrA.getClass();
                    } else {
                        objArrA = A(objArrA, i2, this.v, arrayList.iterator());
                    }
                    int size = i2 + (arrayList.size() << 5);
                    if ((size & 31) != 0) {
                        gpb.a("invalid size");
                    }
                    if (size == 0) {
                        this.v = 0;
                    } else {
                        int i3 = size - 1;
                        while (true) {
                            i = this.v;
                            if ((i3 >> i) != 0) {
                                break;
                            }
                            this.v = i - 5;
                            Object[] objArr2 = objArrA[0];
                            objArr2.getClass();
                            objArrA = objArr2;
                        }
                        objArrX = x(objArrA, i3, i);
                    }
                    this.x = objArrX;
                    this.y = objArr;
                    this.z = size + iE2;
                } else {
                    if (!k2VarS.hasNext()) {
                        int iG = G(gt5Var2, iN, mgVar);
                        if (iG == 0) {
                            z(this.x, this.z, this.v);
                        }
                        if (iG == iN) {
                            break;
                        }
                        break;
                    }
                    iF = F(gt5Var2, (Object[]) k2VarS.next(), 32, mgVar);
                }
                z = true;
                break;
            }
        } else if (G(gt5Var2, iN, mgVar) != iN) {
            z = true;
            break;
        }
        if (z) {
            ((AbstractList) this).modCount++;
        }
        return z;
    }

    public final Object[] I(Object[] objArr, int i, int i2, mg mgVar) {
        int iH = qt.H(i2, i);
        if (i == 0) {
            Object obj = objArr[iH];
            Object[] objArrT = t(objArr);
            ze0.z0(iH, iH + 1, 32, objArr, objArrT);
            objArrT[31] = mgVar.a;
            mgVar.a = obj;
            return objArrT;
        }
        int iH2 = objArr[31] == null ? qt.H(K() - 1, i) : 31;
        Object[] objArrT2 = t(objArr);
        int i3 = i - 5;
        int i4 = iH + 1;
        if (i4 <= iH2) {
            while (true) {
                Object obj2 = objArrT2[iH2];
                obj2.getClass();
                objArrT2[iH2] = I((Object[]) obj2, i3, 0, mgVar);
                if (iH2 == i4) {
                    break;
                }
                iH2--;
            }
        }
        Object obj3 = objArrT2[iH];
        obj3.getClass();
        objArrT2[iH] = I((Object[]) obj3, i3, i2, mgVar);
        return objArrT2;
    }

    public final Object J(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.z - i;
        Object[] objArr2 = this.y;
        if (i4 == 1) {
            Object obj = objArr2[0];
            z(objArr, i, i2);
            return obj;
        }
        Object obj2 = objArr2[i3];
        Object[] objArrT = t(objArr2);
        ze0.z0(i3, i3 + 1, i4, objArr2, objArrT);
        objArrT[i4 - 1] = null;
        this.x = objArr;
        this.y = objArrT;
        this.z = (i + i4) - 1;
        this.v = i2;
        return obj2;
    }

    public final int K() {
        int i = this.z;
        if (i <= 32) {
            return 0;
        }
        return (i - 1) & (-32);
    }

    public final Object[] L(Object[] objArr, int i, int i2, Object obj, mg mgVar) {
        int iH = qt.H(i2, i);
        Object[] objArrT = t(objArr);
        if (i != 0) {
            Object obj2 = objArrT[iH];
            obj2.getClass();
            objArrT[iH] = L((Object[]) obj2, i - 5, i2, obj, mgVar);
            return objArrT;
        }
        if (objArrT != objArr) {
            ((AbstractList) this).modCount++;
        }
        mgVar.a = objArrT[iH];
        objArrT[iH] = obj;
        return objArrT;
    }

    public final void M(Collection collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrV;
        if (i3 < 1) {
            gpb.a("requires at least one nullBuffer");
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

    public final int N() {
        int i = this.z;
        return i <= 32 ? i : i - ((i - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        bf3.i(i, b());
        if (i == b()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iK = K();
        if (i >= iK) {
            q(this.x, i - iK, obj);
            return;
        }
        mg mgVar = new mg(null);
        Object[] objArr = this.x;
        objArr.getClass();
        q(p(objArr, this.v, i, obj, mgVar), 0, mgVar.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        Collection collection2;
        Object[] objArrV;
        bf3.i(i, this.z);
        if (i == this.z) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = ((collection.size() + (this.z - i2)) - 1) / 32;
        if (size == 0) {
            int i3 = i & 31;
            int size2 = ((collection.size() + i) - 1) & 31;
            Object[] objArr = this.y;
            Object[] objArrT = t(objArr);
            ze0.z0(size2 + 1, i3, N(), objArr, objArrT);
            l(objArrT, i3, collection.iterator());
            this.y = objArrT;
            this.z = collection.size() + this.z;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iN = N();
        int size3 = collection.size() + this.z;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i >= K()) {
            objArrV = v();
            collection2 = collection;
            M(collection2, i, this.y, iN, objArr2, size, objArrV);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            Object[] objArr3 = this.y;
            if (size3 > iN) {
                int i4 = size3 - iN;
                Object[] objArrU = u(i4, objArr3);
                o(collection2, i, i4, objArr2, size, objArrU);
                objArr2 = objArr2;
                objArrV = objArrU;
            } else {
                objArrV = v();
                int i5 = iN - size3;
                ze0.z0(0, i5, iN, objArr3, objArrV);
                int i6 = 32 - i5;
                Object[] objArrU2 = u(i6, this.y);
                int i7 = size - 1;
                objArr2[i7] = objArrU2;
                o(collection2, i, i6, objArr2, i7, objArrU2);
                collection2 = collection2;
            }
        }
        this.x = B(this.x, i2, objArr2);
        this.y = objArrV;
        this.z = collection2.size() + this.z;
        return true;
    }

    @Override // defpackage.r2
    public final int b() {
        return this.z;
    }

    @Override // defpackage.r2
    public final Object d(int i) {
        bf3.h(i, b());
        ((AbstractList) this).modCount++;
        int iK = K();
        if (i >= iK) {
            return J(this.x, iK, this.v, i - iK);
        }
        mg mgVar = new mg(this.y[0]);
        Object[] objArr = this.x;
        objArr.getClass();
        J(I(objArr, this.v, i, mgVar), iK, this.v, 0);
        return mgVar.a;
    }

    public final w2 f() {
        w2 kebVar;
        Object[] objArr = this.x;
        if (objArr == this.t && this.y == this.u) {
            kebVar = this.q;
        } else {
            this.w = new xw2((byte) 19);
            this.t = objArr;
            Object[] objArr2 = this.y;
            this.u = objArr2;
            if (objArr == null) {
                kebVar = objArr2.length == 0 ? evf.t : new evf(Arrays.copyOf(this.y, b()));
            } else {
                objArr.getClass();
                kebVar = new keb(b(), this.v, objArr, this.y);
            }
        }
        this.q = kebVar;
        return kebVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        Object[] objArr;
        bf3.h(i, b());
        if (K() <= i) {
            objArr = this.y;
        } else {
            Object[] objArr2 = this.x;
            objArr2.getClass();
            for (int i2 = this.v; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[qt.H(i, i2)];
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
        bf3.i(i, this.z);
        return new qeb(this, i);
    }

    public final int m() {
        return ((AbstractList) this).modCount;
    }

    public final void o(Collection collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.x == null) {
            ds.r("root is null");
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
        M(collection, i, objArr4, 32, objArr, iK, objArr2);
    }

    public final Object[] p(Object[] objArr, int i, int i2, Object obj, mg mgVar) {
        Object obj2;
        int iH = qt.H(i2, i);
        if (i == 0) {
            mgVar.a = objArr[31];
            Object[] objArrT = t(objArr);
            ze0.z0(iH + 1, iH, 31, objArr, objArrT);
            objArrT[iH] = obj;
            return objArrT;
        }
        Object[] objArrT2 = t(objArr);
        int i3 = i - 5;
        Object obj3 = objArrT2[iH];
        obj3.getClass();
        objArrT2[iH] = p((Object[]) obj3, i3, i2, obj, mgVar);
        while (true) {
            iH++;
            if (iH >= 32 || (obj2 = objArrT2[iH]) == null) {
                break;
            }
            objArrT2[iH] = p((Object[]) obj2, i3, 0, mgVar.a, mgVar);
        }
        return objArrT2;
    }

    public final void q(Object[] objArr, int i, Object obj) {
        int iN = N();
        Object[] objArrT = t(this.y);
        Object[] objArr2 = this.y;
        if (iN >= 32) {
            Object obj2 = objArr2[31];
            ze0.z0(i + 1, i, 31, objArr2, objArrT);
            objArrT[i] = obj;
            C(objArr, objArrT, w(obj2));
            return;
        }
        ze0.z0(i + 1, i, iN, objArr2, objArrT);
        objArrT[i] = obj;
        this.x = objArr;
        this.y = objArrT;
        this.z++;
    }

    public final boolean r(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.w;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return H(new u2(collection, (byte) 2));
    }

    public final k2 s(int i) {
        Object[] objArr = this.x;
        if (objArr == null) {
            ds.r("Invalid root");
            return null;
        }
        int iK = K() >> 5;
        bf3.i(i, iK);
        int i2 = this.v;
        return i2 == 0 ? new dsf(i, objArr) : new dii(objArr, i, iK, i2 / 5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        bf3.h(i, b());
        if (K() > i) {
            mg mgVar = new mg(null);
            Object[] objArr = this.x;
            objArr.getClass();
            this.x = L(objArr, this.v, i, obj, mgVar);
            return mgVar.a;
        }
        Object[] objArrT = t(this.y);
        if (objArrT != this.y) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        Object obj2 = objArrT[i2];
        objArrT[i2] = obj;
        this.y = objArrT;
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
        objArr[32] = this.w;
        return objArr;
    }

    public final Object[] w(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.w;
        return objArr;
    }

    public final Object[] x(Object[] objArr, int i, int i2) {
        if (i2 < 0) {
            gpb.a("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int iH = qt.H(i, i2);
        Object obj = objArr[iH];
        obj.getClass();
        Object objX = x((Object[]) obj, i, i2 - 5);
        if (iH < 31) {
            int i3 = iH + 1;
            if (objArr[i3] != null) {
                if (r(objArr)) {
                    Arrays.fill(objArr, i3, 32, (Object) null);
                }
                Object[] objArrV = v();
                ze0.z0(0, 0, i3, objArr, objArrV);
                objArr = objArrV;
            }
        }
        if (objX == objArr[iH]) {
            return objArr;
        }
        Object[] objArrT = t(objArr);
        objArrT[iH] = objX;
        return objArrT;
    }

    public final Object[] y(Object[] objArr, int i, int i2, mg mgVar) {
        Object[] objArrY;
        int iH = qt.H(i2 - 1, i);
        if (i == 5) {
            mgVar.a = objArr[iH];
            objArrY = null;
        } else {
            Object obj = objArr[iH];
            obj.getClass();
            objArrY = y((Object[]) obj, i - 5, i2, mgVar);
        }
        if (objArrY == null && iH == 0) {
            return null;
        }
        Object[] objArrT = t(objArr);
        objArrT[iH] = objArrY;
        return objArrT;
    }

    public final void z(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.x = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.y = objArr;
            this.z = i;
            this.v = i2;
            return;
        }
        mg mgVar = new mg(null);
        objArr.getClass();
        Object[] objArrY = y(objArr, i2, i, mgVar);
        objArrY.getClass();
        Object obj = mgVar.a;
        obj.getClass();
        this.y = (Object[]) obj;
        this.z = i;
        if (objArrY[1] == null) {
            this.x = (Object[]) objArrY[0];
            this.v = i2 - 5;
        } else {
            this.x = objArrY;
            this.v = i2;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iN = N();
        if (iN < 32) {
            Object[] objArrT = t(this.y);
            objArrT[iN] = obj;
            this.y = objArrT;
            this.z = b() + 1;
        } else {
            C(this.x, this.y, w(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iN = N();
        Iterator it = collection.iterator();
        if (32 - iN >= collection.size()) {
            Object[] objArrT = t(this.y);
            l(objArrT, iN, it);
            this.y = objArrT;
            this.z = collection.size() + this.z;
            return true;
        }
        int size = ((collection.size() + iN) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] objArrT2 = t(this.y);
        l(objArrT2, iN, it);
        objArr[0] = objArrT2;
        for (int i = 1; i < size; i++) {
            Object[] objArrV = v();
            l(objArrV, 0, it);
            objArr[i] = objArrV;
        }
        this.x = B(this.x, K(), objArr);
        Object[] objArrV2 = v();
        l(objArrV2, 0, it);
        this.y = objArrV2;
        this.z = collection.size() + this.z;
        return true;
    }
}
