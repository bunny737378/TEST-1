package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cr0 extends igd {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;

    public cr0(long j, String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
    }

    @Override // defpackage.igd
    public final String b() {
        return this.c;
    }

    @Override // defpackage.igd
    public final String c() {
        return this.d;
    }

    @Override // defpackage.igd
    public final String d() {
        return this.a;
    }

    @Override // defpackage.igd
    public final long e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof igd) {
            cr0 cr0Var = (cr0) ((igd) obj);
            if (this.a.equals(cr0Var.a) && this.b.equals(cr0Var.b) && this.c.equals(cr0Var.c) && this.d.equals(cr0Var.d) && this.e == cr0Var.e) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.igd
    public final String f() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        long j = this.e;
        return iHashCode ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutId=");
        sb.append(this.a);
        sb.append(", variantId=");
        sb.append(this.b);
        sb.append(", parameterKey=");
        sb.append(this.c);
        sb.append(", parameterValue=");
        sb.append(this.d);
        sb.append(", templateVersion=");
        return cg5.q(sb, this.e, "}");
    }
}
