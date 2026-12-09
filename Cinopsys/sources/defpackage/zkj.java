package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zkj {
    public final int a;
    public final boolean b;

    public zkj(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zkj)) {
            return false;
        }
        zkj zkjVar = (zkj) obj;
        return this.a == zkjVar.a && this.b == zkjVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ValueOutcome(skipped=" + this.a + ", needsRead=" + this.b + ")";
    }
}
