package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zi4 implements dj4 {
    public final boolean a;
    public final String b;
    public final boolean c;

    public zi4(String str, boolean z, boolean z2) {
        str.getClass();
        this.a = z;
        this.b = str;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zi4)) {
            return false;
        }
        zi4 zi4Var = (zi4) obj;
        return this.a == zi4Var.a && e77.i(this.b, zi4Var.b) && this.c == zi4Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.e(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Error(isBackup=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", canRetry=");
        return lra.r(sb, this.c, ")");
    }
}
