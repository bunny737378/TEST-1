package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dj {
    public final et5 a;
    public final et5 b;
    public final et5 c;
    public final et5 d;
    public final et5 e;
    public final et5 f;

    public dj(et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, et5 et5Var5, et5 et5Var6) {
        this.a = et5Var;
        this.b = et5Var2;
        this.c = et5Var3;
        this.d = et5Var4;
        this.e = et5Var5;
        this.f = et5Var6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dj)) {
            return false;
        }
        dj djVar = (dj) obj;
        return this.a.equals(djVar.a) && this.b.equals(djVar.b) && this.c.equals(djVar.c) && this.d.equals(djVar.d) && this.e.equals(djVar.e) && this.f.equals(djVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fk2.c(fk2.c(fk2.c(fk2.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdvancedNavigation(onNavigateToReorderActions=");
        sb.append(this.a);
        sb.append(", onNavigateToReorderProgressTabs=");
        sb.append(this.b);
        sb.append(", onNavigateToReorderProfileSections=");
        ee6.s(sb, this.c, ", onNavigateToReorderRatingSources=", this.d, ", onNavigateToReorderDetailSections=");
        sb.append(this.e);
        sb.append(", onNavigateToContentTypes=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
