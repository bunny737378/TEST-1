package defpackage;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class rx6 extends cx6 implements Set {
    public static final /* synthetic */ int u = 0;
    public transient nx6 t;

    public static int m(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            qgl.p("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static rx6 o(int i, Object... objArr) {
        if (i == 0) {
            return j2d.B;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new qsf(obj);
        }
        int iM = m(i);
        Object[] objArr2 = new Object[iM];
        int i2 = iM - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                vbd.s(bjb.C(i5, "at index "));
                return null;
            }
            int iHashCode = obj2.hashCode();
            int iF0 = bf3.f0(iHashCode);
            while (true) {
                int i6 = iF0 & i2;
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
                iF0++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new qsf(obj4);
        }
        if (m(i4) < iM / 2) {
            return o(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new j2d(i3, i2, i4, objArr, objArr2);
    }

    public static rx6 q(String str, String str2, String str3, String str4, String str5, String str6, Object... objArr) {
        qgl.p("the total number of elements must fit in an int", objArr.length <= 2147483641);
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = str;
        objArr2[1] = str2;
        objArr2[2] = str3;
        objArr2[3] = str4;
        objArr2[4] = str5;
        objArr2[5] = str6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return o(length, objArr2);
    }

    @Override // defpackage.cx6
    public nx6 b() {
        nx6 nx6Var = this.t;
        if (nx6Var != null) {
            return nx6Var;
        }
        nx6 nx6VarP = p();
        this.t = nx6VarP;
        return nx6VarP;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof rx6) && (this instanceof j2d) && (((rx6) obj) instanceof j2d) && ((j2d) this).w != obj.hashCode()) {
            return false;
        }
        return h6e.d0(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return h6e.m0(this);
    }

    public nx6 p() {
        Object[] array = toArray(cx6.q);
        fx6 fx6Var = nx6.t;
        return nx6.m(array.length, array);
    }
}
