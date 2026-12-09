package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class ula {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[k64.values().length];
        try {
            iArr[k64.NOT_CHECKED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[k64.NOT_FOUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[nw5.values().length];
        try {
            iArr2[nw5.SHOULD_FALLBACK_TO_CACHED_OFFERINGS.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[nw5.SHOULD_NOT_FALLBACK.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr2;
    }
}
