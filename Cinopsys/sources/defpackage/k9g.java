package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k9g {
    public final t5h a;
    public final t5h b;
    public final t5h c;
    public final t5h d;
    public final t5h e;
    public final t5h f;
    public final t5h g;
    public final t5h h;
    public final t5h i;
    public final t5h j;
    public final t5h k;
    public final t5h l;
    public final t5h m;
    public final t5h n;
    public final t5h o;
    public final t5h p;
    public final t5h q;

    public k9g(t5h t5hVar, t5h t5hVar2, t5h t5hVar3, t5h t5hVar4, t5h t5hVar5, t5h t5hVar6, t5h t5hVar7, t5h t5hVar8, t5h t5hVar9, t5h t5hVar10, t5h t5hVar11, t5h t5hVar12, t5h t5hVar13, t5h t5hVar14, t5h t5hVar15, t5h t5hVar16, t5h t5hVar17) {
        t5hVar7.getClass();
        t5hVar13.getClass();
        this.a = t5hVar;
        this.b = t5hVar2;
        this.c = t5hVar3;
        this.d = t5hVar4;
        this.e = t5hVar5;
        this.f = t5hVar6;
        this.g = t5hVar7;
        this.h = t5hVar8;
        this.i = t5hVar9;
        this.j = t5hVar10;
        this.k = t5hVar11;
        this.l = t5hVar12;
        this.m = t5hVar13;
        this.n = t5hVar14;
        this.o = t5hVar15;
        this.p = t5hVar16;
        this.q = t5hVar17;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k9g)) {
            return false;
        }
        k9g k9gVar = (k9g) obj;
        return this.a.equals(k9gVar.a) && this.b.equals(k9gVar.b) && this.c.equals(k9gVar.c) && this.d.equals(k9gVar.d) && this.e.equals(k9gVar.e) && this.f.equals(k9gVar.f) && e77.i(this.g, k9gVar.g) && this.h.equals(k9gVar.h) && this.i.equals(k9gVar.i) && this.j.equals(k9gVar.j) && this.k.equals(k9gVar.k) && this.l.equals(k9gVar.l) && e77.i(this.m, k9gVar.m) && this.n.equals(k9gVar.n) && this.o.equals(k9gVar.o) && this.p.equals(k9gVar.p) && this.q.equals(k9gVar.q);
    }

    public final int hashCode() {
        return this.q.hashCode() + bvc.g(this.p, bvc.g(this.o, bvc.g(this.n, bvc.g(this.m, bvc.g(this.l, bvc.g(this.k, bvc.g(this.j, bvc.g(this.i, bvc.g(this.h, bvc.g(this.g, bvc.g(this.f, bvc.g(this.e, bvc.g(this.d, bvc.g(this.c, bvc.g(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StatsType(record=");
        sb.append(this.a);
        sb.append(", kpi=");
        sb.append(this.b);
        sb.append(", sectionTitle=");
        bvc.z(sb, this.c, ", hero=", this.d, ", cardTitle=");
        bvc.z(sb, this.e, ", blockLabel=", this.f, ", headline=");
        bvc.z(sb, this.g, ", takeaway=", this.h, ", readoutValue=");
        bvc.z(sb, this.i, ", readoutLabel=", this.j, ", ledgerValue=");
        bvc.z(sb, this.k, ", factValue=", this.l, ", label=");
        bvc.z(sb, this.m, ", tick=", this.n, ", clock=");
        bvc.z(sb, this.o, ", action=", this.p, ", cta=");
        sb.append(this.q);
        sb.append(")");
        return sb.toString();
    }
}
