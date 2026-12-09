package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class m5h {
    public final int a;
    public final int b;
    public final l5h c;
    public final String d;

    public m5h(int i, int i2, l5h l5hVar, String str) {
        this.a = i;
        this.b = i2;
        this.c = l5hVar;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m5h)) {
            return false;
        }
        m5h m5hVar = (m5h) obj;
        return this.a == m5hVar.a && this.b == m5hVar.b && this.c == m5hVar.c && e77.i(this.d, m5hVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "TextSpan(start=", ", end=", ", style=");
        sbS.append(this.c);
        sbS.append(", url=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
