package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ekg implements uc2 {
    public static final dkg Companion = new dkg();
    public final String a;
    public final String b;
    public final boolean c;

    public /* synthetic */ ekg(int i, String str, String str2, boolean z) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ekg)) {
            return false;
        }
        ekg ekgVar = (ekg) obj;
        return e77.i(this.a, ekgVar.a) && e77.i(this.b, ekgVar.b) && this.c == ekgVar.c;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return lra.r(tb2.t("SyncAndBackupKey(highlightId=", this.a, ", copyTarget=", this.b, ", guide="), this.c, ")");
    }

    public ekg(String str, String str2, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        boolean z = (i & 4) == 0;
        this.a = str;
        this.b = str2;
        this.c = z;
    }
}
