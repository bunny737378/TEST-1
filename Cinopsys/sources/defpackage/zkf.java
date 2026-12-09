package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zkf {
    public static final ykf Companion = new ykf();
    public final vkf a;
    public final vkf b;

    public /* synthetic */ zkf(int i, vkf vkfVar, vkf vkfVar2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = vkfVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = vkfVar2;
        }
    }

    public final vkf a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zkf)) {
            return false;
        }
        zkf zkfVar = (zkf) obj;
        return e77.i(this.a, zkfVar.a) && e77.i(this.b, zkfVar.b);
    }

    public final int hashCode() {
        vkf vkfVar = this.a;
        int iHashCode = (vkfVar == null ? 0 : vkfVar.hashCode()) * 31;
        vkf vkfVar2 = this.b;
        return iHashCode + (vkfVar2 != null ? vkfVar2.hashCode() : 0);
    }

    public final String toString() {
        return "SimklRatingsBlock(simkl=" + this.a + ", imdb=" + this.b + ")";
    }
}
