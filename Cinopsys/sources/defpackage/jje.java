package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jje {
    public final jhd a;
    public final jhd b;
    public final jhd c;
    public final jhd d;
    public final jhd e;
    public final jhd f;
    public final jhd g;
    public final jhd h;

    public jje() {
        jhd jhdVar = gje.a;
        jhd jhdVar2 = gje.b;
        jhd jhdVar3 = gje.c;
        jhd jhdVar4 = gje.d;
        jhd jhdVar5 = gje.f;
        jhd jhdVar6 = gje.e;
        jhd jhdVar7 = gje.g;
        jhd jhdVar8 = gje.h;
        this.a = jhdVar;
        this.b = jhdVar2;
        this.c = jhdVar3;
        this.d = jhdVar4;
        this.e = jhdVar5;
        this.f = jhdVar6;
        this.g = jhdVar7;
        this.h = jhdVar8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jje)) {
            return false;
        }
        jje jjeVar = (jje) obj;
        return e77.i(this.a, jjeVar.a) && e77.i(this.b, jjeVar.b) && e77.i(this.c, jjeVar.c) && e77.i(this.d, jjeVar.d) && e77.i(this.e, jjeVar.e) && e77.i(this.f, jjeVar.f) && e77.i(this.g, jjeVar.g) && e77.i(this.h, jjeVar.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.a + ", small=" + this.b + ", medium=" + this.c + ", large=" + this.d + ", largeIncreased=" + this.f + ", extraLarge=" + this.e + ", extralargeIncreased=" + this.g + ", extraExtraLarge=" + this.h + ")";
    }
}
