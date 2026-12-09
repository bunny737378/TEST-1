package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tj0 implements vfc {
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public tj0(int i) {
        this.b = i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return vfc.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vfc)) {
            return false;
        }
        vfc vfcVar = (vfc) obj;
        return this.b == vfcVar.tag() && tfc.q.equals(vfcVar.intEncoding());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.b ^ 14552422) + (tfc.q.hashCode() ^ 2041407134);
    }

    @Override // defpackage.vfc
    public final tfc intEncoding() {
        return tfc.q;
    }

    @Override // defpackage.vfc
    public final int tag() {
        return this.b;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.b) + "intEncoding=" + tfc.q + ')';
    }
}
