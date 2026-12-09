package defpackage;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class wuk extends auk implements Set {
    public static final /* synthetic */ int u = 0;
    public transient quk t;

    public static int l(int i) {
        int iMax = Math.max(i, 2);
        if (iMax < 751619276) {
            int iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit <<= 1;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
            return iHighestOneBit;
        }
        if (iMax < 1073741824) {
            return 1073741824;
        }
        ds.i("collection too large");
        return 0;
    }

    public static wuk o(int i, Object... objArr) {
        if (i == 0) {
            return kvk.B;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new nvk(obj);
        }
        int iL = l(i);
        Object[] objArr2 = new Object[iL];
        int i2 = iL - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            nsh.y(i5, obj2);
            int iHashCode = obj2.hashCode();
            int iR0 = ayc.r0(iHashCode);
            while (true) {
                int i6 = iR0 & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iR0++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new nvk(obj4);
        }
        if (l(i4) < iL / 2) {
            return o(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new kvk(i3, i2, i4, objArr, objArr2);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof wuk) && (this instanceof kvk) && (((wuk) obj) instanceof kvk) && ((kvk) this).w != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return size() == set.size() && containsAll(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // defpackage.auk
    public quk f() {
        quk qukVar = this.t;
        if (qukVar != null) {
            return qukVar;
        }
        quk qukVarM = m();
        this.t = qukVarM;
        return qukVarM;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return qsh.R(this);
    }

    public quk m() {
        Object[] array = toArray(auk.q);
        buk bukVar = quk.t;
        return quk.m(array.length, array);
    }
}
