package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g98 implements uc2 {
    public static final f98 Companion = new f98();
    public final boolean a;

    public /* synthetic */ g98(int i, boolean z) {
        if ((i & 1) == 0) {
            this.a = false;
        } else {
            this.a = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g98) && this.a == ((g98) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("LocalBackupBrowserKey(driveTab=", ")", this.a);
    }

    public g98(boolean z) {
        this.a = z;
    }
}
