package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gi0 {
    public di0 a;
    public di0 b;
    public di0 c;
    public di0 d;
    public di0 e;

    public final boolean equals(Object obj) {
        if (!(obj instanceof gi0)) {
            return false;
        }
        gi0 gi0Var = (gi0) obj;
        return this.a == gi0Var.a && this.b == gi0Var.b && this.c == gi0Var.c && this.d == gi0Var.d && this.e == gi0Var.e;
    }

    public final int hashCode() {
        Object obj = 0;
        Object obj2 = this.b;
        if (obj2 == null) {
            obj2 = obj;
        }
        int iHashCode = obj2.hashCode() * 11;
        di0 di0Var = this.e;
        return ((di0Var != null ? di0Var : 0).hashCode() * 7) + iHashCode;
    }
}
