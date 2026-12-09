package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o1b implements ux5 {
    public final m1b a;
    public final m1b b;
    public final m1b c;
    public final m1b d;
    public final m1b e;
    public final m1b f;

    public /* synthetic */ o1b(m1b m1bVar, m1b m1bVar2, m1b m1bVar3, m1b m1bVar4) {
        this(new m1b(3, 0.0f), m1bVar, m1bVar2, new m1b(3, 0.0f), m1bVar3, m1bVar4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1b)) {
            return false;
        }
        o1b o1bVar = (o1b) obj;
        return e77.i(this.a, o1bVar.a) && e77.i(this.b, o1bVar.b) && e77.i(this.c, o1bVar.c) && e77.i(this.d, o1bVar.d) && e77.i(this.e, o1bVar.e) && e77.i(this.f, o1bVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PaddingModifier(left=" + this.a + ", start=" + this.b + ", top=" + this.c + ", right=" + this.d + ", end=" + this.e + ", bottom=" + this.f + ')';
    }

    public o1b(m1b m1bVar, m1b m1bVar2, m1b m1bVar3, m1b m1bVar4, m1b m1bVar5, m1b m1bVar6) {
        this.a = m1bVar;
        this.b = m1bVar2;
        this.c = m1bVar3;
        this.d = m1bVar4;
        this.e = m1bVar5;
        this.f = m1bVar6;
    }
}
