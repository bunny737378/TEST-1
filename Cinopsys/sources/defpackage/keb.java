package defpackage;

import java.util.Arrays;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class keb extends w2 {
    public final Object[] q;
    public final Object[] t;
    public final int u;
    public final int v;

    public keb(int i, int i2, Object[] objArr, Object[] objArr2) {
        this.q = objArr;
        this.t = objArr2;
        this.u = i;
        this.v = i2;
        if (!(b() > 32)) {
            gpb.a("Trie-based persistent vector should have at least 33 elements, got " + b());
        }
        int length = objArr2.length;
    }

    public static Object[] r(Object[] objArr, int i, int i2, Object obj, mg mgVar) {
        int iH = qt.H(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iH == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            ze0.z0(iH + 1, iH, 31, objArr, objArrCopyOf);
            mgVar.a = objArr[31];
            objArrCopyOf[iH] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        Object obj2 = objArr[iH];
        obj2.getClass();
        objArrCopyOf2[iH] = r((Object[]) obj2, i3, i2, obj, mgVar);
        while (true) {
            iH++;
            if (iH >= 32 || objArrCopyOf2[iH] == null) {
                break;
            }
            Object obj3 = objArr[iH];
            obj3.getClass();
            objArrCopyOf2[iH] = r((Object[]) obj3, i3, 0, mgVar.a, mgVar);
        }
        return objArrCopyOf2;
    }

    public static Object[] t(Object[] objArr, int i, int i2, mg mgVar) {
        Object[] objArrT;
        int iH = qt.H(i2, i);
        if (i == 5) {
            mgVar.a = objArr[iH];
            objArrT = null;
        } else {
            Object obj = objArr[iH];
            obj.getClass();
            objArrT = t((Object[]) obj, i - 5, i2, mgVar);
        }
        if (objArrT == null && iH == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        objArrCopyOf[iH] = objArrT;
        return objArrCopyOf;
    }

    public static Object[] z(int i, int i2, Object obj, Object[] objArr) {
        int iH = qt.H(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        if (i == 0) {
            objArrCopyOf[iH] = obj;
            return objArrCopyOf;
        }
        Object obj2 = objArrCopyOf[iH];
        obj2.getClass();
        objArrCopyOf[iH] = z(i - 5, i2, obj, (Object[]) obj2);
        return objArrCopyOf;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.u;
    }

    @Override // defpackage.w2
    public final w2 d(int i, Object obj) {
        int i2 = this.u;
        bf3.i(i, i2);
        if (i == i2) {
            return f(obj);
        }
        int iY = y();
        Object[] objArr = this.q;
        if (i >= iY) {
            return s(objArr, i - iY, obj);
        }
        mg mgVar = new mg(null);
        return s(r(objArr, this.v, i, obj, mgVar), 0, mgVar.a);
    }

    @Override // defpackage.w2
    public final w2 f(Object obj) {
        int iY = y();
        int i = this.u;
        int i2 = i - iY;
        Object[] objArr = this.q;
        Object[] objArr2 = this.t;
        if (i2 < 32) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            objArrCopyOf[i2] = obj;
            return new keb(i + 1, this.v, objArr, objArrCopyOf);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return u(objArr, objArr2, objArr3);
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object[] objArr;
        bf3.h(i, b());
        if (y() <= i) {
            objArr = this.t;
        } else {
            Object[] objArr2 = this.q;
            for (int i2 = this.v; i2 > 0; i2 -= 5) {
                Object[] objArr3 = objArr2[qt.H(i, i2)];
                objArr3.getClass();
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i & 31];
    }

    @Override // defpackage.j2, java.util.List
    public final ListIterator listIterator(int i) {
        bf3.i(i, this.u);
        return new oeb(i, this.u, (this.v / 5) + 1, this.q, this.t);
    }

    @Override // defpackage.w2
    public final meb m() {
        return new meb(this, this.q, this.t, this.v);
    }

    @Override // defpackage.w2
    public final w2 o(u2 u2Var) {
        meb mebVar = new meb(this, this.q, this.t, this.v);
        mebVar.H(u2Var);
        return mebVar.f();
    }

    @Override // defpackage.w2
    public final w2 p(int i) {
        bf3.h(i, this.u);
        int iY = y();
        int i2 = this.v;
        Object[] objArr = this.q;
        return i >= iY ? x(objArr, iY, i2, i - iY) : x(w(objArr, i2, i, new mg(this.t[0])), iY, i2, 0);
    }

    @Override // defpackage.w2
    public final w2 q(int i, Object obj) {
        int i2 = this.u;
        bf3.h(i, i2);
        int iY = y();
        Object[] objArr = this.q;
        Object[] objArr2 = this.t;
        int i3 = this.v;
        if (iY > i) {
            return new keb(i2, i3, z(i3, i, obj, objArr), objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        objArrCopyOf[i & 31] = obj;
        return new keb(i2, i3, objArr, objArrCopyOf);
    }

    public final keb s(Object[] objArr, int i, Object obj) {
        int iY = y();
        int i2 = this.u;
        int i3 = i2 - iY;
        Object[] objArr2 = this.t;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        if (i3 < 32) {
            ze0.z0(i + 1, i, i3, objArr2, objArrCopyOf);
            objArrCopyOf[i] = obj;
            return new keb(i2 + 1, this.v, objArr, objArrCopyOf);
        }
        Object obj2 = objArr2[31];
        ze0.z0(i + 1, i, i3 - 1, objArr2, objArrCopyOf);
        objArrCopyOf[i] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return u(objArr, objArrCopyOf, objArr3);
    }

    public final keb u(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i = this.u;
        int i2 = i >> 5;
        int i3 = this.v;
        if (i2 <= (1 << i3)) {
            return new keb(i + 1, i3, v(i3, objArr, objArr2), objArr3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i4 = i3 + 5;
        return new keb(i + 1, i4, v(i4, objArr4, objArr2), objArr3);
    }

    public final Object[] v(int i, Object[] objArr, Object[] objArr2) {
        int iH = qt.H(b() - 1, i);
        Object[] objArrCopyOf = objArr != null ? Arrays.copyOf(objArr, 32) : new Object[32];
        if (i == 5) {
            objArrCopyOf[iH] = objArr2;
            return objArrCopyOf;
        }
        objArrCopyOf[iH] = v(i - 5, (Object[]) objArrCopyOf[iH], objArr2);
        return objArrCopyOf;
    }

    public final Object[] w(Object[] objArr, int i, int i2, mg mgVar) {
        int iH = qt.H(i2, i);
        if (i == 0) {
            Object[] objArrCopyOf = iH == 0 ? new Object[32] : Arrays.copyOf(objArr, 32);
            ze0.z0(iH, iH + 1, 32, objArr, objArrCopyOf);
            objArrCopyOf[31] = mgVar.a;
            mgVar.a = objArr[iH];
            return objArrCopyOf;
        }
        int iH2 = objArr[31] == null ? qt.H(y() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        int i3 = i - 5;
        int i4 = iH + 1;
        if (i4 <= iH2) {
            while (true) {
                Object obj = objArrCopyOf2[iH2];
                obj.getClass();
                objArrCopyOf2[iH2] = w((Object[]) obj, i3, 0, mgVar);
                if (iH2 == i4) {
                    break;
                }
                iH2--;
            }
        }
        Object obj2 = objArrCopyOf2[iH];
        obj2.getClass();
        objArrCopyOf2[iH] = w((Object[]) obj2, i3, i2, mgVar);
        return objArrCopyOf2;
    }

    public final w2 x(Object[] objArr, int i, int i2, int i3) {
        int i4 = this.u - i;
        if (i4 != 1) {
            Object[] objArr2 = this.t;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            int i5 = i4 - 1;
            if (i3 < i5) {
                ze0.z0(i3, i3 + 1, i4, objArr2, objArrCopyOf);
            }
            objArrCopyOf[i5] = null;
            return new keb((i + i4) - 1, i2, objArr, objArrCopyOf);
        }
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
            }
            return new evf(objArr);
        }
        mg mgVar = new mg(null);
        Object[] objArrT = t(objArr, i2, i - 1, mgVar);
        objArrT.getClass();
        Object obj = mgVar.a;
        obj.getClass();
        Object[] objArr3 = (Object[]) obj;
        if (objArrT[1] != null) {
            return new keb(i, i2, objArrT, objArr3);
        }
        Object obj2 = objArrT[0];
        obj2.getClass();
        return new keb(i, i2 - 5, (Object[]) obj2, objArr3);
    }

    public final int y() {
        return (this.u - 1) & (-32);
    }
}
