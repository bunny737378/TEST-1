package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wo0 extends ye3 {
    public final List a;
    public final String b;

    public wo0(List list, String str) {
        this.a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ye3) {
            wo0 wo0Var = (wo0) ((ye3) obj);
            if (this.a.equals(wo0Var.a)) {
                String str = wo0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilesPayload{files=");
        sb.append(this.a);
        sb.append(", orgId=");
        return tb2.q(sb, this.b, "}");
    }
}
