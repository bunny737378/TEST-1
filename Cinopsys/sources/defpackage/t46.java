package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class t46 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[s46.values().length];
        try {
            iArr[s46.WITHOUT_PRORATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[s46.WITH_TIME_PRORATION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[s46.CHARGE_PRORATED_PRICE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[s46.CHARGE_FULL_PRICE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[s46.DEFERRED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
