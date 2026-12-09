package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ql {
    public final String a;

    public ql(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ql) && this.a.equals(((ql) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("AirsOnDate(formatted=", this.a, ")");
    }
}
