package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cq0 extends sf3 {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;

    public cq0(int i, String str, String str2, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sf3) {
            cq0 cq0Var = (cq0) ((sf3) obj);
            if (this.a == cq0Var.a && this.b.equals(cq0Var.b) && this.c.equals(cq0Var.c) && this.d == cq0Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ (this.d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperatingSystem{platform=");
        sb.append(this.a);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(", buildVersion=");
        sb.append(this.c);
        sb.append(", jailbroken=");
        return lra.r(sb, this.d, "}");
    }
}
