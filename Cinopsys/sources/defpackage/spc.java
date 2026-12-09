package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class spc {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[upc.values().length];
        try {
            iArr[upc.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[upc.GZIP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[upc.BROTLI.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[upc.ZSTD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
