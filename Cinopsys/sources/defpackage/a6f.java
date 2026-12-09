package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a6f {
    public static final z5f Companion = new z5f();
    public final Long a;
    public final String b;

    public /* synthetic */ a6f(int i, Long l, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final Long a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a6f)) {
            return false;
        }
        a6f a6fVar = (a6f) obj;
        return e77.i(this.a, a6fVar.a) && e77.i(this.b, a6fVar.b);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "SimklCheckInIds(simkl=" + this.a + ", tmdb=" + this.b + ")";
    }

    public a6f(Long l, String str) {
        this.a = l;
        this.b = str;
    }
}
