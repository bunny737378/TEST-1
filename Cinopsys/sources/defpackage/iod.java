package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class iod extends k6a {
    public final fsf a;

    public iod(fsf fsfVar) {
        this.a = fsfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || iod.class != obj.getClass()) {
            return false;
        }
        return e77.i(this.a, ((iod) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SceneInfo(scene=" + this.a + ")";
    }
}
