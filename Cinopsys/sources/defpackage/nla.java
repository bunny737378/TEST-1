package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class nla {
    public final int a;
    public final String b;

    public nla(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nla)) {
            return false;
        }
        nla nlaVar = (nla) obj;
        return this.a == nlaVar.a && this.b.equals(nlaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Targeting(revision=");
        sb.append(this.a);
        sb.append(", ruleId=");
        return tb2.p(sb, this.b, ')');
    }
}
