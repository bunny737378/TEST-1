package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class pu1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[nu1.values().length];
        try {
            iArr[nu1.CACHE_ONLY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[nu1.FETCH_CURRENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[nu1.NOT_STALE_CACHED_OR_CURRENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[nu1.CACHED_OR_FETCHED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
