package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zgb {
    public final String a;
    public final pw7 b;
    public final zi8 c;

    public zgb(String str, pw7 pw7Var, zi8 zi8Var) {
        pw7Var.getClass();
        this.a = str;
        this.b = pw7Var;
        this.c = zi8Var;
    }

    public final List a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final Map c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zgb)) {
            return false;
        }
        zgb zgbVar = (zgb) obj;
        return this.a.equals(zgbVar.a) && this.b.equals(zgbVar.b) && this.c.equals(zgbVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TrackedPerson(name=" + this.a + ", credits=" + this.b + ", tvEpisodeCounts=" + this.c + ")";
    }
}
