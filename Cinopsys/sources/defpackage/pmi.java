package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class pmi {
    public static final omi Companion = new omi();
    public final String a;
    public final Object b;

    public pmi(String str, Object obj) {
        obj.getClass();
        this.a = str;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pmi)) {
            return false;
        }
        pmi pmiVar = (pmi) obj;
        return this.a.equals(pmiVar.a) && this.b.equals(pmiVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomVariableDefinition(type=" + this.a + ", defaultValue=" + this.b + ')';
    }
}
