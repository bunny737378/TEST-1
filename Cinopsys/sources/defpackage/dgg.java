package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dgg implements uc2 {
    public static final cgg Companion = new cgg();
    public final String a;
    public final boolean b;

    public /* synthetic */ dgg(int i, String str, boolean z) {
        this.a = (i & 1) == 0 ? "settings" : str;
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dgg)) {
            return false;
        }
        dgg dggVar = (dgg) obj;
        return e77.i(this.a, dggVar.a) && this.b == dggVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SupportKey(source=" + this.a + ", isPremiumMode=" + this.b + ")";
    }

    public dgg(String str) {
        this.a = str;
        this.b = false;
    }

    public dgg(String str, boolean z) {
        this.a = str;
        this.b = z;
    }
}
