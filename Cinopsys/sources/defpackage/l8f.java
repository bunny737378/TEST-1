package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l8f {
    public static final k8f Companion = new k8f();
    public final i8f a;

    public /* synthetic */ l8f(int i, i8f i8fVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = i8fVar;
        }
    }

    public final i8f a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l8f) && e77.i(this.a, ((l8f) obj).a);
    }

    public final int hashCode() {
        i8f i8fVar = this.a;
        if (i8fVar == null) {
            return 0;
        }
        return i8fVar.hashCode();
    }

    public final String toString() {
        return "SimklCustomListsActivities(lists=" + this.a + ")";
    }
}
