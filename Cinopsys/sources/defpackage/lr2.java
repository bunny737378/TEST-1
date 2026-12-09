package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lr2 implements mr2 {
    public final String a;
    public final String b;

    public lr2(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lr2)) {
            return false;
        }
        lr2 lr2Var = (lr2) obj;
        return e77.i(this.a, lr2Var.a) && e77.i(this.b, lr2Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("UserList(listBackendId=", this.a, ", ownerSlug=", this.b, ")");
    }
}
