package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ogk {
    public final String a;
    public final int b;

    public ogk(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ogk)) {
            return false;
        }
        ogk ogkVar = (ogk) obj;
        return this.a.equals(ogkVar.a) && this.b == ogkVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("YearQuery(title=", this.a, ", year=", this.b, ")");
    }
}
