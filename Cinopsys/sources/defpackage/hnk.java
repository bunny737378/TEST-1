package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum hnk implements iok {
    t("UNKNOWN"),
    u("SHARED_PREFS"),
    v("CONTENT_PROVIDER"),
    w("FILE"),
    x("TIKTOK"),
    y("DEVICE_CONFIG"),
    z("PROCESS_STABLE_CONTENT_PROVIDER");

    public final byte q;

    /* JADX WARN: Multi-variable type inference failed */
    hnk(String str) {
        this.q = i;
    }

    public static hnk b(int i) {
        switch (i) {
            case 0:
                return t;
            case 1:
                return u;
            case 2:
                return v;
            case 3:
                return z;
            case 4:
                return x;
            case 5:
                return y;
            case 6:
                return w;
            default:
                return null;
        }
    }

    @Override // defpackage.iok
    public final int a() {
        return this.q;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.q);
    }
}
