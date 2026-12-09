package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mbe {
    public final String a;

    public mbe(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mbe) && e77.i(this.a, ((mbe) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("SessionDetails(sessionId="), this.a, ')');
    }
}
