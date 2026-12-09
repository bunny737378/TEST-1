package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qeg extends teg {
    public final meg a;

    public qeg(meg megVar) {
        this.a = megVar;
    }

    public final meg a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof qeg) && this.a.equals(((qeg) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Found(dimensions=" + this.a + ')';
    }
}
