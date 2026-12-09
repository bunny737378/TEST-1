package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qki {
    public final gn5 a;
    public final po5 b;
    public final int c;
    public final int d;

    public qki(gn5 gn5Var, po5 po5Var, int i, int i2) {
        this.a = gn5Var;
        this.b = po5Var;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qki)) {
            return false;
        }
        qki qkiVar = (qki) obj;
        return e77.i(this.a, qkiVar.a) && e77.i(this.b, qkiVar.b) && this.c == qkiVar.c && this.d == qkiVar.d;
    }

    public final int hashCode() {
        gn5 gn5Var = this.a;
        return bjb.b(this.d, bjb.b(this.c, (((gn5Var == null ? 0 : gn5Var.hashCode()) * 31) + this.b.q) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        String str2 = "Invalid";
        int i = this.c;
        if (i == 0) {
            str = "Normal";
        } else {
            str = i == 1 ? "Italic" : "Invalid";
        }
        int i2 = this.d;
        if (i2 == 0) {
            str2 = "None";
        } else if (i2 == 1) {
            str2 = "Weight";
        } else if (i2 == 2) {
            str2 = "Style";
        } else if (i2 == 65535) {
            str2 = "All";
        }
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.a);
        sb.append(", fontWeight=");
        sb.append(this.b);
        sb.append(", fontStyle=");
        return cg5.r(sb, str, ", fontSynthesis=", str2, ", resourceLoaderCacheKey=null)");
    }
}
