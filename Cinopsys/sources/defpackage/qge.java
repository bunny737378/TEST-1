package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qge {
    public final et5 a;
    public final et5 b;
    public final et5 c;
    public final gt5 d;
    public final gt5 e;
    public final et5 f;
    public final et5 g;
    public final et5 h;
    public final et5 i;
    public final et5 j;
    public final et5 k;
    public final et5 l;
    public final et5 m;
    public final et5 n;

    public qge(et5 et5Var, et5 et5Var2, et5 et5Var3, gt5 gt5Var, gt5 gt5Var2, et5 et5Var4, et5 et5Var5, et5 et5Var6, et5 et5Var7, et5 et5Var8, et5 et5Var9, et5 et5Var10, et5 et5Var11, et5 et5Var12) {
        this.a = et5Var;
        this.b = et5Var2;
        this.c = et5Var3;
        this.d = gt5Var;
        this.e = gt5Var2;
        this.f = et5Var4;
        this.g = et5Var5;
        this.h = et5Var6;
        this.i = et5Var7;
        this.j = et5Var8;
        this.k = et5Var9;
        this.l = et5Var10;
        this.m = et5Var11;
        this.n = et5Var12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qge)) {
            return false;
        }
        qge qgeVar = (qge) obj;
        return this.a.equals(qgeVar.a) && this.b.equals(qgeVar.b) && this.c.equals(qgeVar.c) && this.d.equals(qgeVar.d) && this.e.equals(qgeVar.e) && this.f.equals(qgeVar.f) && this.g.equals(qgeVar.g) && this.h.equals(qgeVar.h) && this.i.equals(qgeVar.i) && this.j.equals(qgeVar.j) && this.k.equals(qgeVar.k) && this.l.equals(qgeVar.l) && this.m.equals(qgeVar.m) && this.n.equals(qgeVar.n);
    }

    public final int hashCode() {
        return this.n.hashCode() + fk2.c(fk2.c(fk2.c(fk2.c(fk2.c(fk2.c(fk2.c(fk2.c((this.e.hashCode() + ((this.d.hashCode() + fk2.c(fk2.c(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31)) * 31, 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SettingsNavigation(onSpoilers=");
        sb.append(this.a);
        sb.append(", onSyncAndBackup=");
        sb.append(this.b);
        sb.append(", onNotifications=");
        sb.append(this.c);
        sb.append(", onCategory=");
        sb.append(this.d);
        sb.append(", onSupport=");
        sb.append(this.e);
        sb.append(", onReorderActions=");
        sb.append(this.f);
        sb.append(", onReorderProgressTabs=");
        ee6.s(sb, this.g, ", onReorderProfileSections=", this.h, ", onReorderRatingSources=");
        ee6.s(sb, this.i, ", onReorderDetailSections=", this.j, ", onContentTypes=");
        ee6.s(sb, this.k, ", onTips=", this.l, ", onBlockedUsers=");
        sb.append(this.m);
        sb.append(", onAccountUsage=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
