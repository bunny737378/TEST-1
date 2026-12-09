package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hz5 {
    public final r0b a;
    public final r0b b;
    public final r0b c;
    public final r0b d;
    public final r0b e;

    public hz5(r0b r0bVar, r0b r0bVar2, r0b r0bVar3, r0b r0bVar4, r0b r0bVar5) {
        this.a = r0bVar;
        this.b = r0bVar2;
        this.c = r0bVar3;
        this.d = r0bVar4;
        this.e = r0bVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz5)) {
            return false;
        }
        hz5 hz5Var = (hz5) obj;
        return this.a.equals(hz5Var.a) && this.b.equals(hz5Var.b) && this.c.equals(hz5Var.c) && this.d.equals(hz5Var.d) && this.e.equals(hz5Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GlassInteractionTargets(lightingIntensity=" + this.a + ", refractionMultiplier=" + this.b + ", whitePointDelta=" + this.c + ", scaleX=" + this.d + ", scaleY=" + this.e + ")";
    }
}
