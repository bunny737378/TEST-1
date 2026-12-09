package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class el0 {
    public static final dl0 Companion = new dl0();
    public final String a;
    public final String b;

    public /* synthetic */ el0(int i, String str, String str2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, cl0.a.e());
            throw null;
        }
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof el0)) {
            return false;
        }
        el0 el0Var = (el0) obj;
        return e77.i(this.a, el0Var.a) && e77.i(this.b, el0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Audience(id=");
        sb.append(this.a);
        sb.append(", rules=");
        return tb2.p(sb, this.b, ')');
    }
}
