package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p3b {
    public final dw a;
    public final int b;
    public final int c;

    public p3b(dw dwVar, int i, int i2) {
        this.a = dwVar;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p3b) {
            p3b p3bVar = (p3b) obj;
            if (this.a == p3bVar.a && this.b == p3bVar.b && this.c == p3bVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        return bjb.r(sb, this.c, ")");
    }
}
