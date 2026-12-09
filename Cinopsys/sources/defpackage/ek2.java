package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ek2 {
    public static final dk2 Companion = new dk2();
    public final int a;
    public final String b;
    public final dl2 c;

    public /* synthetic */ ek2(int i, int i2, String str, dl2 dl2Var) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, ck2.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = dl2Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ek2)) {
            return false;
        }
        ek2 ek2Var = (ek2) obj;
        return this.a == ek2Var.a && e77.i(this.b, ek2Var.b) && e77.i(this.c, ek2Var.c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        dl2 dl2Var = this.c;
        return iHashCode2 + (dl2Var != null ? dl2Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("CollectedEpisodeData(number=", this.a, ", collectedAt=", this.b, ", metadata=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
