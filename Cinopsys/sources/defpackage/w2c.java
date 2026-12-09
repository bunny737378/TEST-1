package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w2c implements z2c {
    public final String a;
    public final th9 b;

    public w2c(String str, th9 th9Var) {
        this.a = str;
        this.b = th9Var;
    }

    public final th9 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w2c)) {
            return false;
        }
        w2c w2cVar = (w2c) obj;
        return this.a.equals(w2cVar.a) && this.b == w2cVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UpdateSearchQuery(query=" + this.a + ", mediaTab=" + this.b + ")";
    }
}
