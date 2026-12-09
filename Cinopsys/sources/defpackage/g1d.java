package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class g1d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[d1d.values().length];
        try {
            iArr[d1d.INFINITE_RECURRING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[d1d.FINITE_RECURRING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[d1d.NON_RECURRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[d1d.UNKNOWN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
