package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cbg {
    public final Integer a;
    public final int b;

    public cbg(int i, Integer num) {
        this.a = num;
        this.b = i;
    }

    public final k3b a(int i) {
        Integer numValueOf;
        Integer num = null;
        Integer num2 = this.a;
        if (num2 == null || num2.intValue() <= 0) {
            num2 = null;
        }
        if (num2 == null) {
            numValueOf = null;
            break;
        }
        int[] iArr = dbg.a;
        int i2 = 3;
        while (true) {
            int i3 = i2 - 1;
            int i4 = iArr[i2];
            if (i4 > num2.intValue() && i4 <= i) {
                numValueOf = Integer.valueOf(i4);
                break;
            }
            if (i3 < 0) {
                numValueOf = null;
                break;
            }
            i2 = i3;
        }
        int iIntValue = this.b;
        if (numValueOf != null && numValueOf.intValue() > iIntValue) {
            num = numValueOf;
        }
        Integer numValueOf2 = Integer.valueOf(i);
        if (num != null) {
            iIntValue = num.intValue();
        }
        return new k3b(new cbg(iIntValue, numValueOf2), num);
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cbg)) {
            return false;
        }
        cbg cbgVar = (cbg) obj;
        return e77.i(this.a, cbgVar.a) && this.b == cbgVar.b;
    }

    public final int hashCode() {
        Integer num = this.a;
        return Integer.hashCode(this.b) + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        return "StreakMemory(seen=" + this.a + ", celebrated=" + this.b + ")";
    }
}
