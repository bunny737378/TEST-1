package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class du3 extends eu3 {
    public static final cu3 Companion = new cu3();
    public final long d;
    public final String e;
    public final long f;

    public du3(long j) {
        this.d = j;
        if (j <= 0) {
            ds.g(bjb.k(j, "Unit duration must be positive, but was ", " ns."));
            throw null;
        }
        if (j % 3600000000000L == 0) {
            this.e = "HOUR";
            this.f = j / 3600000000000L;
            return;
        }
        if (j % 60000000000L == 0) {
            this.e = "MINUTE";
            this.f = j / 60000000000L;
            return;
        }
        if (j % 1000000000 == 0) {
            this.e = "SECOND";
            this.f = j / 1000000000;
        } else if (j % 1000000 == 0) {
            this.e = "MILLISECOND";
            this.f = j / 1000000;
        } else if (j % 1000 == 0) {
            this.e = "MICROSECOND";
            this.f = j / 1000;
        } else {
            this.e = "NANOSECOND";
            this.f = j;
        }
    }

    public final du3 b(int i) {
        return new du3(Math.multiplyExact(this.d, i));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof du3) {
            return this.d == ((du3) obj).d;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.d;
        return ((int) j) ^ ((int) (j >> 32));
    }

    public final String toString() {
        String str = this.e;
        str.getClass();
        long j = this.f;
        if (j == 1) {
            return str;
        }
        return j + '-' + str;
    }
}
