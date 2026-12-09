package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class m92 {
    public static final l92 Companion = new l92();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ m92(int i, String str, String str2, String str3) {
        if (6 != (i & 6)) {
            n7b.c0(i, 6, k92.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m92)) {
            return false;
        }
        m92 m92Var = (m92) obj;
        return e77.i(this.a, m92Var.a) && e77.i(this.b, m92Var.b) && e77.i(this.c, m92Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        return this.c.hashCode() + bjb.e((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CheckpointRule(id=");
        sb.append(this.a);
        sb.append(", audienceId=");
        sb.append(this.b);
        sb.append(", workflowId=");
        return tb2.p(sb, this.c, ')');
    }
}
