package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zxj {
    public final boolean a;
    public final int b;
    public final String c;

    public /* synthetic */ zxj(int i, int i2, String str, boolean z) {
        this((i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : str, z);
    }

    public final int a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zxj)) {
            return false;
        }
        zxj zxjVar = (zxj) obj;
        return this.a == zxjVar.a && this.b == zxjVar.b && e77.i(this.c, zxjVar.c);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Boolean.hashCode(this.a) * 31, 31);
        String str = this.c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrReconcile(ok=");
        sb.append(this.a);
        sb.append(", changed=");
        sb.append(this.b);
        sb.append(", reason=");
        return tb2.q(sb, this.c, ")");
    }

    public zxj(int i, String str, boolean z) {
        this.a = z;
        this.b = i;
        this.c = str;
    }
}
