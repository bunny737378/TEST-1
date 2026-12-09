package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vo0 extends we3 {
    public final String a;
    public final String b;

    public vo0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof we3)) {
            return false;
        }
        vo0 vo0Var = (vo0) ((we3) obj);
        return this.a.equals(vo0Var.a) && this.b.equals(vo0Var.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomAttribute{key=");
        sb.append(this.a);
        sb.append(", value=");
        return tb2.q(sb, this.b, "}");
    }
}
