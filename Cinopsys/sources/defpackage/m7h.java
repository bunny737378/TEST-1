package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class m7h {
    public final q6h a;
    public final i4 b;
    public final boolean c;
    public final Map d;
    public final j7a e;
    public final boolean f;
    public final boolean g;

    public m7h(q6h q6hVar, i4 i4Var, boolean z, Map map, j7a j7aVar, boolean z2, boolean z3) {
        i4Var.getClass();
        this.a = q6hVar;
        this.b = i4Var;
        this.c = z;
        this.d = map;
        this.e = j7aVar;
        this.f = z2;
        this.g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m7h)) {
            return false;
        }
        m7h m7hVar = (m7h) obj;
        return this.a == m7hVar.a && this.b == m7hVar.b && this.c == m7hVar.c && this.d.equals(m7hVar.d) && this.e == m7hVar.e && this.f == m7hVar.f && this.g == m7hVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + tb2.d((this.e.hashCode() + bvc.f(tb2.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThemePreferencesState(themeMode=");
        sb.append(this.a);
        sb.append(", accentTheme=");
        sb.append(this.b);
        sb.append(", accentPerService=");
        sb.append(this.c);
        sb.append(", serviceAccents=");
        sb.append(this.d);
        sb.append(", navigationStyle=");
        sb.append(this.e);
        sb.append(", festiveEnabled=");
        sb.append(this.f);
        sb.append(", isLoaded=");
        return lra.r(sb, this.g, ")");
    }
}
