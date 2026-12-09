package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t66 implements u66 {
    public final String a;

    public t66(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof t66) && this.a.equals(((t66) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("Text(value="), this.a, ')');
    }
}
