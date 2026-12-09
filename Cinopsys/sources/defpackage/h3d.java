package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class h3d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[e3d.values().length];
        try {
            iArr[e3d.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[e3d.BLOB_UNAVAILABLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[e3d.SOURCE_UNHEALTHY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
