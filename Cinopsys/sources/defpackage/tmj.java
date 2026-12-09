package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tmj {
    public static final smj Companion = new smj();
    public final qmj a;
    public final trj b;

    public /* synthetic */ tmj(int i, qmj qmjVar, trj trjVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = qmjVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = trjVar;
        }
    }

    public final trj a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tmj)) {
            return false;
        }
        tmj tmjVar = (tmj) obj;
        return e77.i(this.a, tmjVar.a) && e77.i(this.b, tmjVar.b);
    }

    public final int hashCode() {
        qmj qmjVar = this.a;
        int iHashCode = (qmjVar == null ? 0 : qmjVar.hashCode()) * 31;
        trj trjVar = this.b;
        return iHashCode + (trjVar != null ? trjVar.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrListInteractions(counter=" + this.a + ", user=" + this.b + ")";
    }
}
