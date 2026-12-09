package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tza {
    public static final tza c = new tza(Long.MAX_VALUE, 0);
    public final long a;
    public final long b;

    public tza(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tza)) {
            return false;
        }
        tza tzaVar = (tza) obj;
        return this.a == tzaVar.a && this.b == tzaVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.q(bjb.u(this.a, "SettledSent(from=", ", before="), this.b, ")");
    }
}
