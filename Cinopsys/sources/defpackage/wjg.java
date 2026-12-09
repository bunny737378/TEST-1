package defpackage;

import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wjg extends pie {
    public final long c;
    public final List d;
    public final ArrayList e;

    public wjg(long j, List list, ArrayList arrayList, int i) {
        this.c = j;
        this.d = list;
        this.e = arrayList;
    }

    @Override // defpackage.pie
    public final Shader b(long j) {
        long jFloatToRawIntBits;
        long j2 = this.c;
        if ((9223372034707292159L & j2) == 9205357640488583168L) {
            jFloatToRawIntBits = qt.w(j);
        } else {
            int i = (int) (j2 >> 32);
            if (Float.intBitsToFloat(i) == Float.POSITIVE_INFINITY) {
                i = (int) (j >> 32);
            }
            float fIntBitsToFloat = Float.intBitsToFloat(i);
            int i2 = (int) (j2 & 4294967295L);
            float fIntBitsToFloat2 = Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY ? Float.intBitsToFloat((int) (j & 4294967295L)) : Float.intBitsToFloat(i2);
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
        }
        List list = this.d;
        ArrayList arrayList = this.e;
        v76.i0(list, arrayList);
        if (Build.VERSION.SDK_INT >= 29) {
            return b56.a.c(jFloatToRawIntBits, v76.f0(list), arrayList != null ? ql2.v1(arrayList) : null);
        }
        int iC = v76.C(list);
        return new SweepGradient(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)), v76.N(iC, list), v76.O(iC, arrayList, list));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wjg)) {
            return false;
        }
        wjg wjgVar = (wjg) obj;
        return rma.c(this.c, wjgVar.c) && e77.i(this.d, wjgVar.d) && e77.i(this.e, wjgVar.e);
    }

    public final int hashCode() {
        int iF = bjb.f(Long.hashCode(this.c) * 31, 31, this.d);
        ArrayList arrayList = this.e;
        return iF + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        long j = this.c;
        return "SweepGradient(" + ((9223372034707292159L & j) != 9205357640488583168L ? lra.p("center=", rma.k(j), ", ") : "") + "colors=" + this.d + ", stops=" + this.e + ")";
    }
}
