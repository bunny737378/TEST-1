package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ubh implements b86 {
    public final wpd a;

    public ubh(wpd wpdVar) {
        this.a = wpdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ubh) && this.a == ((ubh) obj).a;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + 3;
    }

    public final String toString() {
        return "TintBrushHazeColorEffect(brush=" + this.a + ", blendMode=" + dtk.E(3) + ")";
    }
}
