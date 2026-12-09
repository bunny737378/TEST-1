package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class bd3 {
    public static final ad3 Companion = new ad3();
    public final String a;
    public final Date b;

    public /* synthetic */ bd3(int i, String str, Date date) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, zc3.a.e());
            throw null;
        }
        this.a = str;
        this.b = date;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd3)) {
            return false;
        }
        bd3 bd3Var = (bd3) obj;
        return e77.i(this.a, bd3Var.a) && e77.i(this.b, bd3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CountdownStyle(type=" + this.a + ", date=" + this.b + ')';
    }
}
