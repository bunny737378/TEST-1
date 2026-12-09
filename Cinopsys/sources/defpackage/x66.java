package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class x66 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[w66.values().length];
        try {
            iArr[w66.SUCCESS_ON_MAIN_BACKEND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[w66.MAIN_SOURCE_TIMED_OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[w66.OTHER_RESULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
