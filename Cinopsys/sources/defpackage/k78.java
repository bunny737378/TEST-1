package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k78 extends n78 {
    public final ln3 a = ln3.b;

    public final ln3 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k78.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((k78) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (k78.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.a + '}';
    }
}
