package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class brf {
    public static final arf Companion = new arf();
    public final Long a;
    public final zb7 b;
    public final String c;
    public final String d;

    public /* synthetic */ brf(int i, Long l, zb7 zb7Var, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = zb7Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
    }

    public final String a() {
        return this.d;
    }

    public final String b() {
        return this.c;
    }

    public final zb7 c() {
        return this.b;
    }

    public final Long d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof brf)) {
            return false;
        }
        brf brfVar = (brf) obj;
        return e77.i(this.a, brfVar.a) && e77.i(this.b, brfVar.b) && e77.i(this.c, brfVar.c) && e77.i(this.d, brfVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        zb7 zb7Var = this.b;
        int iHashCode2 = (iHashCode + (zb7Var == null ? 0 : zb7Var.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklWatchedRow(simkl=");
        sb.append(this.a);
        sb.append(", result=");
        sb.append(this.b);
        sb.append(", list=");
        return cg5.r(sb, this.c, ", lastWatchedAt=", this.d, ")");
    }
}
