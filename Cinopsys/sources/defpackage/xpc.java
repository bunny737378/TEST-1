package defpackage;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class xpc extends pie {
    public final List c;
    public final ArrayList d;
    public final long e;
    public final float f;

    public xpc(List list, ArrayList arrayList, long j, float f) {
        this.c = list;
        this.d = arrayList;
        this.e = j;
        this.f = f;
    }

    @Override // defpackage.pie
    public final Shader b(long j) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        long j2 = this.e;
        if ((9223372034707292159L & j2) == 9205357640488583168L) {
            long jW = qt.w(j);
            fIntBitsToFloat = Float.intBitsToFloat((int) (jW >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (jW & 4294967295L));
        } else {
            int i = (int) (j2 >> 32);
            if (Float.intBitsToFloat(i) == Float.POSITIVE_INFINITY) {
                i = (int) (j >> 32);
            }
            fIntBitsToFloat = Float.intBitsToFloat(i);
            int i2 = (int) (j2 & 4294967295L);
            if (Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY) {
                i2 = (int) (j & 4294967295L);
            }
            fIntBitsToFloat2 = Float.intBitsToFloat(i2);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        float fB = this.f;
        if (fB == Float.POSITIVE_INFINITY) {
            fB = ysf.b(j) / 2.0f;
        }
        float f = fB;
        List list = this.c;
        ArrayList arrayList = this.d;
        v76.i0(list, arrayList);
        if (Build.VERSION.SDK_INT >= 29) {
            return b56.a.b(jFloatToRawIntBits, f, v76.f0(list), arrayList != null ? ql2.v1(arrayList) : null, 0);
        }
        int iC = v76.C(list);
        return new RadialGradient(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)), f, v76.N(iC, list), v76.O(iC, arrayList, list), e77.Y(0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xpc)) {
            return false;
        }
        xpc xpcVar = (xpc) obj;
        return this.c.equals(xpcVar.c) && e77.i(this.d, xpcVar.d) && rma.c(this.e, xpcVar.e) && this.f == xpcVar.f;
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        ArrayList arrayList = this.d;
        return fk2.b(this.f, bjb.d((iHashCode + (arrayList != null ? arrayList.hashCode() : 0)) * 31, 31, this.e), 31);
    }

    public final String toString() {
        long j = this.e;
        String str = "";
        String strP = (9223372034707292159L & j) != 9205357640488583168L ? lra.p("center=", rma.k(j), ", ") : "";
        float f = this.f;
        if ((Float.floatToRawIntBits(f) & Integer.MAX_VALUE) < 2139095040) {
            str = "radius=" + f + ", ";
        }
        String strR = i53.R(0);
        StringBuilder sb = new StringBuilder("RadialGradient(colors=");
        sb.append(this.c);
        sb.append(", stops=");
        sb.append(this.d);
        sb.append(", ");
        tb2.A(sb, strP, str, "tileMode=", strR);
        sb.append(")");
        return sb.toString();
    }
}
