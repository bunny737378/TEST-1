package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class idd {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[kcb.values().length];
        try {
            iArr[kcb.DAY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[kcb.WEEK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[kcb.MONTH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[kcb.YEAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
