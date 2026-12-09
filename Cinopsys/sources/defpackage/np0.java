package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class np0 extends ff3 {
    public final String a;
    public final String b;
    public final List c;
    public final ff3 d;
    public final int e;

    public np0(String str, String str2, List list, ff3 ff3Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = ff3Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ff3) {
            np0 np0Var = (np0) ((ff3) obj);
            if (this.a.equals(np0Var.a)) {
                String str = np0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(np0Var.c)) {
                        ff3 ff3Var = np0Var.d;
                        ff3 ff3Var2 = this.d;
                        if (ff3Var2 != null ? ff3Var2.equals(ff3Var) : ff3Var == null) {
                            if (this.e == np0Var.e) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        ff3 ff3Var = this.d;
        return ((iHashCode2 ^ (ff3Var != null ? ff3Var.hashCode() : 0)) * 1000003) ^ this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exception{type=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", frames=");
        sb.append(this.c);
        sb.append(", causedBy=");
        sb.append(this.d);
        sb.append(", overflowCount=");
        return bjb.r(sb, this.e, "}");
    }
}
