package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gcf {
    public static final fcf Companion = new fcf();
    public final krf a;
    public final Integer b;

    public /* synthetic */ gcf(int i, krf krfVar, Integer num) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, ecf.a.e());
            throw null;
        }
        this.a = krfVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gcf)) {
            return false;
        }
        gcf gcfVar = (gcf) obj;
        return e77.i(this.a, gcfVar.a) && e77.i(this.b, gcfVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "SimklListItemWrite(ids=" + this.a + ", userPosition=" + this.b + ")";
    }

    public gcf(krf krfVar, Integer num) {
        krfVar.getClass();
        this.a = krfVar;
        this.b = num;
    }

    public /* synthetic */ gcf(krf krfVar) {
        this(krfVar, null);
    }
}
