package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qhe {
    public final boolean a;
    public final q6h b;
    public final i4 c;
    public final boolean d;
    public final ws3 e;

    public qhe(boolean z, q6h q6hVar, i4 i4Var, boolean z2, ws3 ws3Var) {
        q6hVar.getClass();
        i4Var.getClass();
        ws3Var.getClass();
        this.a = z;
        this.b = q6hVar;
        this.c = i4Var;
        this.d = z2;
        this.e = ws3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qhe)) {
            return false;
        }
        qhe qheVar = (qhe) obj;
        return this.a == qheVar.a && this.b == qheVar.b && this.c == qheVar.c && this.d == qheVar.d && this.e == qheVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + tb2.d((this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        return "PreferencesSnapshot(includeSpecials=" + this.a + ", themeMode=" + this.b + ", accentTheme=" + this.c + ", instantSync=" + this.d + ", dateSelectionMode=" + this.e + ")";
    }
}
