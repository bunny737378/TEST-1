package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class trj {
    public static final srj Companion = new srj();
    public final sjj a;

    public /* synthetic */ trj(int i, sjj sjjVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = sjjVar;
        }
    }

    public final sjj a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof trj) && e77.i(this.a, ((trj) obj).a);
    }

    public final int hashCode() {
        sjj sjjVar = this.a;
        if (sjjVar == null) {
            return 0;
        }
        return sjjVar.hashCode();
    }

    public final String toString() {
        return "WetrakrListUserState(favorite=" + this.a + ")";
    }
}
