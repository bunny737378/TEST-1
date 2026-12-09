package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w98 implements aa8 {
    public final boolean a;
    public final String b;
    public final boolean c;

    public w98(String str, boolean z, boolean z2) {
        this.a = z;
        this.b = str;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w98)) {
            return false;
        }
        w98 w98Var = (w98) obj;
        return this.a == w98Var.a && e77.i(this.b, w98Var.b) && this.c == w98Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.e(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Error(isBackup=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", folderUnavailable=");
        return lra.r(sb, this.c, ")");
    }
}
