package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jxi {
    public final j30 a;
    public final ml4 b;

    public jxi(j30 j30Var, ml4 ml4Var) {
        this.a = j30Var;
        this.b = ml4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jxi)) {
            return false;
        }
        jxi jxiVar = (jxi) obj;
        return e77.i(this.a, jxiVar.a) && e77.i(this.b, jxiVar.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.a + ", easing=" + this.b + ", arcMode=ArcMode(value=0))";
    }
}
