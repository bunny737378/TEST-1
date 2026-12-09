package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dq0 extends tf3 {
    public final String a;

    public dq0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tf3)) {
            return false;
        }
        return this.a.equals(((dq0) ((tf3) obj)).a);
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return tb2.q(new StringBuilder("User{identifier="), this.a, "}");
    }
}
