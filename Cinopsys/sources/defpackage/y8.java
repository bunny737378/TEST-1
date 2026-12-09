package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y8 implements z8 {
    public final String a;
    public final boolean b;
    public final String c;

    public y8(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y8)) {
            return false;
        }
        y8 y8Var = (y8) obj;
        return e77.i(this.a, y8Var.a) && this.b == y8Var.b && e77.i(this.c, y8Var.c);
    }

    @Override // defpackage.z8
    public final String getTitle() {
        return this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + tb2.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating(backendId=");
        sb.append(this.a);
        sb.append(", isMovie=");
        sb.append(this.b);
        sb.append(", title=");
        return tb2.q(sb, this.c, ")");
    }
}
