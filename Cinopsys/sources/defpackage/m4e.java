package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m4e {
    public final boolean a;
    public final String b;
    public final long c;

    public m4e(long j, String str, boolean z) {
        str.getClass();
        this.a = z;
        this.b = str;
        this.c = j;
    }

    public final String a() {
        return this.b;
    }

    public final long b() {
        return this.c;
    }

    public final boolean c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m4e)) {
            return false;
        }
        m4e m4eVar = (m4e) obj;
        return this.a == m4eVar.a && e77.i(this.b, m4eVar.b) && this.c == m4eVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + bjb.e(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeedLedgerEntity(rejected=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", recordedAt=");
        return cg5.q(sb, this.c, ")");
    }
}
