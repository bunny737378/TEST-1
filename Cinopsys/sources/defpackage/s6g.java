package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s6g implements nwi {
    public final Object a;

    public s6g(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.nwi
    public final Object a(scb scbVar) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s6g) && e77.i(this.a, ((s6g) obj).a);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return bjb.m(this.a, "StaticValueHolder(value=", ")");
    }
}
