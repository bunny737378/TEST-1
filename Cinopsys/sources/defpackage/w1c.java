package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w1c implements z2c {
    public final String a;
    public final th9 b;

    public w1c(String str, th9 th9Var) {
        th9Var.getClass();
        this.a = str;
        this.b = th9Var;
    }

    public final String a() {
        return this.a;
    }

    public final th9 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1c)) {
            return false;
        }
        w1c w1cVar = (w1c) obj;
        return this.a.equals(w1cVar.a) && this.b == w1cVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ToggleGenreFilter(genre=" + this.a + ", mediaTab=" + this.b + ")";
    }
}
