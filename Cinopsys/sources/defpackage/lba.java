package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lba implements nba {
    public final Long a;

    public lba(Long l) {
        this.a = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lba) && e77.i(this.a, ((lba) obj).a);
    }

    public final int hashCode() {
        Long l = this.a;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        return "Earned(date=" + this.a + ")";
    }
}
