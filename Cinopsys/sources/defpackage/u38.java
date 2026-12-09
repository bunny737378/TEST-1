package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u38 {
    public final String a;
    public final wh9 b;

    public u38(wh9 wh9Var, String str) {
        str.getClass();
        wh9Var.getClass();
        this.a = str;
        this.b = wh9Var;
    }

    public final String a() {
        return this.a;
    }

    public final wh9 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u38)) {
            return false;
        }
        u38 u38Var = (u38) obj;
        return e77.i(this.a, u38Var.a) && this.b == u38Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ListItemIdMapping(backendId=" + this.a + ", mediaType=" + this.b + ")";
    }
}
