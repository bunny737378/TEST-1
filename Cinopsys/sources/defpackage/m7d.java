package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m7d implements n7d {
    public final kcc a;
    public final int b;
    public final boolean c;

    public m7d(kcc kccVar, int i, boolean z) {
        this.a = kccVar;
        this.b = i;
        this.c = z;
    }

    public final boolean a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final kcc c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m7d)) {
            return false;
        }
        m7d m7dVar = (m7d) obj;
        return this.a == m7dVar.a && this.b == m7dVar.b && this.c == m7dVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetEnabled(scope=");
        sb.append(this.a);
        sb.append(", index=");
        sb.append(this.b);
        sb.append(", enabled=");
        return lra.r(sb, this.c, ")");
    }
}
