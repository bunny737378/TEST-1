package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ed4 {
    public final dd4 a;

    static {
        new ed4(0, 0, "");
    }

    public ed4(int i, int i2, String str) {
        this.a = new dd4(i, i2, str);
    }

    public static ed4 a(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        String string;
        if (z) {
            int i7 = i / 2;
            int i8 = i2 / 2;
            StringBuilder sbS = cg5.s(i8, i7, "M0,", " A", ",");
            lra.B(sbS, i8, " 0 1,1 ", i, ",");
            lra.B(sbS, i8, " A", i7, ",");
            string = cg5.p(sbS, i8, " 0 1,1 0,", i8, " Z");
        } else {
            StringBuilder sb = new StringBuilder("M ");
            int iMin = Math.min(i / 2, i2 / 2);
            int iMin2 = Math.min(iMin, i3);
            int iMin3 = Math.min(iMin, i4);
            int iMin4 = Math.min(iMin, i5);
            int iMin5 = Math.min(iMin, i6);
            sb.append(iMin2);
            sb.append(",0 L ");
            sb.append(i - iMin3);
            sb.append(",0");
            if (iMin3 > 0) {
                lra.C(sb, " A ", iMin3, ",", iMin3);
                lra.C(sb, " 0 0,1 ", i, ",", iMin3);
            }
            sb.append(" L ");
            sb.append(i);
            sb.append(",");
            sb.append(i2 - iMin4);
            if (iMin4 > 0) {
                lra.C(sb, " A ", iMin4, ",", iMin4);
                sb.append(" 0 0,1 ");
                sb.append(i - iMin4);
                sb.append(",");
                sb.append(i2);
            }
            lra.C(sb, " L ", iMin5, ",", i2);
            if (iMin5 > 0) {
                lra.C(sb, " A ", iMin5, ",", iMin5);
                sb.append(" 0 0,1 0,");
                sb.append(i2 - iMin5);
            }
            if (iMin2 > 0) {
                lra.C(sb, " L 0,", iMin2, " A ", iMin2);
                lra.C(sb, ",", iMin2, " 0 0,1 ", iMin2);
                sb.append(",0");
            }
            sb.append(" Z");
            string = sb.toString();
        }
        return new ed4(i, i2, string);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ed4) {
            return this.a.equals(((ed4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
