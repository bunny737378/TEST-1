package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bl4 implements nwi {
    public final f4b a;

    public bl4(f4b f4bVar) {
        this.a = f4bVar;
    }

    @Override // defpackage.nwi
    public final Object a(scb scbVar) {
        return this.a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bl4) && this.a == ((bl4) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.a + ")";
    }
}
