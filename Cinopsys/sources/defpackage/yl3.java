package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class yl3 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ou1.values().length];
        try {
            iArr[ou1.CACHE_ONLY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ou1.FETCH_CURRENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ou1.CACHED_OR_FETCHED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ou1.NOT_STALE_CACHED_OR_CURRENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
