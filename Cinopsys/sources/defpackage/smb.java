package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class smb {
    public final int a;

    public /* synthetic */ smb(int i) {
        this.a = i;
    }

    public static final /* synthetic */ smb a(int i) {
        return new smb(i);
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    public static String c(int i) {
        if (i == 1) {
            return "Touch";
        }
        if (i == 2) {
            return "Mouse";
        }
        if (i != 3) {
            return i != 4 ? "Unknown" : "Eraser";
        }
        return "Stylus";
    }

    public final /* synthetic */ int d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof smb) {
            return this.a == ((smb) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return c(this.a);
    }
}
