package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kid extends lid {
    public final String a;

    public kid(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kid) && e77.i(this.a, ((kid) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("StringValue(value="), this.a, ')');
    }
}
