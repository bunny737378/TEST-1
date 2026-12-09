package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aeh {
    public final float a;
    public final float b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public aeh(float f, float f2, int i) {
        this.a = f;
        this.b = f2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aeh)) {
            return false;
        }
        aeh aehVar = (aeh) obj;
        return Float.compare(this.a, aehVar.a) == 0 && Float.compare(this.b, aehVar.b) == 0 && this.c == aehVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + fk2.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.t("TitleType(size=", this.a, ", line=", this.b, ", lines="), this.c, ")");
    }
}
