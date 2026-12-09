package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m78 extends n78 {
    public final ln3 a;

    public m78(ln3 ln3Var) {
        this.a = ln3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m78.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((m78) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (m78.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Success {mOutputData=" + this.a + '}';
    }
}
