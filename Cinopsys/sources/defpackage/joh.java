package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class joh {
    public final fje a;
    public final fje b;
    public final fje c;

    public joh(fje fjeVar, fje fjeVar2, fje fjeVar3) {
        this.a = fjeVar;
        this.b = fjeVar2;
        this.c = fjeVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof joh)) {
            return false;
        }
        joh johVar = (joh) obj;
        return e77.i(this.a, johVar.a) && e77.i(this.b, johVar.b) && e77.i(this.c, johVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }
}
