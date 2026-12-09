package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f44 implements uc2 {
    public static final e44 Companion = new e44();
    public static final zj7[] d = {e77.H(ip7.t, new k23(29)), null, null};
    public final z9h a;
    public final Integer b;
    public final Integer c;

    public /* synthetic */ f44(int i, z9h z9hVar, Integer num, Integer num2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = z9hVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f44)) {
            return false;
        }
        f44 f44Var = (f44) obj;
        return this.a == f44Var.a && e77.i(this.b, f44Var.b) && e77.i(this.c, f44Var.c);
    }

    public final int hashCode() {
        z9h z9hVar = this.a;
        int iHashCode = (z9hVar == null ? 0 : z9hVar.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DetailedStatsKey(initialTab=");
        sb.append(this.a);
        sb.append(", initialYear=");
        sb.append(this.b);
        sb.append(", initialMonth=");
        return fk2.n(sb, this.c, ")");
    }

    public f44(z9h z9hVar, Integer num, Integer num2) {
        this.a = z9hVar;
        this.b = num;
        this.c = num2;
    }
}
