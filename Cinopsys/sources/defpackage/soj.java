package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class soj {
    public static final roj Companion = new roj();
    public final Long a;
    public final yoj b;
    public final voj c;

    public /* synthetic */ soj(int i, Long l, yoj yojVar, voj vojVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = yojVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = vojVar;
        }
    }

    public final Long a() {
        return this.a;
    }

    public final yoj b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof soj)) {
            return false;
        }
        soj sojVar = (soj) obj;
        return e77.i(this.a, sojVar.a) && e77.i(this.b, sojVar.b) && e77.i(this.c, sojVar.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        yoj yojVar = this.b;
        int iHashCode2 = (iHashCode + (yojVar == null ? 0 : yojVar.hashCode())) * 31;
        voj vojVar = this.c;
        return iHashCode2 + (vojVar != null ? vojVar.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrListOwner(id=" + this.a + ", info=" + this.b + ", images=" + this.c + ")";
    }
}
