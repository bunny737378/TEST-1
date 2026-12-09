package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class lcb {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[wbb.values().length];
        try {
            iArr[wbb.DAY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[wbb.WEEK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[wbb.MONTH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[wbb.YEAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[wbb.UNKNOWN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
