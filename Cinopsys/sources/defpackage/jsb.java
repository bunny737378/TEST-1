package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jsb {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;

    public jsb(int i, int i2, String str, boolean z) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jsb)) {
            return false;
        }
        jsb jsbVar = (jsb) obj;
        return this.a.equals(jsbVar.a) && this.b == jsbVar.b && this.c == jsbVar.c && this.d == jsbVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProcessDetails(processName=");
        sb.append(this.a);
        sb.append(", pid=");
        sb.append(this.b);
        sb.append(", importance=");
        sb.append(this.c);
        sb.append(", isDefaultProcess=");
        return bvc.l(sb, this.d, ')');
    }
}
