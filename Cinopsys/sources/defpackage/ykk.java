package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ykk implements pkk {
    public final pkk a;
    public final Object b;

    public ykk(pkk pkkVar, Object obj) {
        this.a = pkkVar;
        jn4.j0("log site qualifier", obj);
        this.b = obj;
    }

    public static ykk a(pkk pkkVar, Object obj) {
        return new ykk(pkkVar, obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ykk)) {
            return false;
        }
        ykk ykkVar = (ykk) obj;
        return this.a.equals(ykkVar.a) && this.b.equals(ykkVar.b);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        String string2 = this.b.toString();
        StringBuilder sb = new StringBuilder(length + 47 + string2.length() + 3);
        tb2.A(sb, "SpecializedLogSiteKey{ delegate='", string, "', qualifier='", string2);
        sb.append("' }");
        return sb.toString();
    }
}
